package command.qna;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import common.CommonExcute;
import common.CommonUtil;
import dao.QnaDao;
import dto.QnaDto;

public class QnaList implements CommonExcute {

    @Override
    public void execute(HttpServletRequest request) {

        QnaDao dao = QnaDao.getDao();

        // 검색조건
        String select = request.getParameter("t_select");
        String search = request.getParameter("t_search");

        // 기본값 설정
        if(select == null) {
            select = "title";
        }
        if(search == null) {
            search = "";
        }

        // 질문 목록 가져오기
        List<QnaDto> list = dao.getQnaList(select, search);

        /* paging 설정 start */

        int totalCount = list.size();
        int list_setup_count = 10;
        int pageNumber_count = 3;

        String nowPage = request.getParameter("t_clickPage");

        int current_page = 1;
        int total_page = 0;

        if(nowPage != null && !nowPage.equals("")) {
            try {
                current_page = Integer.parseInt(nowPage);
            } catch(NumberFormatException e) {
                current_page = 1;
            }
        }

        total_page = totalCount / list_setup_count;

        int rest = totalCount % list_setup_count;

        if(rest != 0) total_page = total_page + 1;

        if(current_page > total_page) current_page = total_page;
        if(current_page < 1) current_page = 1;

        int start = (current_page - 1) * list_setup_count;
        int end = Math.min(start + list_setup_count, totalCount);

        list = list.subList(start, end);

        String pageDisplay = CommonUtil.getPageSetting(
                current_page, total_page, pageNumber_count);

        /* paging 설정 end */

        // JSP로 데이터 전달
        request.setAttribute("t_list", list);
        request.setAttribute("t_select", select);
        request.setAttribute("t_search", search);
        request.setAttribute("pageDisplay", pageDisplay);
        request.setAttribute("totalCount", totalCount);
     // 게시글 표시 번호
        request.setAttribute("startNo", totalCount - start);
    }
}