package dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import common.DBConnection;
import dto.CartDto;
import dto.OrderDto;
import dto.OrderDetailDto;

public class OrderDao {

    private OrderDao() {}

    private static OrderDao dao = new OrderDao();

    public static OrderDao getDao() {
        return dao;
    }


    // 주문번호 생성
    private long getOrderId(Connection con)
            throws SQLException {

        String sql = "SELECT NVL(MAX(ORDER_ID), 0) + 1 AS NO "
                   + "FROM MY_박상아_AEROORDER";

        try (LogPreparedStatement ps =
                    new LogPreparedStatement(con, sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getLong("NO");
            }
        }

        throw new SQLException("주문번호 생성 실패");
    }


    // 주문 상세번호 생성
    private long getOrderDetailId(Connection con)
            throws SQLException {

        String sql = "SELECT NVL(MAX(ORDER_DETAIL_ID), 0) + 1 AS NO "
                   + "FROM MY_박상아_AEROORDERDETAIL";

        try (LogPreparedStatement ps =
                    new LogPreparedStatement(con, sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getLong("NO");
            }
        }

        throw new SQLException("주문 상세번호 생성 실패");
    }


    // 주문 저장
    public int orderSave(OrderDto dto) {

        Connection con = null;

        int result = 0;

        try {

            con = DBConnection.getConnection();

            // 트랜잭션 시작
            con.setAutoCommit(false);

            // 주문하는 회원 잠금 및 상태 확인
            String memberSql = "SELECT MEMBER_STATUS "
                             + "FROM MY_박상아_AEROMEMBER "
                             + "WHERE MEMBER_ID = ? FOR UPDATE";

            try (LogPreparedStatement ps = new LogPreparedStatement(con, memberSql)) {
                ps.setString(1, dto.getMemberId());

                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next() || !"Y".equals(rs.getString("MEMBER_STATUS"))) {
                        con.rollback();
                        return 0;
                    }
                }
            }

            // 주문번호 중복 생성 방지
            try (LogPreparedStatement ps =
                    new LogPreparedStatement(con,
                    "LOCK TABLE MY_박상아_AEROORDER "
                  + "IN EXCLUSIVE MODE")) {

                ps.executeUpdate();
            }


            // 회원별 장바구니 조회
            ArrayList<CartDto> cartList = new ArrayList<>();

            String cartSql =
                      "SELECT C.CART_ID, C.PRODUCT_ID, "
                    + "C.QUANTITY, P.PRODUCT_NAME, "
                    + "P.PRODUCT_PRICE, P.PRODUCT_IMAGE "
                    + "FROM MY_박상아_AEROCART C, "
                    + "MY_박상아_AEROPRODUCT P "
                    + "WHERE C.PRODUCT_ID = P.PRODUCT_ID "
                    + "AND C.MEMBER_ID = ? "
                    + "ORDER BY C.CART_ID "
                    + "FOR UPDATE OF C.QUANTITY";

