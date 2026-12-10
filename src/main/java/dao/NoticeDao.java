package dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;

import common.DBConnection;
import dto.NoticeDto;

public class NoticeDao {

    private NoticeDao() {}

    private static NoticeDao dao = new NoticeDao();

    public static NoticeDao getDao() {
        return dao;
    }

    // 공지사항 번호 생성
    public int getNoticeId() {

        int no = 1;

        String sql = "SELECT NVL(MAX(NOTICE_ID), 0) + 1 AS NO "
                   + "FROM MY_박상아_AERONOTICE";

        Connection con = null;
        LogPreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = DBConnection.getConnection();
            ps = new LogPreparedStatement(con, sql);
            rs = ps.executeQuery();

            if (rs.next()) {
                no = rs.getInt("NO");
            }

        } catch (Exception e) {
            System.out.println("getNoticeId() 오류");
            e.printStackTrace();

        } finally {
            DBConnection.closeDB(con, ps, rs);
        }

        return no;
    }


    // 공지사항 목록 및 검색
    public ArrayList<NoticeDto> getNoticeList(
            String select, String search) {

        ArrayList<NoticeDto> list = new ArrayList<>();

        // 검색 조건 설정
        String column = "NOTICE_TITLE";

        if ("content".equals(select)) {
            column = "NOTICE_CONTENT";
        }

        if (search == null) {
            search = "";
        }

        String sql = "SELECT NOTICE_ID, NOTICE_TITLE, "
                   + "NOTICE_CONTENT, MEMBER_ID, NOTICE_HIT, "
                   + "TO_CHAR(CREATED_AT, 'YYYY-MM-DD') AS CREATED_AT, "
                   + "TO_CHAR(UPDATED_AT, 'YYYY-MM-DD') AS UPDATED_AT "
                   + "FROM MY_박상아_AERONOTICE "
                   + "WHERE LOWER(" + column + ") LIKE LOWER(?) "
                   + "ORDER BY NOTICE_ID DESC";

        Connection con = null;
        LogPreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = DBConnection.getConnection();
            ps = new LogPreparedStatement(con, sql);

            ps.setString(1, "%" + search + "%");

            rs = ps.executeQuery();

            while (rs.next()) {

                NoticeDto dto = new NoticeDto();

                dto.setNoticeId(rs.getInt("NOTICE_ID"));
                dto.setNoticeTitle(rs.getString("NOTICE_TITLE"));
                dto.setNoticeContent(rs.getString("NOTICE_CONTENT"));
                dto.setMemberId(rs.getString("MEMBER_ID"));
                dto.setNoticeHit(rs.getInt("NOTICE_HIT"));
                dto.setCreatedAt(rs.getString("CREATED_AT"));
                dto.setUpdatedAt(rs.getString("UPDATED_AT"));

                list.add(dto);
            }

        } catch (Exception e) {
            System.out.println("getNoticeList() 오류");
            e.printStackTrace();

        } finally {
            DBConnection.closeDB(con, ps, rs);
        }

        return list;
    }


    // 공지사항 상세보기
    public NoticeDto getNoticeDetail(int noticeId) {

        NoticeDto dto = null;

        String sql = "SELECT NOTICE_ID, NOTICE_TITLE, "
                   + "NOTICE_CONTENT, MEMBER_ID, NOTICE_HIT, "
                   + "TO_CHAR(CREATED_AT, 'YYYY-MM-DD') AS CREATED_AT, "
                   + "TO_CHAR(UPDATED_AT, 'YYYY-MM-DD') AS UPDATED_AT "
                   + "FROM MY_박상아_AERONOTICE "
                   + "WHERE NOTICE_ID = ?";

        Connection con = null;
        LogPreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = DBConnection.getConnection();
            ps = new LogPreparedStatement(con, sql);

            ps.setInt(1, noticeId);

            rs = ps.executeQuery();

            if (rs.next()) {

                dto = new NoticeDto();

                dto.setNoticeId(rs.getInt("NOTICE_ID"));
                dto.setNoticeTitle(rs.getString("NOTICE_TITLE"));
                dto.setNoticeContent(rs.getString("NOTICE_CONTENT"));
                dto.setMemberId(rs.getString("MEMBER_ID"));
                dto.setNoticeHit(rs.getInt("NOTICE_HIT"));
                dto.setCreatedAt(rs.getString("CREATED_AT"));
                dto.setUpdatedAt(rs.getString("UPDATED_AT"));
            }

        } catch (Exception e) {
            System.out.println("getNoticeDetail() 오류");
            e.printStackTrace();

        } finally {
            DBConnection.closeDB(con, ps, rs);
        }

        return dto;
    }


    // 공지사항 등록
    public int noticeSave(NoticeDto dto) {

        int result = 0;

        String sql = "INSERT INTO MY_박상아_AERONOTICE "
                   + "(NOTICE_ID, NOTICE_TITLE, NOTICE_CONTENT, "
                   + "MEMBER_ID, NOTICE_HIT, CREATED_AT, UPDATED_AT) "
                   + "VALUES (?, ?, ?, ?, 0, SYSDATE, SYSDATE)";

        Connection con = null;
        LogPreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = DBConnection.getConnection();
            ps = new LogPreparedStatement(con, sql);

            ps.setInt(1, dto.getNoticeId());
            ps.setString(2, dto.getNoticeTitle());
            ps.setString(3, dto.getNoticeContent());
            ps.setString(4, dto.getMemberId());

            result = ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("noticeSave() 오류");
            e.printStackTrace();

        } finally {
            DBConnection.closeDB(con, ps, rs);
        }

        return result;
    }


    // 공지사항 수정
    public int noticeUpdate(NoticeDto dto) {

        int result = 0;

        String sql = "UPDATE MY_박상아_AERONOTICE "
                   + "SET NOTICE_TITLE = ?, "
                   + "NOTICE_CONTENT = ?, "
                   + "UPDATED_AT = SYSDATE "
                   + "WHERE NOTICE_ID = ?";

        Connection con = null;
        LogPreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = DBConnection.getConnection();
            ps = new LogPreparedStatement(con, sql);

            ps.setString(1, dto.getNoticeTitle());
            ps.setString(2, dto.getNoticeContent());
            ps.setInt(3, dto.getNoticeId());

            result = ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("noticeUpdate() 오류");
            e.printStackTrace();

        } finally {
            DBConnection.closeDB(con, ps, rs);
        }

        return result;
    }


    // 공지사항 삭제
    public int noticeDelete(int noticeId) {

        int result = 0;

        String sql = "DELETE FROM MY_박상아_AERONOTICE "
                   + "WHERE NOTICE_ID = ?";

        Connection con = null;
        LogPreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = DBConnection.getConnection();
            ps = new LogPreparedStatement(con, sql);

            ps.setInt(1, noticeId);

            result = ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("noticeDelete() 오류");
            e.printStackTrace();

        } finally {
            DBConnection.closeDB(con, ps, rs);
        }

        return result;
    }


    // 공지사항 조회수 증가
    public int noticeHit(int noticeId) {

        int result = 0;

        String sql = "UPDATE MY_박상아_AERONOTICE "
                   + "SET NOTICE_HIT = NVL(NOTICE_HIT, 0) + 1 "
                   + "WHERE NOTICE_ID = ?";

        Connection con = null;
        LogPreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = DBConnection.getConnection();
            ps = new LogPreparedStatement(con, sql);

            ps.setInt(1, noticeId);

            result = ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("noticeHit() 오류");
            e.printStackTrace();

        } finally {
            DBConnection.closeDB(con, ps, rs);
        }

        return result;
    }
    
    
    
}