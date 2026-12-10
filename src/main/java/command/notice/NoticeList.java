package command.notice;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import common.CommonExcute;
import common.CommonUtil;
import dao.NoticeDao;
import dto.NoticeDto;

public class NoticeList implements CommonExcute {

    @Override
    public void execute(HttpServletRequest request) {

        NoticeDao dao = NoticeDao.getDao();

        String select = request.getParameter("t_select");
        String search = request.getParameter("t_search");

        if (select == null) select = "title";
        if (search == null) search = "";

        List<NoticeDto> arr = dao.getNoticeList(select, search);

        /* paging 설정 start */

        int totalCount = arr.size();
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

        if (rest != 0) total_page = total_page + 1;

        if (current_page > total_page) current_page = total_page;
        if (current_page < 1) current_page = 1;

        int start = (current_page - 1) * list_setup_count;
        int end = Math.min(start + list_setup_count, totalCount);

        arr = arr.subList(start, end);

        String pageDisplay = CommonUtil.getPageSetting(
                current_page, total_page, pageNumber_count);

        /* paging 설정 end */

        request.setAttribute("t_list", arr);
        request.setAttribute("t_select", select);
        request.setAttribute("t_search", search);
        request.setAttribute("pageDisplay", pageDisplay);
        request.setAttribute("totalCount", totalCount);
     // 게시글 표시 번호
        request.setAttribute("startNo", totalCount - start);
    }
}