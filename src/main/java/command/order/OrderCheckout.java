package command.order;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExcute;
import dao.CartDao;
import dto.CartDto;

public class OrderCheckout implements CommonExcute {

	@Override
	public void execute(HttpServletRequest request) {
		HttpSession session = request.getSession();
		String sessionID = (String)session.getAttribute("sessionID");
		
		//로그인확인
		if(sessionID == null || sessionID.isEmpty()) {
			request.setAttribute("t_msg", "PLEASE LOG IN FIRST.");
			request.setAttribute("t_url", "IndexServlet");
			return;
		}

		CartDao dao = CartDao.getDao();
		
		//회원별 장바구니 조회
		ArrayList<CartDto> list = dao.getCartList(sessionID);
		
		//장바구니 비어있는 경우
		if(list.isEmpty()) {
			request.setAttribute("t_msg", "YOUR SHOPPING CART IS EMPTY.");
			request.setAttribute("t_url", "ProductServlet");
			return;
		}
		
		//총 주문금액 계산
		long totalPrice = 0;
		for(CartDto dto : list) {
			totalPrice += (long)dto.getProductPrice() * dto.getQuantity();			
		}
		
		//jsp에 전달
		request.setAttribute("t_list", list);
		request.setAttribute("totalPrice", totalPrice);
	}

}
