package command.order;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExcute;
import dao.OrderDao;
import dto.OrderDto;

public class OrderSave implements CommonExcute {

	@Override
	public void execute(HttpServletRequest request) {
		HttpSession session = request.getSession();
		String sessionID = (String)session.getAttribute("sessionID");
		
		//로그인확인
		if(sessionID == null || sessionID.isEmpty()) {
			request.setAttribute("t_msg", "PLEASE LOG IN FIRST.");
			request.setAttribute("t_url", "IndecServlet");
			return;
		}
		
		//배송정보받기
		String recipientName = request.getParameter("t_recipientName");
		String phone = request.getParameter("t_phone");
		String postalCode = request.getParameter("t_postalCode");
		String address = request.getParameter("t_address");
		String detailAddress = request.getParameter("t_detailAddress");
		String deliveryMessage = request.getParameter("t_deliveryMessage");
		String paymentMethod = request.getParameter("t_paymentMethod");
		
		//필수 입력값 확인
		if(recipientName == null || recipientName.trim().isEmpty() || phone == null || phone.trim().isEmpty() || postalCode == null || postalCode.trim().isEmpty() || address == null || address.trim().isEmpty()) {
			request.setAttribute("t_msg", "PLEASE ENTER ALL REQUIRED INFORMATION.");
			request.setAttribute("t_url", "OrderServlet?t_gubun=checkout");
			return;
		}
		
		//결제수단 확인
		if(!"CARD".equals(paymentMethod) && !"BANK".equals(paymentMethod) && !"CONVENIENCE".equals(paymentMethod)) {
			request.setAttribute("t_msg", "PLEASE SELECT A PAYMENT METHOD.");
			request.setAttribute("t_url", "OrderServlet?t_gubun=checkout");
			return;			
		}
		
		//주문 정보 dto에 저장
		OrderDto dto = new OrderDto();
		dto.setMemberId(sessionID);
		dto.setRecipientName(recipientName.trim());
		dto.setPhone(phone.trim());
		dto.setPostalCode(postalCode.trim());
		dto.setAddress(address.trim());
		dto.setDetailAddress(detailAddress);
		dto.setDeliveryMessage(deliveryMessage);
		dto.setPaymentMethod(paymentMethod);
		
		//주문 저장
		OrderDao dao = OrderDao.getDao();
		int result = dao.orderSave(dto);
		
		//주문 성공
		if(result == 1) {
			request.setAttribute("orderSuccess", true);
			request.setAttribute("orderId", dto.getOrderId());
			request.setAttribute("totalPrice", dto.getTotalPrice());
			request.setAttribute("t_msg", "YOUR ORDER HAS BEEN PLACED.");
			request.setAttribute("t_url", "OrderServlet?t_gubun=history");
		
		//주문 실패
		} else {
			request.setAttribute("orderSuccess", false);
			request.setAttribute("t_msg", "FAILED TO PLACE YOUR ORDER.");
			request.setAttribute("t_url", "OrderServlet?t_gubun=checkout");
		}
		
	}

}
