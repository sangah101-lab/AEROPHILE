package dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;

import common.DBConnection;
import dto.CartDto;

public class CartDao {

    private CartDao() {}

    private static CartDao dao = new CartDao();

    public static CartDao getDao() {
        return dao;
    }


    // 장바구니 번호 생성
    public int getCartNo() {

        Connection con = null;
        LogPreparedStatement ps = null;
        ResultSet rs = null;

        int no = 0;

        String sql = "SELECT NVL(MAX(CART_ID), 0) + 1 AS NO "
                   + "FROM MY_박상아_AEROCART";

        try {
            con = DBConnection.getConnection();
            ps = new LogPreparedStatement(con, sql);
            rs = ps.executeQuery();

            if (rs.next()) {
                no = rs.getInt("NO");
            }

        } catch (Exception e) {
            System.out.println("getCartNo() 오류");
            e.printStackTrace();

        } finally {
            DBConnection.closeDB(con, ps, rs);
        }

        return no;
    }


    // 회원별 장바구니 조회
    public ArrayList<CartDto> getCartList(String memberId) {

        Connection con = null;
        LogPreparedStatement ps = null;
        ResultSet rs = null;

        ArrayList<CartDto> list = new ArrayList<>();

        String sql = "SELECT C.*, P.PRODUCT_NAME, "
                   + "P.PRODUCT_PRICE, P.PRODUCT_IMAGE "
                   + "FROM MY_박상아_AEROCART C, "
                   + "MY_박상아_AEROPRODUCT P "
                   + "WHERE C.PRODUCT_ID = P.PRODUCT_ID "
                   + "AND C.MEMBER_ID = ? "
                   + "ORDER BY C.CART_ID";

        try {
            con = DBConnection.getConnection();
            ps = new LogPreparedStatement(con, sql);

            ps.setString(1, memberId);

            rs = ps.executeQuery();

            while (rs.next()) {

                CartDto dto = new CartDto();

                dto.setCartId(rs.getInt("CART_ID"));
                dto.setMemberId(rs.getString("MEMBER_ID"));
                dto.setProductId(rs.getInt("PRODUCT_ID"));
                dto.setQuantity(rs.getInt("QUANTITY"));
                dto.setCreatedAt(rs.getDate("CREATED_AT"));
                dto.setUpdatedAt(rs.getDate("UPDATED_AT"));

                dto.setProductName(rs.getString("PRODUCT_NAME"));
                dto.setProductPrice(rs.getInt("PRODUCT_PRICE"));
                dto.setProductImage(rs.getString("PRODUCT_IMAGE"));

                list.add(dto);
            }

        } catch (Exception e) {
            System.out.println("getCartList() 오류");
            e.printStackTrace();

        } finally {
            DBConnection.closeDB(con, ps, rs);
        }

        return list;
    }


    // 이미 장바구니에 담긴 상품인지 확인
    public int checkCart(String memberId, int productId) {

        Connection con = null;
        LogPreparedStatement ps = null;
        ResultSet rs = null;

        int count = -1;

        String sql = "SELECT COUNT(*) AS CNT "
                   + "FROM MY_박상아_AEROCART "
                   + "WHERE MEMBER_ID = ? "
                   + "AND PRODUCT_ID = ?";

        try {
            con = DBConnection.getConnection();
            ps = new LogPreparedStatement(con, sql);

            ps.setString(1, memberId);
            ps.setInt(2, productId);

            rs = ps.executeQuery();

            if (rs.next()) {
                count = rs.getInt("CNT");
            }

        } catch (Exception e) {
            System.out.println("checkCart() 오류");
            e.printStackTrace();

        } finally {
            DBConnection.closeDB(con, ps, rs);
        }

        return count;
    }


    // 새로운 상품 장바구니에 담기
    public int saveCart(CartDto dto) {

        Connection con = null;
        LogPreparedStatement ps = null;
        ResultSet rs = null;

        int result = 0;

        String sql = "INSERT INTO MY_박상아_AEROCART "
                   + "(CART_ID, MEMBER_ID, PRODUCT_ID, "
                   + "QUANTITY, CREATED_AT, UPDATED_AT) "
                   + "VALUES (?, ?, ?, ?, SYSDATE, SYSDATE)";

        try {
            con = DBConnection.getConnection();
            ps = new LogPreparedStatement(con, sql);

            ps.setInt(1, dto.getCartId());
            ps.setString(2, dto.getMemberId());
            ps.setInt(3, dto.getProductId());
            ps.setInt(4, dto.getQuantity());

            result = ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("saveCart() 오류");
            e.printStackTrace();

        } finally {
            DBConnection.closeDB(con, ps, rs);
        }

        return result;
    }


    // 이미 담긴 상품의 수량 증가
    public int addQuantity(String memberId,
                           int productId, int quantity) {

        Connection con = null;
        LogPreparedStatement ps = null;
        ResultSet rs = null;

        int result = 0;

        String sql = "UPDATE MY_박상아_AEROCART "
                   + "SET QUANTITY = QUANTITY + ?, "
                   + "UPDATED_AT = SYSDATE "
                   + "WHERE MEMBER_ID = ? "
                   + "AND PRODUCT_ID = ?";

        try {
            con = DBConnection.getConnection();
            ps = new LogPreparedStatement(con, sql);

            ps.setInt(1, quantity);
            ps.setString(2, memberId);
            ps.setInt(3, productId);

            result = ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("addQuantity() 오류");
            e.printStackTrace();

        } finally {
            DBConnection.closeDB(con, ps, rs);
        }

        return result;
    }


    // 장바구니 수량 변경
    public int updateCart(int cartId,
                          String memberId, int quantity) {

        Connection con = null;
        LogPreparedStatement ps = null;
        ResultSet rs = null;

        int result = 0;

        String sql = "UPDATE MY_박상아_AEROCART "
                   + "SET QUANTITY = ?, "
                   + "UPDATED_AT = SYSDATE "
                   + "WHERE CART_ID = ? "
                   + "AND MEMBER_ID = ?";

        try {
            con = DBConnection.getConnection();
            ps = new LogPreparedStatement(con, sql);

            ps.setInt(1, quantity);
            ps.setInt(2, cartId);
            ps.setString(3, memberId);

            result = ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("updateCart() 오류");
            e.printStackTrace();

        } finally {
            DBConnection.closeDB(con, ps, rs);
        }

        return result;
    }


    // 장바구니 상품 삭제
    public int deleteCart(int cartId, String memberId) {

        Connection con = null;
        LogPreparedStatement ps = null;
        ResultSet rs = null;

        int result = 0;

        String sql = "DELETE FROM MY_박상아_AEROCART "
                   + "WHERE CART_ID = ? "
                   + "AND MEMBER_ID = ?";

        try {
            con = DBConnection.getConnection();
            ps = new LogPreparedStatement(con, sql);

            ps.setInt(1, cartId);
            ps.setString(2, memberId);

            result = ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("deleteCart() 오류");
            e.printStackTrace();

        } finally {
            DBConnection.closeDB(con, ps, rs);
        }

        return result;
    }
}