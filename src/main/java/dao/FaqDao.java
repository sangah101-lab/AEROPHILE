package dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;

import common.DBConnection;
import dto.FaqDto;

public class FaqDao {

    private static FaqDao dao = new FaqDao();

    private FaqDao() {
    }

    public static FaqDao getDao() {
        return dao;
    }


    // FAQ 번호 생성
    public int getFaqId() {

        int faqId = 1;

        Connection con = null;
        LogPreparedStatement ps = null;
        ResultSet rs = null;

        String query = "SELECT NVL(MAX(FAQ_ID), 0) + 1 AS NO "
                     + "FROM MY_박상아_AEROFAQ";

        try {

            con = DBConnection.getConnection();
            ps = new LogPreparedStatement(con, query);
            rs = ps.executeQuery();

            if (rs.next()) {
                faqId = rs.getInt("NO");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnection.closeDB(con, ps, rs);
        }

        return faqId;
    }


    // FAQ 목록 및 검색
    public ArrayList<FaqDto> getFaqList(String select, String search) {

        ArrayList<FaqDto> list = new ArrayList<>();

        Connection con = null;
        LogPreparedStatement ps = null;
        ResultSet rs = null;

        String column = "FAQ_QUESTION";

        if ("answer".equals(select)) {
            column = "FAQ_ANSWER";
        }

        String query = "SELECT FAQ_ID, FAQ_QUESTION, FAQ_ANSWER, MEMBER_ID, "
                     + "TO_CHAR(CREATED_AT, 'YYYY-MM-DD') AS CREATED_AT, "
                     + "TO_CHAR(UPDATED_AT, 'YYYY-MM-DD') AS UPDATED_AT "
                     + "FROM MY_박상아_AEROFAQ "
                     + "WHERE UPPER(" + column + ") LIKE UPPER(?) "
                     + "ORDER BY FAQ_ID DESC";

        try {

            con = DBConnection.getConnection();
            ps = new LogPreparedStatement(con, query);

            ps.setString(1, "%" + search + "%");

            rs = ps.executeQuery();

            while (rs.next()) {

                FaqDto dto = new FaqDto(
                    rs.getInt("FAQ_ID"),
                    rs.getString("FAQ_QUESTION"),
                    rs.getString("FAQ_ANSWER"),
                    rs.getString("MEMBER_ID"),
                    rs.getString("CREATED_AT"),
                    rs.getString("UPDATED_AT")
                );

                list.add(dto);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnection.closeDB(con, ps, rs);
        }

        return list;
    }


    // FAQ 등록
    public int faqSave(FaqDto dto) {

        int result = 0;

        Connection con = null;
        LogPreparedStatement ps = null;

        String query = "INSERT INTO MY_박상아_AEROFAQ "
                     + "(FAQ_ID, FAQ_QUESTION, FAQ_ANSWER, "
                     + "MEMBER_ID, CREATED_AT, UPDATED_AT) "
                     + "VALUES (?, ?, ?, ?, SYSDATE, SYSDATE)";

        try {

            con = DBConnection.getConnection();
            ps = new LogPreparedStatement(con, query);

            ps.setInt(1, dto.getFaqId());
            ps.setString(2, dto.getFaqQuestion());
            ps.setString(3, dto.getFaqAnswer());
            ps.setString(4, dto.getMemberId());

            result = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnection.closeDB(con, ps, null);
        }

        return result;
    }


    // FAQ 수정
    public int faqUpdate(FaqDto dto) {

        int result = 0;

        Connection con = null;
        LogPreparedStatement ps = null;

        String query = "UPDATE MY_박상아_AEROFAQ "
                     + "SET FAQ_QUESTION = ?, "
                     + "FAQ_ANSWER = ?, "
                     + "UPDATED_AT = SYSDATE "
                     + "WHERE FAQ_ID = ?";

        try {

            con = DBConnection.getConnection();
            ps = new LogPreparedStatement(con, query);

            ps.setString(1, dto.getFaqQuestion());
            ps.setString(2, dto.getFaqAnswer());
            ps.setInt(3, dto.getFaqId());

            result = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnection.closeDB(con, ps, null);
        }

        return result;
    }


    // FAQ 삭제
    public int faqDelete(int faqId) {

        int result = 0;

        Connection con = null;
        LogPreparedStatement ps = null;

        String query = "DELETE FROM MY_박상아_AEROFAQ "
                     + "WHERE FAQ_ID = ?";

        try {

            con = DBConnection.getConnection();
            ps = new LogPreparedStatement(con, query);

            ps.setInt(1, faqId);

            result = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnection.closeDB(con, ps, null);
        }

        return result;
    }

    
    
}