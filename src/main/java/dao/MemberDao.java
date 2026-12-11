package dao;

import java.sql.Connection;
import java.util.ArrayList;
import java.sql.ResultSet;

import common.DBConnection;
import dto.MemberDto;

public class MemberDao {
	private MemberDao() {}
	private static MemberDao dao = new MemberDao();
	public static MemberDao getDao() {
		return dao;
	}
	Connection           con = null;
	LogPreparedStatement ps  = null;
	ResultSet            rs  = null;
	
	
	//로그인
	public MemberDto memberLogin(String id, String password) {
		MemberDto dto = null;
		String sql = "SELECT MEMBER_ID, MEMBER_NAME, MEMBER_EMAIL "
		           + "FROM MY_박상아_AEROMEMBER "
		           + "WHERE MEMBER_ID = ? AND MEMBER_PASSWORD = ? "
		           + "AND MEMBER_STATUS = 'Y'";
		
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, id);
			ps.setString(2, password);
			rs = ps.executeQuery();
			
			if(rs.next()) {
				dto = new MemberDto();
				dto.setMemberId(rs.getString("MEMBER_ID"));
				dto.setMemberName(rs.getString("MEMBER_NAME"));
				dto.setMemberEmail(rs.getString("MEMBER_EMAIL"));
			}
		}catch(Exception e) {
			e.printStackTrace();
			System.out.println("memberLogin 오류");
		}finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return dto;
	}
	
	//회원가입
	public int memberJoin(MemberDto dto) {

	    int result = 0;
	    String sql = "INSERT INTO MY_박상아_AEROMEMBER "
	               + "(MEMBER_ID, MEMBER_PASSWORD, MEMBER_NAME, MEMBER_EMAIL) "
	               + "VALUES (?, ?, ?, ?)";

	    try {
	        con = DBConnection.getConnection();

	        ps = new LogPreparedStatement(con, sql);

	        ps.setString(1, dto.getMemberId());
	        ps.setString(2, dto.getMemberPassword());
	        ps.setString(3, dto.getMemberName());
	        ps.setString(4, dto.getMemberEmail());

	        result = ps.executeUpdate();

	    } catch(Exception e) {
	        e.printStackTrace();
	        System.out.println("memberJoin ERROR");

	    } finally {
	        DBConnection.closeDB(con, ps, null);
	    }

	    return result;
	}
	// 아이디 중복확인
	public int memberCheckId(String id) {
		int count = 0;
	      String sql ="select count(*) as count\r\n"
	            + "from MY_박상아_AEROMEMBER\r\n"
	            + "where MEMBER_ID =?";
	      try {
	         con = DBConnection.getConnection();
	         ps = new LogPreparedStatement(con, sql);
	         ps.setString(1, id);
	         rs = ps.executeQuery();
	         if(rs.next()) {
	            count = rs.getInt("count");
	         }
	      }catch(Exception e) {
	         e.printStackTrace();
	         System.out.println("id중복검사 memberCheckId() 오류 : ");
	      }finally {
	         DBConnection.closeDB(con, ps, rs);
	      }
	      return count;
	}
	
	// 회원정보 조회
	public MemberDto memberInfo(String id) {

	    MemberDto dto = null;

	    String sql = "SELECT MEMBER_ID, MEMBER_NAME, MEMBER_EMAIL "
	               + "FROM MY_박상아_AEROMEMBER "
	               + "WHERE MEMBER_ID = ?"
	               + "AND MEMBER_STATUS = 'Y'";

	    try {
	        con = DBConnection.getConnection();
	        ps = new LogPreparedStatement(con, sql);
	        ps.setString(1, id);
	        rs = ps.executeQuery();

	        if(rs.next()) {
	            dto = new MemberDto();
	            dto.setMemberId(rs.getString("MEMBER_ID"));
	            dto.setMemberName(rs.getString("MEMBER_NAME"));
	            dto.setMemberEmail(rs.getString("MEMBER_EMAIL"));
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	        System.out.println("memberInfo 오류");

	    } finally {
	        DBConnection.closeDB(con, ps, rs);
	    }

	    return dto;
	}
	
	// 회원정보 수정
	public int memberUpdate(String id, String currentPassword,
	                        String name, String email, String newPassword) {

	    int result = 0;

	    String sql = "UPDATE MY_박상아_AEROMEMBER "
	               + "SET MEMBER_NAME = ?, MEMBER_EMAIL = ?, "
	               + "MEMBER_PASSWORD = CASE WHEN ? IS NULL "
	               + "THEN MEMBER_PASSWORD ELSE ? END, "
	               + "UPDATED_AT = SYSDATE "
	               + "WHERE MEMBER_ID = ? AND MEMBER_PASSWORD = ?"
	    		   + "AND MEMBER_STATUS = 'Y'";
	    try {
	        con = DBConnection.getConnection();
	        ps = new LogPreparedStatement(con, sql);

	        ps.setString(1, name);
	        ps.setString(2, email);
	        ps.setString(3, newPassword);
	        ps.setString(4, newPassword);
	        ps.setString(5, id);
	        ps.setString(6, currentPassword);

	        result = ps.executeUpdate();

	    } catch(Exception e) {
	        e.printStackTrace();
	        System.out.println("memberUpdate 오류");

	    } finally {
	        DBConnection.closeDB(con, ps, null);
	    }

	    return result;
	}
	
	// 비밀번호 찾기 - 회원 확인
	public int memberFindPassword(String id, String email) {

	    int count = 0;

	    String sql = "SELECT COUNT(*) AS CNT "
	               + "FROM MY_박상아_AEROMEMBER "
	               + "WHERE MEMBER_ID = ? AND MEMBER_EMAIL = ?"
	               + "AND MEMBER_STATUS = 'Y'";

	    try {
	        con = DBConnection.getConnection();
	        ps = new LogPreparedStatement(con, sql);

	        ps.setString(1, id);
	        ps.setString(2, email);

	        rs = ps.executeQuery();

	        if(rs.next()) {
	            count = rs.getInt("CNT");
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	        System.out.println("memberFindPassword 오류");

	    } finally {
	        DBConnection.closeDB(con, ps, rs);
	    }

	    return count;
	}
	
	// 비밀번호 찾기 - 임시 비밀번호 변경
	public int memberResetPassword(String id, String email, String tempPassword) {

	    int result = 0;

	    String sql = "UPDATE MY_박상아_AEROMEMBER "
	               + "SET MEMBER_PASSWORD = ?, UPDATED_AT = SYSDATE "
	               + "WHERE MEMBER_ID = ? AND MEMBER_EMAIL = ?"
	               + "AND MEMBER_STATUS = 'Y'";

	    try {
	        con = DBConnection.getConnection();
	        ps = new LogPreparedStatement(con, sql);

	        ps.setString(1, tempPassword);
	        ps.setString(2, id);
	        ps.setString(3, email);

	        result = ps.executeUpdate();

	    } catch(Exception e) {
	        e.printStackTrace();
	        System.out.println("memberResetPassword 오류");

	    } finally {
	        DBConnection.closeDB(con, ps, null);
	    }

	    return result;
	}
	
	// 회원 탈퇴
	public int memberDelete(String id, String password) {

	    int result = 0;
	    Connection con = null;

	    // 회원 확인 및 잠금
	    String checkSql = "SELECT MEMBER_STATUS FROM MY_박상아_AEROMEMBER "
	                    + "WHERE MEMBER_ID = ? "
	                    + "AND MEMBER_PASSWORD = ? "
	                    + "AND MEMBER_ID <> 'admin' "
	                    + "FOR UPDATE";

	    // 장바구니 삭제
	    String cartSql = "DELETE FROM MY_박상아_AEROCART "
	                   + "WHERE MEMBER_ID = ?";

	    // 회원 탈퇴 상태 변경
	    String memberSql = "UPDATE MY_박상아_AEROMEMBER "
	                     + "SET MEMBER_STATUS = 'D', "
	                     + "WITHDRAWN_AT = SYSDATE, "
	                     + "UPDATED_AT = SYSDATE "
	                     + "WHERE MEMBER_ID = ? "
	                     + "AND MEMBER_PASSWORD = ? "
	                     + "AND MEMBER_STATUS = 'Y' "
	                     + "AND MEMBER_ID <> 'admin'";

	    try {
	        con = DBConnection.getConnection();
	        con.setAutoCommit(false);

	        // 회원 및 비밀번호 확인
	        try (LogPreparedStatement ps = new LogPreparedStatement(con, checkSql)) {
	            ps.setString(1, id);
	            ps.setString(2, password);

	            try (ResultSet rs = ps.executeQuery()) {
	                if (!rs.next() || !"Y".equals(rs.getString("MEMBER_STATUS"))) {
	                    con.rollback();
	                    return 0;
	                }
	            }
	        }

	        // 진행 중인 주문 확인
	        OrderDao orderDao = OrderDao.getDao();
	        int pendingCount = orderDao.getPendingOrderCount(con, id);

	        // 배송준비중 또는 배송중인 주문이 있으면 탈퇴 불가
	        if (pendingCount > 0) {
	            con.rollback();
	            return -1;
	        }

	        // 장바구니 삭제
	        try (LogPreparedStatement ps = new LogPreparedStatement(con, cartSql)) {
	            ps.setString(1, id);
	            ps.executeUpdate();
	        }

	        // 회원 상태를 탈퇴 상태로 변경
	        try (LogPreparedStatement ps = new LogPreparedStatement(con, memberSql)) {
	            ps.setString(1, id);
	            ps.setString(2, password);
	            result = ps.executeUpdate();
	        }

	        if (result == 1) {
	            con.commit();
	        } else {
	            con.rollback();
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	        System.out.println("memberDelete 오류");

	        result = 0;

	        try {
	            if (con != null) {
	                con.rollback();
	            }
	        } catch (Exception ex) {
	            ex.printStackTrace();
	        }

	    } finally {
	        DBConnection.closeDB(con, null, null);
	    }

	    return result;
	}
	
	// 관리자 - 회원 목록 및 검색
	public ArrayList<MemberDto> getMemberList(
	        String select, String search, String status) {

	    ArrayList<MemberDto> list = new ArrayList<MemberDto>();

	    Connection con = null;
	    LogPreparedStatement ps = null;
	    ResultSet rs = null;

	    String column = "MEMBER_ID";

	    if ("name".equals(select)) {
	        column = "MEMBER_NAME";
	    } else if ("email".equals(select)) {
	        column = "MEMBER_EMAIL";
	    }

	    if (search == null) {
	        search = "";
	    }

	    String sql = "SELECT MEMBER_ID, MEMBER_NAME, MEMBER_EMAIL, "
	               + "MEMBER_STATUS, CREATED_AT, UPDATED_AT, WITHDRAWN_AT "
	               + "FROM MY_박상아_AEROMEMBER "
	               + "WHERE UPPER(" + column + ") LIKE UPPER(?) ";

	    if ("Y".equals(status)) {
	        sql += "AND MEMBER_STATUS = 'Y' ";
	    } else if ("N".equals(status)) {
	        sql += "AND MEMBER_STATUS = 'N' ";
	    } else if ("D".equals(status)){
	    	sql += "AND MEMBER_STATUS = 'D' ";
	    }

	    sql += "ORDER BY CREATED_AT DESC, MEMBER_ID ASC";

	    try {
	        con = DBConnection.getConnection();
	        ps = new LogPreparedStatement(con, sql);

	        ps.setString(1, "%" + search + "%");

	        rs = ps.executeQuery();

	        while (rs.next()) {

	            MemberDto dto = new MemberDto();

	            dto.setMemberId(rs.getString("MEMBER_ID"));
	            dto.setMemberName(rs.getString("MEMBER_NAME"));
	            dto.setMemberEmail(rs.getString("MEMBER_EMAIL"));
	            dto.setMemberStatus(rs.getString("MEMBER_STATUS"));
	            dto.setCreatedAt(rs.getDate("CREATED_AT"));
	            dto.setUpdatedAt(rs.getDate("UPDATED_AT"));
	            dto.setWithdrawnAt(rs.getDate("WITHDRAWN_AT"));

	            list.add(dto);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	        System.out.println("getMemberList 오류");

	    } finally {
	        DBConnection.closeDB(con, ps, rs);
	    }

	    return list;
	}
	
	// 관리자 - 회원 상세정보 조회
	public MemberDto getMemberDetail(String id) {

	    MemberDto dto = null;

	    Connection con = null;
	    LogPreparedStatement ps = null;
	    ResultSet rs = null;

	    String sql = "SELECT MEMBER_ID, MEMBER_NAME, MEMBER_EMAIL, "
	               + "MEMBER_STATUS, CREATED_AT, UPDATED_AT, WITHDRAWN_AT "
	               + "FROM MY_박상아_AEROMEMBER "
	               + "WHERE MEMBER_ID = ?";

	    try {
	        con = DBConnection.getConnection();
	        ps = new LogPreparedStatement(con, sql);

	        ps.setString(1, id);

	        rs = ps.executeQuery();

	        if (rs.next()) {

	            dto = new MemberDto();

	            dto.setMemberId(rs.getString("MEMBER_ID"));
	            dto.setMemberName(rs.getString("MEMBER_NAME"));
	            dto.setMemberEmail(rs.getString("MEMBER_EMAIL"));
	            dto.setMemberStatus(rs.getString("MEMBER_STATUS"));
	            dto.setCreatedAt(rs.getDate("CREATED_AT"));
	            dto.setUpdatedAt(rs.getDate("UPDATED_AT"));
	            dto.setWithdrawnAt(rs.getDate("WITHDRAWN_AT"));
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	        System.out.println("getMemberDetail 오류");

	    } finally {
	        DBConnection.closeDB(con, ps, rs);
	    }

	    return dto;
	}
	
	// 관리자 - 회원 상태 변경
	public int memberStatusUpdate(String id, String status) {

	    int result = 0;

	    Connection con = null;
	    LogPreparedStatement ps = null;

	    if (!"Y".equals(status) && !"N".equals(status)) {
	        return 0;
	    }

	    String sql = "UPDATE MY_박상아_AEROMEMBER "
	               + "SET MEMBER_STATUS = ?, "
	               + "UPDATED_AT = SYSDATE "
	               + "WHERE MEMBER_ID = ? "
	               + "AND MEMBER_ID <> 'admin' "
	               + "AND MEMBER_STATUS IN('Y', 'N')";

	    try {
	        con = DBConnection.getConnection();
	        ps = new LogPreparedStatement(con, sql);

	        ps.setString(1, status);
	        ps.setString(2, id);

	        result = ps.executeUpdate();

	    } catch (Exception e) {
	        e.printStackTrace();
	        System.out.println("memberStatusUpdate 오류");

	    } finally {
	        DBConnection.closeDB(con, ps, null);
	    }

	    return result;
	}
	
	// 회원 활성화 상태 확인
	public String getMemberStatus(String id) {

	    String status = null;

	    Connection con = null;
	    LogPreparedStatement ps = null;
	    ResultSet rs = null;

	    String sql = "SELECT MEMBER_STATUS "
	               + "FROM MY_박상아_AEROMEMBER "
	               + "WHERE MEMBER_ID = ?";

	    try {
	        con = DBConnection.getConnection();
	        ps = new LogPreparedStatement(con, sql);

	        ps.setString(1, id);

	        rs = ps.executeQuery();

	        if (rs.next()) {
	            status = rs.getString("MEMBER_STATUS");
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	        System.out.println("getMemberStatus 오류");

	    } finally {
	        DBConnection.closeDB(con, ps, rs);
	    }

	    return status;
	}
}
