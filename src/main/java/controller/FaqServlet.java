package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import command.faq.FaqList;
import command.faq.FaqSave;
import command.faq.FaqUpdate;
import command.faq.FaqDelete;
import common.CommonExcute;

@WebServlet("/FaqServlet")
public class FaqServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;


    public FaqServlet() {
        super();
    }


    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");


        String gubun = request.getParameter("t_gubun");

        if (gubun == null) {
            gubun = "list";
        }


        String viewPage = "faq.jsp";

        CommonExcute faq = null;


        try {

            // FAQ 목록 및 검색
            if (gubun.equals("list")) {

                faq = new FaqList();
                faq.execute(request);

                viewPage = "faq.jsp";


            // FAQ 등록, 수정, 삭제
            } else if (gubun.equals("faqSave")
                    || gubun.equals("faqUpdate")
                    || gubun.equals("faqDelete")) {


                // POST 요청만 허용
                if (!"POST".equals(request.getMethod())) {

                    request.setAttribute("t_msg",
                            "INVALID REQUEST.");

                    request.setAttribute("t_url",
                            "FaqServlet");

                } else {

                    // FAQ 등록
                    if (gubun.equals("faqSave")) {

                        faq = new FaqSave();


                    // FAQ 수정
                    } else if (gubun.equals("faqUpdate")) {

                        faq = new FaqUpdate();


                    // FAQ 삭제
                    } else if (gubun.equals("faqDelete")) {

                        faq = new FaqDelete();

                    }

                    faq.execute(request);

                }

                viewPage = "common_alert.jsp";


            } else {

                faq = new FaqList();
                faq.execute(request);

                viewPage = "faq.jsp";

            }


        } catch (NumberFormatException e) {

            request.setAttribute("t_msg", "INVALID FAQ ID.");
            request.setAttribute("t_url", "FaqServlet");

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