package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import command.notice.NoticeList;
import command.notice.NoticeDetail;
import command.notice.NoticeSave;
import command.notice.NoticeUpdate;
import command.notice.NoticeDelete;
import common.CommonExcute;

@WebServlet("/NoticeServlet")
public class NoticeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    public NoticeServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String gubun = request.getParameter("t_gubun");

        if (gubun == null) {
            gubun = "list";
        }

        String viewPage = "notice.jsp";

        CommonExcute notice = null;

        try {

            // 등록, 수정, 삭제는 POST 요청만 허용
            if (("noticeSave".equals(gubun)
                    || "noticeUpdate".equals(gubun)
                    || "noticeDelete".equals(gubun))
                    && !"POST".equals(request.getMethod())) {

                response.sendError(
                        HttpServletResponse.SC_METHOD_NOT_ALLOWED);
                return;
            }

            // 공지사항 목록
            if ("list".equals(gubun)) {

                notice = new NoticeList();
                notice.execute(request);

                viewPage = "notice.jsp";

            // 공지사항 상세보기
            } else if ("detail".equals(gubun)) {

                notice = new NoticeDetail();
                notice.execute(request);

                viewPage = "common/noticeDetail.jsp";

            // 공지사항 등록
            } else if ("noticeSave".equals(gubun)) {

                notice = new NoticeSave();
                notice.execute(request);

                viewPage = "common_alert.jsp";

            // 공지사항 수정
            } else if ("noticeUpdate".equals(gubun)) {

                notice = new NoticeUpdate();
                notice.execute(request);

                viewPage = "common_alert.jsp";

            // 공지사항 삭제
            } else if ("noticeDelete".equals(gubun)) {

                notice = new NoticeDelete();
                notice.execute(request);

                viewPage = "common_alert.jsp";

            // 기본 목록
            } else {

                notice = new NoticeList();
                notice.execute(request);

                viewPage = "notice.jsp";
            }

        } catch (NumberFormatException e) {

            request.setAttribute("t_msg", "INVALID NOTICE ID.");
            request.setAttribute("t_url", "NoticeServlet");

            viewPage = "common_alert.jsp";
        }

        RequestDispatcher dispatcher =
                request.getRequestDispatcher(viewPage);

        dispatcher.forward(request, response);
    }


    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);
    }

}