package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import command.qna.QnaList;
import command.qna.QnaDetail;
import command.qna.QnaSave;
import command.qna.QnaUpdate;
import command.qna.QnaDelete;
import command.qna.QnaAnswerSave;
import command.qna.QnaAnswerDelete;

import common.CommonExcute;

@WebServlet("/QnaServlet")
public class QnaServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;


    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        response.setContentType("text/html; charset=UTF-8");


        String gubun = request.getParameter("t_gubun");

        if (gubun == null) gubun = "list";


        CommonExcute qna = null;

        String viewPage = "qna.jsp";


        try {

            // 등록, 수정, 삭제는 POST 요청만 허용

            if ("qnaSave".equals(gubun) ||
                "qnaUpdate".equals(gubun) ||
                "qnaDelete".equals(gubun) ||
                "qnaAnswerSave".equals(gubun) ||
                "qnaAnswerDelete".equals(gubun)) {

                if (!"POST".equalsIgnoreCase(request.getMethod())) {

                    response.sendError(
                        HttpServletResponse.SC_METHOD_NOT_ALLOWED
                    );

                    return;

                }

            }


            // 질문 목록

            if (gubun.equals("list")) {

                qna = new QnaList();

                qna.execute(request);

                viewPage = "qna.jsp";


            // 질문 상세보기

            } else if (gubun.equals("detail")) {

                qna = new QnaDetail();

                qna.execute(request);

                viewPage = "common/qnaDetail.jsp";


            // 질문 등록

            } else if (gubun.equals("qnaSave")) {

                qna = new QnaSave();

                qna.execute(request);

                viewPage = "common_alert.jsp";


            // 질문 수정

            } else if (gubun.equals("qnaUpdate")) {

                qna = new QnaUpdate();

                qna.execute(request);

                viewPage = "common_alert.jsp";


            // 질문 삭제

            } else if (gubun.equals("qnaDelete")) {

                qna = new QnaDelete();

                qna.execute(request);

                viewPage = "common_alert.jsp";


            // 관리자 답변 등록 및 수정

            } else if (gubun.equals("qnaAnswerSave")) {

                qna = new QnaAnswerSave();

                qna.execute(request);

                viewPage = "common_alert.jsp";


            // 관리자 답변 삭제

            } else if (gubun.equals("qnaAnswerDelete")) {

                qna = new QnaAnswerDelete();

                qna.execute(request);

                viewPage = "common_alert.jsp";


            // 잘못된 gubun 값이 전달된 경우

            } else {

                qna = new QnaList();

                qna.execute(request);

                viewPage = "qna.jsp";

            }


        } catch (NumberFormatException e) {

            request.setAttribute("t_msg", "INVALID QUESTION ID.");

            request.setAttribute("t_url", "QnaServlet");

            viewPage = "common_alert.jsp";

        }


        RequestDispatcher rd =
                request.getRequestDispatcher(viewPage);

        rd.forward(request, response);

    }


    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);

    }

}