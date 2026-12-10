package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import command.admin.AdminMemberList;
import command.admin.AdminMemberDetail;
import command.admin.AdminMemberStatusUpdate;
import command.admin.AdminOrderList;
import command.admin.AdminOrderDetail;
import command.admin.AdminOrderStatusUpdate;

import common.CommonExcute;

@WebServlet("/AdminServlet")
public class AdminServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    public AdminServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        HttpSession session = request.getSession();
        String sessionID = (String) session.getAttribute("sessionID");

        // 관리자 접근 권한 확인
        if (!"admin".equals(sessionID)) {
            request.setAttribute("t_msg", "ACCESS DENIED.");
            request.setAttribute("t_url", "IndexServlet");

            RequestDispatcher rd = request.getRequestDispatcher("common_alert.jsp");
            rd.forward(request, response);
            return;
        }

        String gubun = request.getParameter("t_gubun");

        // 현재 관리자 메뉴 확인
        if (gubun == null || gubun.equals("")) {
            gubun = (String) session.getAttribute("adminMenu");

            if (gubun == null || gubun.equals("")) {
                gubun = "list";
            }
        }

        CommonExcute admin = null;
        String viewPage = "admin.jsp";

        // ==============================
        // 회원 관리
        // ==============================

        // 회원 목록 및 검색
        if (gubun.equals("list")) {

            session.setAttribute("adminMenu", "list");

            admin = new AdminMemberList();
            admin.execute(request);

            viewPage = "admin.jsp";

        // 회원 상세정보
        } else if (gubun.equals("detail")) {

            admin = new AdminMemberDetail();
            admin.execute(request);

            viewPage = "common/adminDetail.jsp";

        // 회원 활성화 및 비활성화
        } else if (gubun.equals("memberStatusUpdate")) {

            if (!"POST".equalsIgnoreCase(request.getMethod())) {
                response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
                return;
            }

            session.setAttribute("adminMenu", "list");

            admin = new AdminMemberStatusUpdate();
            admin.execute(request);

            viewPage = "common_alert.jsp";

        // ==============================
        // 주문 관리
        // ==============================

        // 전체 주문 목록 및 검색
        } else if (gubun.equals("orderList")) {

            session.setAttribute("adminMenu", "orderList");

            admin = new AdminOrderList();
            admin.execute(request);

            // 배송상태 변경 결과 가져오기
            String orderMsg = (String) session.getAttribute("orderMsg");

            if (orderMsg != null) {
                request.setAttribute("orderMsg", orderMsg);
                session.removeAttribute("orderMsg");
            }

            viewPage = "adminOrder.jsp";

        // 주문 상세정보
        } else if (gubun.equals("orderDetail")) {

            admin = new AdminOrderDetail();
            admin.execute(request);

            viewPage = "common/adminOrderDetail.jsp";

        // 배송상태 변경
        } else if (gubun.equals("orderStatusUpdate")) {

            if (!"POST".equalsIgnoreCase(request.getMethod())) {
                response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
                return;
            }

            admin = new AdminOrderStatusUpdate();
            admin.execute(request);

            // 주문관리 화면 유지
            session.setAttribute("adminMenu", "orderList");

            // 배송상태 변경 결과 저장
            session.setAttribute("orderMsg", request.getAttribute("t_msg"));

            // 주문관리 화면으로 다시 이동
            response.sendRedirect(request.getContextPath() + "/AdminServlet");
            return;

        // 기본 회원관리 화면
        } else {

            session.setAttribute("adminMenu", "list");

            admin = new AdminMemberList();
            admin.execute(request);

            viewPage = "admin.jsp";
        }

        RequestDispatcher rd = request.getRequestDispatcher(viewPage);
        rd.forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);
    }
}