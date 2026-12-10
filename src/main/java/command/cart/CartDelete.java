package command.cart;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExcute;
import dao.CartDao;

public class CartDelete implements CommonExcute {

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

            // 삭제할 장바구니 번호
            int cartId = Integer.parseInt(
                request.getParameter("cartId"));

            // 장바구니 번호 검사
            if (cartId < 1) {

                request.setAttribute(
                    "t_msg", "INVALID CART ID.");
                return;
            }

            CartDao dao = CartDao.getDao();

            int result = dao.deleteCart(cartId, memberId);

            if (result == 1) {

                request.setAttribute(
                    "t_msg", "PRODUCT REMOVED FROM CART.");

            } else {

                request.setAttribute(
                    "t_msg", "CART DELETE FAILED.");
            }

        } catch (Exception e) {

            e.printStackTrace();

            request.setAttribute(
                "t_msg", "CART DELETE ERROR.");
        }
    }
}