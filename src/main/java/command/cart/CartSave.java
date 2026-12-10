package command.cart;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExcute;
import dao.CartDao;
import dto.CartDto;

public class CartSave implements CommonExcute {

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

            int productId = Integer.parseInt(
                request.getParameter("productId"));

            int quantity = Integer.parseInt(
                request.getParameter("quantity"));

            // 상품 번호 및 수량 검사
            if (productId < 1 || productId > 99 ||
                quantity < 1 || quantity > 99999) {

                request.setAttribute(
                    "t_msg", "INVALID PRODUCT DATA.");
                return;
            }

            CartDao dao = CartDao.getDao();

            // 장바구니에 이미 담긴 상품인지 확인
            int count = dao.checkCart(memberId, productId);

            int result = 0;

            if (count > 0) {

                // 기존 상품이면 수량 증가
                result = dao.addQuantity(
                    memberId, productId, quantity);

            } else if (count == 0) {

                // 새로운 상품이면 INSERT
                CartDto dto = new CartDto();

                dto.setCartId(dao.getCartNo());
                dto.setMemberId(memberId);
                dto.setProductId(productId);
                dto.setQuantity(quantity);

                if (dto.getCartId() > 0) {
                    result = dao.saveCart(dto);
                }
            }

            if (result == 1) {

                request.setAttribute(
                    "t_msg", "ADDED TO YOUR CART.");

            } else {

                request.setAttribute(
                    "t_msg", "FAILED TO ADD PRODUCT.");
            }

        } catch (Exception e) {

            e.printStackTrace();

            request.setAttribute(
                "t_msg", "CART SAVE ERROR.");
        }
    }
}