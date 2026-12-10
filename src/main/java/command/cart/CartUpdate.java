package command.cart;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExcute;
import dao.CartDao;

public class CartUpdate implements CommonExcute {

    @Override
    public void execute(HttpServletRequest request) {

        request.setAttribute("t_url", "ProductServlet");

        HttpSession session = request.getSession(false);

        // 로그인 확인
        if (session == null ||
            session.getAttribute("sessionID") == null) {

            request.setAttribute(
                "t_msg", "PLEASE LOGIN FIRST.");
            return;
        }

        String memberId =
            (String) session.getAttribute("sessionID");

        try {

            // 장바구니 번호
            int cartId = Integer.parseInt(
                request.getParameter("cartId"));

            // 변경할 수량
            int quantity = Integer.parseInt(
                request.getParameter("quantity"));

            // 입력값 검사
            if (cartId < 1 ||
                quantity < 1 || quantity > 99999) {

                request.setAttribute(
                    "t_msg", "INVALID QUANTITY.");
                return;
            }

            CartDao dao = CartDao.getDao();

            int result = dao.updateCart(
                cartId, memberId, quantity);

            if (result == 1) {

                request.setAttribute(
                    "t_msg", "CART UPDATED.");

            } else {

                request.setAttribute(
                    "t_msg", "CART UPDATE FAILED.");
            }

        } catch (Exception e) {

            e.printStackTrace();

            request.setAttribute(
                "t_msg", "CART UPDATE ERROR.");
        }
    }
}