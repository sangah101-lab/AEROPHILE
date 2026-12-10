package common;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DBConnection {
		//DB접속해제
		public static void closeDB(Connection con, PreparedStatement ps, ResultSet rs){
			if(rs != null) {
				try {
					rs.close();
				} catch (SQLException e) {					
					e.printStackTrace();
				}
			}
			
			if(ps!=null) {
				try {
					ps.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			
			if(con != null) {
				try {
					con.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
		}
	
	
		public static Connection getConnection(){
		Connection con = null;
		// 1번째 oracle driver 가져온다
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		// 2번째 : DB에 접속한다
		
		String db_url = System.getenv("AEROPHILE_DB_URL");//DB주소
		String db_user = System.getenv("AEROPHILE_DB_USER");//계정 ID
		String db_password = System.getenv("AEROPHILE_DB_PASSWORD");//계정비번
		
		try {
			con = DriverManager.getConnection(db_url, db_user, db_password);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		
		return con;
	}
	
}