            try (LogPreparedStatement ps =
                    new LogPreparedStatement(con, cartSql)) {

                ps.setString(1, dto.getMemberId());

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {

                        CartDto cart = new CartDto();

                        cart.setCartId(
                            rs.getInt("CART_ID"));

                        cart.setProductId(
                            rs.getInt("PRODUCT_ID"));

                        cart.setQuantity(
                            rs.getInt("QUANTITY"));

                        cart.setProductName(
                            rs.getString("PRODUCT_NAME"));

                        cart.setProductPrice(
                            rs.getInt("PRODUCT_PRICE"));

                        cart.setProductImage(
                            rs.getString("PRODUCT_IMAGE"));

                        cartList.add(cart);
                    }
                }
            }


            // 장바구니가 비어 있는 경우
            if (cartList.isEmpty()) {

                con.rollback();

                return 0;
            }


            // 총 주문금액 계산
            long totalPrice = 0;

            for (CartDto cart : cartList) {

                if (cart.getQuantity() <= 0 ||
                    cart.getProductPrice() < 0) {

                    throw new SQLException("잘못된 상품 정보");
                }

                totalPrice +=
                    (long) cart.getProductPrice()
                    * cart.getQuantity();
            }


            // 주문번호 생성
            long orderId = getOrderId(con);

            dto.setOrderId(orderId);
            dto.setTotalPrice(totalPrice);
            dto.setDeliveryStatus("PREPARING");


            // 주문 정보 저장
            String orderSql =
                      "INSERT INTO MY_박상아_AEROORDER "
                    + "(ORDER_ID, MEMBER_ID, "
                    + "RECIPIENT_NAME, PHONE, "
                    + "POSTAL_CODE, ADDRESS, "
                    + "DETAIL_ADDRESS, DELIVERY_MESSAGE, "
                    + "PAYMENT_METHOD, TOTAL_PRICE, "
                    + "DELIVERY_STATUS, CREATED_AT, UPDATED_AT) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, "
                    + "'PREPARING', SYSDATE, SYSDATE)";

            try (LogPreparedStatement ps =
                    new LogPreparedStatement(con, orderSql)) {

                ps.setLong(1, orderId);
                ps.setString(2, dto.getMemberId());
                ps.setString(3, dto.getRecipientName());
                ps.setString(4, dto.getPhone());
                ps.setString(5, dto.getPostalCode());
                ps.setString(6, dto.getAddress());
                ps.setString(7, dto.getDetailAddress());
                ps.setString(8, dto.getDeliveryMessage());
                ps.setString(9, dto.getPaymentMethod());
                ps.setLong(10, totalPrice);

                if (ps.executeUpdate() != 1) {

                    throw new SQLException("주문 저장 실패");
                }
            }


            // 주문 상세번호 생성
            long orderDetailId = getOrderDetailId(con);


            // 주문 상품 저장
            String detailSql =
                      "INSERT INTO MY_박상아_AEROORDERDETAIL "
                    + "(ORDER_DETAIL_ID, ORDER_ID, "
                    + "PRODUCT_ID, PRODUCT_NAME, "
                    + "PRODUCT_IMAGE, PRODUCT_PRICE, QUANTITY) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?)";

            try (LogPreparedStatement ps =
                    new LogPreparedStatement(con, detailSql)) {

                for (CartDto cart : cartList) {

                    ps.setLong(1, orderDetailId++);
                    ps.setLong(2, orderId);
                    ps.setInt(3, cart.getProductId());
                    ps.setString(4, cart.getProductName());
                    ps.setString(5, cart.getProductImage());
                    ps.setLong(6, cart.getProductPrice());
                    ps.setInt(7, cart.getQuantity());

                    if (ps.executeUpdate() != 1) {

                        throw new SQLException(
                            "주문 상품 저장 실패");
                    }
                }
            }


            // 구매한 장바구니 상품 삭제
            String deleteSql =
                      "DELETE FROM MY_박상아_AEROCART "
                    + "WHERE CART_ID = ? "
                    + "AND MEMBER_ID = ?";

            try (LogPreparedStatement ps =
                    new LogPreparedStatement(con, deleteSql)) {

                for (CartDto cart : cartList) {

                    ps.setInt(1, cart.getCartId());
                    ps.setString(2, dto.getMemberId());

                    if (ps.executeUpdate() != 1) {

                        throw new SQLException(
                            "장바구니 삭제 실패");
                    }
                }
            }


            // 모든 작업 성공
            con.commit();

            result = 1;

        } catch (Exception e) {

            System.out.println("orderSave() 오류");
            e.printStackTrace();

            if (con != null) {

                try {
                    con.rollback();

                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }

        } finally {

            DBConnection.closeDB(con, null, null);
        }

        return result;
    }


    // ResultSet의 주문 정보를 Dto에 저장
    private OrderDto getOrderDto(ResultSet rs)
            throws SQLException {

        OrderDto dto = new OrderDto();

        dto.setOrderId(rs.getLong("ORDER_ID"));
        dto.setMemberId(rs.getString("MEMBER_ID"));
        dto.setRecipientName(rs.getString("RECIPIENT_NAME"));
        dto.setPhone(rs.getString("PHONE"));
        dto.setPostalCode(rs.getString("POSTAL_CODE"));
        dto.setAddress(rs.getString("ADDRESS"));
        dto.setDetailAddress(rs.getString("DETAIL_ADDRESS"));
        dto.setDeliveryMessage(rs.getString("DELIVERY_MESSAGE"));
        dto.setPaymentMethod(rs.getString("PAYMENT_METHOD"));
        dto.setTotalPrice(rs.getLong("TOTAL_PRICE"));
        dto.setDeliveryStatus(rs.getString("DELIVERY_STATUS"));
        dto.setCreatedAt(rs.getDate("CREATED_AT"));
        dto.setUpdatedAt(rs.getDate("UPDATED_AT"));

        return dto;
    }


    // 회원별 구매내역 조회
    public ArrayList<OrderDto> getOrderList(String memberId) {

        Connection con = null;
        LogPreparedStatement ps = null;
        ResultSet rs = null;

        ArrayList<OrderDto> list = new ArrayList<>();

        String sql =
                  "SELECT * FROM MY_박상아_AEROORDER "
                + "WHERE MEMBER_ID = ? "
                + "ORDER BY ORDER_ID DESC";

        try {

            con = DBConnection.getConnection();
            ps = new LogPreparedStatement(con, sql);

            ps.setString(1, memberId);

            rs = ps.executeQuery();

            while (rs.next()) {

                list.add(getOrderDto(rs));
            }

        } catch (Exception e) {

            System.out.println("getOrderList() 오류");
            e.printStackTrace();

        } finally {

            DBConnection.closeDB(con, ps, rs);
        }

        return list;
    }


    // 주문 상세정보 조회
    // 일반 회원은 본인 주문만 조회 가능
    // 관리자는 모든 주문 조회 가능
    public OrderDto getOrderDetail(long orderId,
                                   String memberId) {

        Connection con = null;
        LogPreparedStatement ps = null;
        ResultSet rs = null;

        OrderDto dto = null;

        String sql =
                  "SELECT * FROM MY_박상아_AEROORDER "
                + "WHERE ORDER_ID = ? "
                + "AND (MEMBER_ID = ? OR ? = 'admin')";

        try {

            con = DBConnection.getConnection();
            ps = new LogPreparedStatement(con, sql);

            ps.setLong(1, orderId);
            ps.setString(2, memberId);
            ps.setString(3, memberId);

            rs = ps.executeQuery();

            if (rs.next()) {

                dto = getOrderDto(rs);
            }

        } catch (Exception e) {

            System.out.println("getOrderDetail() 오류");
            e.printStackTrace();

        } finally {

            DBConnection.closeDB(con, ps, rs);
        }

        return dto;
    }


    // 주문에 포함된 상품 목록 조회
    public ArrayList<OrderDetailDto> getOrderProductList(
                        long orderId, String memberId) {

        Connection con = null;
        LogPreparedStatement ps = null;
        ResultSet rs = null;

        ArrayList<OrderDetailDto> list = new ArrayList<>();

        String sql =
                  "SELECT D.* "
                + "FROM MY_박상아_AEROORDERDETAIL D, "
                + "MY_박상아_AEROORDER O "
                + "WHERE D.ORDER_ID = O.ORDER_ID "
                + "AND D.ORDER_ID = ? "
                + "AND (O.MEMBER_ID = ? OR ? = 'admin') "
                + "ORDER BY D.ORDER_DETAIL_ID";

        try {

            con = DBConnection.getConnection();
            ps = new LogPreparedStatement(con, sql);

            ps.setLong(1, orderId);
            ps.setString(2, memberId);
            ps.setString(3, memberId);

            rs = ps.executeQuery();

            while (rs.next()) {

                OrderDetailDto dto = new OrderDetailDto();

                dto.setOrderDetailId(
                    rs.getLong("ORDER_DETAIL_ID"));

                dto.setOrderId(
                    rs.getLong("ORDER_ID"));

                dto.setProductId(
                    rs.getInt("PRODUCT_ID"));

                dto.setProductName(
                    rs.getString("PRODUCT_NAME"));

                dto.setProductImage(
                    rs.getString("PRODUCT_IMAGE"));

                dto.setProductPrice(
                    rs.getLong("PRODUCT_PRICE"));

                dto.setQuantity(
                    rs.getInt("QUANTITY"));

                list.add(dto);
            }

        } catch (Exception e) {

            System.out.println("getOrderProductList() 오류");
            e.printStackTrace();

        } finally {

            DBConnection.closeDB(con, ps, rs);
        }

        return list;
    }


    // 관리자 전체 주문 조회
    public ArrayList<OrderDto> getAllOrderList(
            String select, String search, String status) {

        Connection con = null;
        LogPreparedStatement ps = null;
        ResultSet rs = null;

        ArrayList<OrderDto> list = new ArrayList<>();

        String column = "MEMBER_ID";

        if ("name".equals(select)) {

            column = "RECIPIENT_NAME";

        } else if ("orderId".equals(select)) {

            column = "TO_CHAR(ORDER_ID)";
        }

        if (search == null) {
            search = "";
        }

        String sql =
                  "SELECT * FROM MY_박상아_AEROORDER "
                + "WHERE UPPER(" + column + ") "
                + "LIKE UPPER(?)";

        // 배송상태 필터
        if ("PREPARING".equals(status)) {

            sql += " AND DELIVERY_STATUS = 'PREPARING'";

        } else if ("SHIPPING".equals(status)) {

            sql += " AND DELIVERY_STATUS = 'SHIPPING'";

        } else if ("DELIVERED".equals(status)) {

            sql += " AND DELIVERY_STATUS = 'DELIVERED'";
        }

        sql += " ORDER BY ORDER_ID DESC";

        try {

            con = DBConnection.getConnection();
            ps = new LogPreparedStatement(con, sql);

            ps.setString(1, "%" + search + "%");

            rs = ps.executeQuery();

            while (rs.next()) {

                list.add(getOrderDto(rs));
            }

        } catch (Exception e) {

            System.out.println("getAllOrderList() 오류");
            e.printStackTrace();

        } finally {

            DBConnection.closeDB(con, ps, rs);
        }

        return list;
    }


    // 관리자 배송상태 변경
    public int orderStatusUpdate(long orderId,
                                 String status) {

        Connection con = null;
        LogPreparedStatement ps = null;
        ResultSet rs = null;

        int result = 0;

        String previousStatus;

        // 배송상태는 순서대로 변경
        if ("SHIPPING".equals(status)) {

            previousStatus = "PREPARING";

        } else if ("DELIVERED".equals(status)) {

            previousStatus = "SHIPPING";

        } else {

            return 0;
        }

        String sql =
                  "UPDATE MY_박상아_AEROORDER "
                + "SET DELIVERY_STATUS = ?, "
                + "UPDATED_AT = SYSDATE "
                + "WHERE ORDER_ID = ? "
                + "AND DELIVERY_STATUS = ?";

        try {

            con = DBConnection.getConnection();
            ps = new LogPreparedStatement(con, sql);

            ps.setString(1, status);
            ps.setLong(2, orderId);
            ps.setString(3, previousStatus);

            result = ps.executeUpdate();

        } catch (Exception e) {

            System.out.println("orderStatusUpdate() 오류");
            e.printStackTrace();

        } finally {

            DBConnection.closeDB(con, ps, rs);
        }

        return result;
    }
    
 // 배송이 완료되지 않은 주문 확인
    public int getPendingOrderCount(Connection con, String memberId) throws SQLException {

        String sql = "SELECT COUNT(*) AS CNT "
                   + "FROM MY_박상아_AEROORDER "
                   + "WHERE MEMBER_ID = ? "
                   + "AND DELIVERY_STATUS IN ('PREPARING', 'SHIPPING')";

        try (LogPreparedStatement ps = new LogPreparedStatement(con, sql)) {
            ps.setString(1, memberId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("CNT");
                }
            }
        }

        throw new SQLException("진행 중인 주문 조회 실패");
    }

}