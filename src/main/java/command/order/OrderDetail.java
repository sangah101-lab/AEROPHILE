package command.order;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExcute;
import dao.OrderDao;
import dto.OrderDetailDto;
import dto.OrderDto;

public class OrderDetail implements CommonExcute {

	@Override
	public void execute(HttpServletRequest request) {
		HttpSession session = request.getSession();
		String sessionID = (String)session.getAttribute("sessionID");
		
		//로그인확인
		if(sessionID == null || sessionID.isEmpty()) {
			request.setAttribute("t_msg", "PLEASE LOG IN FIRST.");
			return;
		}
		
		
		//주문번호받기
		long orderId;
		try {
			orderId = Long.parseLong(request.getParameter("t_orderId"));
		} catch (NumberFormatException e) {
			request.setAttribute("t_msg", "INVALID ORDER NUMBER.");
			return;
		}
		
		OrderDao dao = OrderDao.getDao();
		
		//주문상세정보조회
		OrderDto dto = dao.getOrderDetail(orderId, sessionID);
		
		//주문이 없거나 조회 권한이 없는 경우
		if(dto == null) {
			request.setAttribute("t_msg", "ORDER NOT FOUND.");
			return;
		}
		
		//주문 상품 목록 조회
		ArrayList<OrderDetailDto> list = dao.getOrderProductList(orderId, sessionID);
		
		//jsp에 전달
		request.setAttribute("t_dto", dto);
		request.setAttribute("t_list", list);
	}

}
