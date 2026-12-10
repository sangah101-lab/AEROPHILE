package dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;

import common.DBConnection;
import dto.QnaDto;

public class QnaDao {

    private static QnaDao dao = new QnaDao();

    private QnaDao() {

    }

    public static QnaDao getDao() {
        return dao;
    }


    // 질문 번호 생성

    public int getQnaId() {

        Connection con = null;
        LogPreparedStatement ps = null;
        ResultSet rs = null;

        int qnaId = 1;

        String query =
            "SELECT NVL(MAX(QNA_ID), 0) + 1 AS NO " +
            "FROM MY_박상아_AEROQNA";

        try {

            con = DBConnection.getConnection();
            ps = new LogPreparedStatement(con, query);
            rs = ps.executeQuery();

            if (rs.next()) {
                qnaId = rs.getInt("NO");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnection.closeDB(con, ps, rs);
        }

        return qnaId;

    }


    // 질문 목록 및 검색

    public ArrayList<QnaDto> getQnaList(String select, String search) {

        Connection con = null;
        LogPreparedStatement ps = null;
        ResultSet rs = null;

        ArrayList<QnaDto> list = new ArrayList<QnaDto>();

        String column = "QNA_TITLE";

        if ("content".equals(select)) {
            column = "QNA_CONTENT";
        } else if ("writer".equals(select)) {
            column = "MEMBER_ID";
        }

        String query =
            "SELECT QNA_ID, QNA_TITLE, QNA_CONTENT, " +
            "MEMBER_ID, QNA_HIT, " +
            "TO_CHAR(CREATED_AT, 'YYYY-MM-DD') AS CREATED_AT, " +
            "TO_CHAR(UPDATED_AT, 'YYYY-MM-DD') AS UPDATED_AT, " +
            "QNA_ANSWER, ANSWER_ID, " +
            "TO_CHAR(ANSWER_DATE, 'YYYY-MM-DD') AS ANSWER_DATE " +
            "FROM MY_박상아_AEROQNA " +
            "WHERE UPPER(" + column + ") LIKE UPPER(?) " +
            "ORDER BY QNA_ID DESC";

        try {

            con = DBConnection.getConnection();
            ps = new LogPreparedStatement(con, query);

            ps.setString(1, "%" + search + "%");

            rs = ps.executeQuery();

            while (rs.next()) {

                QnaDto dto = new QnaDto(

                    rs.getInt("QNA_ID"),
                    rs.getString("QNA_TITLE"),
                    rs.getString("QNA_CONTENT"),
                    rs.getString("MEMBER_ID"),
                    rs.getInt("QNA_HIT"),
                    rs.getString("CREATED_AT"),
                    rs.getString("UPDATED_AT"),
                    rs.getString("QNA_ANSWER"),
                    rs.getString("ANSWER_ID"),
                    rs.getString("ANSWER_DATE")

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


    // 질문 상세보기

    public QnaDto getQnaDetail(int qnaId) {

        Connection con = null;
        LogPreparedStatement ps = null;
        ResultSet rs = null;

        QnaDto dto = null;

        String query =
            "SELECT QNA_ID, QNA_TITLE, QNA_CONTENT, " +
            "MEMBER_ID, QNA_HIT, " +
            "TO_CHAR(CREATED_AT, 'YYYY-MM-DD') AS CREATED_AT, " +
            "TO_CHAR(UPDATED_AT, 'YYYY-MM-DD') AS UPDATED_AT, " +
            "QNA_ANSWER, ANSWER_ID, " +
            "TO_CHAR(ANSWER_DATE, 'YYYY-MM-DD') AS ANSWER_DATE " +
            "FROM MY_박상아_AEROQNA " +
            "WHERE QNA_ID = ?";

        try {

            con = DBConnection.getConnection();
            ps = new LogPreparedStatement(con, query);

            ps.setInt(1, qnaId);

            rs = ps.executeQuery();

            if (rs.next()) {

                dto = new QnaDto(

                    rs.getInt("QNA_ID"),
                    rs.getString("QNA_TITLE"),
                    rs.getString("QNA_CONTENT"),
                    rs.getString("MEMBER_ID"),
                    rs.getInt("QNA_HIT"),
                    rs.getString("CREATED_AT"),
                    rs.getString("UPDATED_AT"),
                    rs.getString("QNA_ANSWER"),
                    rs.getString("ANSWER_ID"),
                    rs.getString("ANSWER_DATE")

                );

            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnection.closeDB(con, ps, rs);
        }

        return dto;

    }


    // 질문 등록

    public int qnaSave(QnaDto dto) {

        Connection con = null;
        LogPreparedStatement ps = null;

        int result = 0;

        String query =
            "INSERT INTO MY_박상아_AEROQNA " +
            "(QNA_ID, QNA_TITLE, QNA_CONTENT, MEMBER_ID, " +
            "QNA_HIT, CREATED_AT, UPDATED_AT) " +
            "VALUES (?, ?, ?, ?, 0, SYSDATE, SYSDATE)";

        try {

            con = DBConnection.getConnection();
            ps = new LogPreparedStatement(con, query);

            ps.setInt(1, dto.getQnaId());
            ps.setString(2, dto.getQnaTitle());
            ps.setString(3, dto.getQnaContent());
            ps.setString(4, dto.getMemberId());

            result = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnection.closeDB(con, ps, null);
        }

        return result;

    }


    // 질문 수정 (작성자 본인만)

    public int qnaUpdate(QnaDto dto) {

        Connection con = null;
        LogPreparedStatement ps = null;

        int result = 0;

        String query =
            "UPDATE MY_박상아_AEROQNA " +
            "SET QNA_TITLE = ?, QNA_CONTENT = ?, " +
            "UPDATED_AT = SYSDATE " +
            "WHERE QNA_ID = ? AND MEMBER_ID = ?";

        try {

            con = DBConnection.getConnection();
            ps = new LogPreparedStatement(con, query);

            ps.setString(1, dto.getQnaTitle());
            ps.setString(2, dto.getQnaContent());
            ps.setInt(3, dto.getQnaId());
            ps.setString(4, dto.getMemberId());

            result = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnection.closeDB(con, ps, null);
        }

        return result;

    }


    // 질문 삭제 (작성자 또는 관리자)

    public int qnaDelete(int qnaId, String memberId) {

        Connection con = null;
        LogPreparedStatement ps = null;

        int result = 0;

        String query =
            "DELETE FROM MY_박상아_AEROQNA " +
            "WHERE QNA_ID = ? " +
            "AND (MEMBER_ID = ? OR ? = 'admin')";

        try {

            con = DBConnection.getConnection();
            ps = new LogPreparedStatement(con, query);

            ps.setInt(1, qnaId);
            ps.setString(2, memberId);
            ps.setString(3, memberId);

            result = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnection.closeDB(con, ps, null);
        }

        return result;

    }


    // 조회수 증가

    public int qnaHit(int qnaId) {

        Connection con = null;
        LogPreparedStatement ps = null;

        int result = 0;

        String query =
            "UPDATE MY_박상아_AEROQNA " +
            "SET QNA_HIT = NVL(QNA_HIT, 0) + 1 " +
            "WHERE QNA_ID = ?";

        try {

            con = DBConnection.getConnection();
            ps = new LogPreparedStatement(con, query);

            ps.setInt(1, qnaId);

            result = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnection.closeDB(con, ps, null);
        }

        return result;

    }


    // 관리자 답변 등록 및 수정

    public int qnaAnswerSave(QnaDto dto) {

        Connection con = null;
        LogPreparedStatement ps = null;

        int result = 0;

        if (!"admin".equals(dto.getAnswerId())) {
            return result;
        }

        String query =
            "UPDATE MY_박상아_AEROQNA " +
            "SET QNA_ANSWER = ?, ANSWER_ID = ?, " +
            "ANSWER_DATE = SYSDATE " +
            "WHERE QNA_ID = ?";

        try {

            con = DBConnection.getConnection();
            ps = new LogPreparedStatement(con, query);

            ps.setString(1, dto.getQnaAnswer());
            ps.setString(2, dto.getAnswerId());
            ps.setInt(3, dto.getQnaId());

            result = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnection.closeDB(con, ps, null);
        }

        return result;

    }


    // 관리자 답변 삭제

    public int qnaAnswerDelete(int qnaId, String memberId) {

        Connection con = null;
        LogPreparedStatement ps = null;

        int result = 0;

        if (!"admin".equals(memberId)) {
            return result;
        }

        String query =
            "UPDATE MY_박상아_AEROQNA " +
            "SET QNA_ANSWER = NULL, " +
            "ANSWER_ID = NULL, " +
            "ANSWER_DATE = NULL " +
            "WHERE QNA_ID = ?";

        try {

            con = DBConnection.getConnection();
            ps = new LogPreparedStatement(con, query);

            ps.setInt(1, qnaId);

            result = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnection.closeDB(con, ps, null);
        }

        return result;

    }

}