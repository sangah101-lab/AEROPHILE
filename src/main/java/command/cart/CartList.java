package command.cart;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExcute;
import dao.CartDao;
import dto.CartDto;

public class CartList implements CommonExcute {

    @Override
    public void execute(HttpServletRequest request) {

        HttpSession session = request.getSession(false);

        String memberId = null;

        if (session != null) {
            memberId = (String) session.getAttribute("sessionID");
        }

        ArrayList<CartDto> list = new ArrayList<>();

        long total = 0;

        // 로그인한 회원의 장바구니 조회
        if (memberId != null) {

            CartDao dao = CartDao.getDao();

            list = dao.getCartList(memberId);

            // 전체 상품 금액 계산
            for (CartDto dto : list) {

                total += (long) dto.getProductPrice()
                         * dto.getQuantity();
            }
        }

        request.setAttribute("cartList", list);
        request.setAttribute("cartTotal", total);
    }
}