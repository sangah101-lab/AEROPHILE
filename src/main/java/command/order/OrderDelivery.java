package command.order;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExcute;
import dao.OrderDao;
import dto.OrderDto;

public class OrderDelivery implements CommonExcute {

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

		OrderDao dao = OrderDao.getDao();
		
		//회원별 주문 목록 조회
		ArrayList<OrderDto> list = dao.getOrderList(sessionID);
		
		int preparingCount = 0;
		int shippingCount = 0;
		int deliveredCount = 0;
		
		//배송상태별 주문 건수
		for(OrderDto dto : list) {
			String status = dto.getDeliveryStatus();
			if("PREPARING".equals(status)) {
				preparingCount++;	
			} else if("SHIPPING".equals(status)) {
				shippingCount++;
			} else if("DELIVERED".equals(status)) {
				deliveredCount++;
			}
		}
		//jsp에 전달
		request.setAttribute("t_list", list);
		request.setAttribute("totalCount", list.size());
		request.setAttribute("preparingCount", preparingCount);
		request.setAttribute("shippingCount", shippingCount);
		request.setAttribute("deliveredCount", deliveredCount);
	}

}
