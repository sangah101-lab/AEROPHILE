package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import command.cart.CartList;
import command.cart.CartSave;
import command.cart.CartUpdate;
import command.cart.CartDelete;
import common.CommonExcute;

@WebServlet("/CartServlet")
public class CartServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String gubun = request.getParameter("t_gubun");

        if (gubun == null || gubun.trim().isEmpty()) {
            gubun = "cartList";
        }

        // 로그인 확인
        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("sessionID") == null) {

            response.setStatus(
                HttpServletResponse.SC_UNAUTHORIZED);

            response.getWriter().print("PLEASE LOGIN FIRST.");
            return;
        }

        CommonExcute cart = null;

        // 장바구니 목록
        if (gubun.equals("cartList")) {

            cart = new CartList();
            cart.execute(request);

            RequestDispatcher rd =
                request.getRequestDispatcher("/common/cartList.jsp");

            rd.forward(request, response);
            return;
        }

        // 등록, 수정, 삭제는 POST만 허용
        if (!"POST".equals(request.getMethod())) {

            response.sendError(
                HttpServletResponse.SC_METHOD_NOT_ALLOWED);
            return;
        }

        // 장바구니 상품 추가
        if (gubun.equals("cartSave")) {

            cart = new CartSave();

        // 장바구니 수량 변경
        } else if (gubun.equals("cartUpdate")) {

            cart = new CartUpdate();

        // 장바구니 상품 삭제
        } else if (gubun.equals("cartDelete")) {

            cart = new CartDelete();

        } else {

            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        cart.execute(request);

        // JavaScript로 처리 결과 전달
        response.setContentType("text/plain;charset=UTF-8");

        String msg = (String) request.getAttribute("t_msg");

        response.getWriter().print(msg);
    }


    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);
    }
}