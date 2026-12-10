package dao;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;

import common.DBConnection;
import dto.ProductDto;

public class ProductDao {
	private ProductDao() {}
	private static ProductDao dao = new ProductDao();
	public static ProductDao getDao() {
		return dao;
	}
	Connection  	     con = null;
	LogPreparedStatement ps  = null;
	ResultSet        	 rs  = null;
		
//상품조회
	public ArrayList<ProductDto> getAllProducts() {
	    ArrayList<ProductDto> list = new ArrayList<>();
	    String sql = "SELECT * FROM MY_박상아_AEROPRODUCT "
	               + "ORDER BY PRODUCT_ID";

	    try {
	        con = DBConnection.getConnection();
	        ps = new LogPreparedStatement(con, sql);
	        rs = ps.executeQuery();

	        while (rs.next()) {

	            ProductDto dto = new ProductDto();

	            dto.setProductId(rs.getInt("PRODUCT_ID"));
	            dto.setProductCode(rs.getString("PRODUCT_CODE"));
	            dto.setProductName(rs.getString("PRODUCT_NAME"));
	            dto.setProductPrice(rs.getInt("PRODUCT_PRICE"));
	            dto.setProductImage(rs.getString("PRODUCT_IMAGE"));
	            dto.setProductDescription(
	                rs.getString("PRODUCT_DESCRIPTION")
	            );
	            dto.setUpdatedAt(rs.getDate("UPDATED_AT"));
	            dto.setIsFeatured(rs.getString("IS_FEATURED"));

	            list.add(dto);
	        }
	    } catch (Exception e) {
	    	System.out.println("getAllProducts() 오류:"+ps.toString());
	        e.printStackTrace();
	    } finally {
	        DBConnection.closeDB(con, ps, rs);
	    }

	    return list;
	}


    // 상품 번호 생성
    public int getProductNo() {
        int no = 1;
        String sql = "SELECT MAX(PRODUCT_ID) AS NO "
                   + "FROM MY_박상아_AEROPRODUCT";

        try {
            con = DBConnection.getConnection();
            ps = new LogPreparedStatement(con, sql);
            rs = ps.executeQuery();

            if (rs.next()) {
                int maxNo = rs.getInt("NO");
                if (rs.wasNull()) {
                    no = 1;
                } else {
                    no = maxNo + 1;
                }
            }

        } catch (Exception e) {
            System.out.println("getProductNo() 오류 : " + sql);
            e.printStackTrace();

        } finally {
            DBConnection.closeDB(con, ps, rs);
        }

        return no;
    }

 // 대표상품 4개 조회
    public ArrayList<ProductDto> getFeaturedProducts() {
        ArrayList<ProductDto> list = new ArrayList<>();

        String sql = "SELECT * FROM ( "
                + "SELECT * FROM MY_박상아_AEROPRODUCT "
                + "WHERE IS_FEATURED = 'Y' "
                + "ORDER BY PRODUCT_ID "
                + ") WHERE ROWNUM <= 4";

        try {
            con = DBConnection.getConnection();
            ps = new LogPreparedStatement(con, sql);
            rs = ps.executeQuery();

            while(rs.next()) {
                ProductDto dto = new ProductDto();

                dto.setProductId(rs.getInt("PRODUCT_ID"));
                dto.setProductCode(rs.getString("PRODUCT_CODE"));
                dto.setProductName(rs.getString("PRODUCT_NAME"));
                dto.setProductPrice(rs.getInt("PRODUCT_PRICE"));
                dto.setProductImage(rs.getString("PRODUCT_IMAGE"));
                dto.setProductDescription(rs.getString("PRODUCT_DESCRIPTION"));
                dto.setUpdatedAt(rs.getDate("UPDATED_AT"));
                dto.setIsFeatured(rs.getString("IS_FEATURED"));

                list.add(dto);
            }

        } catch(Exception e) {
            System.out.println("getFeaturedProducts() 오류");
            e.printStackTrace();

        } finally {
            DBConnection.closeDB(con, ps, rs);
        }

        return list;
    }
	
 // 상품 수정
    public int updateProduct(ProductDto dto) {

        int result = 0;

        String sql = "UPDATE MY_박상아_AEROPRODUCT "
                   + "SET PRODUCT_CODE = ?, "
                   + "PRODUCT_NAME = ?, "
                   + "PRODUCT_PRICE = ?, "
                   + "PRODUCT_IMAGE = ?, "
                   + "PRODUCT_DESCRIPTION = ?, "
                   + "IS_FEATURED = ?, "
                   + "UPDATED_AT = SYSDATE "
                   + "WHERE PRODUCT_ID = ?";

        try {
            con = DBConnection.getConnection();
            ps = new LogPreparedStatement(con, sql);

            ps.setString(1, dto.getProductCode());
            ps.setString(2, dto.getProductName());
            ps.setInt(3, dto.getProductPrice());
            ps.setString(4, dto.getProductImage());
            ps.setString(5, dto.getProductDescription());
            ps.setString(6, dto.getIsFeatured());
            ps.setInt(7, dto.getProductId());

            result = ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("updateProduct() 오류");
            e.printStackTrace();

        } finally {
            DBConnection.closeDB(con, ps, rs);
        }

        return result;
    }
 
    // 상품 등록
    public int saveProduct(ProductDto dto) {

        int result = 0;

        String sql = "INSERT INTO MY_박상아_AEROPRODUCT "
                   + "(PRODUCT_ID, PRODUCT_CODE, PRODUCT_NAME, "
                   + "PRODUCT_PRICE, PRODUCT_IMAGE, "
                   + "PRODUCT_DESCRIPTION, UPDATED_AT, IS_FEATURED) "
                   + "VALUES (?, ?, ?, ?, ?, ?, SYSDATE, ?)";

        try {
            con = DBConnection.getConnection();
            ps = new LogPreparedStatement(con, sql);

            ps.setInt(1, dto.getProductId());
            ps.setString(2, dto.getProductCode());
            ps.setString(3, dto.getProductName());
            ps.setInt(4, dto.getProductPrice());
            ps.setString(5, dto.getProductImage());
            ps.setString(6, dto.getProductDescription());
            ps.setString(7, dto.getIsFeatured());

            result = ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("saveProduct() 오류");
            e.printStackTrace();

        } finally {
            DBConnection.closeDB(con, ps, rs);
        }

        return result;
    }

    // 상품 삭제
    public int deleteProduct(int productId) {

        int result = 0;

        String sql = "DELETE FROM MY_박상아_AEROPRODUCT "
                   + "WHERE PRODUCT_ID = ?";

        try {
            con = DBConnection.getConnection();
            ps = new LogPreparedStatement(con, sql);

            ps.setInt(1, productId);

            result = ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("deleteProduct() 오류");
            e.printStackTrace();

        } finally {
            DBConnection.closeDB(con, ps, rs);
        }

        return result;
    }
}
