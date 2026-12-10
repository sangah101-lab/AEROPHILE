package command.admin;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import common.CommonExcute;
import common.CommonUtil;
import dao.MemberDao;
import dto.MemberDto;

public class AdminMemberList implements CommonExcute {

    @Override
    public void execute(HttpServletRequest request) {

        MemberDao dao = MemberDao.getDao();

        // 검색 조건
        String select = request.getParameter("t_select");
        String search = request.getParameter("t_search");
        String status = request.getParameter("t_status");

        if (select == null) select = "id";
        if (search == null) search = "";
        if (status == null) status = "all";

        // 회원 목록 조회
        List<MemberDto> list = dao.getMemberList(
                select, search, status);

        int totalCount = list.size();

        // 전체 회원 및 상태별 회원 수
        int allCount = dao.getMemberList("id", "", "all").size();
        int activeCount = dao.getMemberList("id", "", "Y").size();
        int inactiveCount = dao.getMemberList("id", "", "N").size();
        int withdrawnCount = dao.getMemberList("id", "", "D").size();

        // 페이징
        int list_setup_count = 10;
        int pageNumber_count = 3;

        String nowPage = request.getParameter("t_clickPage");

        int current_page = 1;
        int total_page = 0;

        if (nowPage != null && !nowPage.equals("")) {
            try {
                current_page = Integer.parseInt(nowPage);
            } catch (NumberFormatException e) {
                current_page = 1;
            }
        }

        total_page = totalCount / list_setup_count;

        int rest = totalCount % list_setup_count;

        if (rest != 0) {
            total_page = total_page + 1;
        }

        if (current_page > total_page) {
            current_page = total_page;
        }

        if (current_page < 1) {
            current_page = 1;
        }

        int start = (current_page - 1) * list_setup_count;
        int end = Math.min(start + list_setup_count, totalCount);

        list = list.subList(start, end);

        String pageDisplay = CommonUtil.getPageSetting(
                current_page, total_page, pageNumber_count);

        // JSP로 전달
        request.setAttribute("t_list", list);
        request.setAttribute("t_select", select);
        request.setAttribute("t_search", search);
        request.setAttribute("t_status", status);

        request.setAttribute("totalCount", totalCount);
        request.setAttribute("allCount", allCount);
        request.setAttribute("activeCount", activeCount);
        request.setAttribute("inactiveCount", inactiveCount);
        request.setAttribute("withdrawnCount", withdrawnCount);

        request.setAttribute("pageDisplay", pageDisplay);
        request.setAttribute("startNo", totalCount - start);
    }
}