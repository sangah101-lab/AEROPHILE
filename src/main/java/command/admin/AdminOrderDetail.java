package command.admin;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExcute;
import dao.OrderDao;
import dto.OrderDetailDto;
import dto.OrderDto;

public class AdminOrderDetail implements CommonExcute {

	@Override
	public void execute(HttpServletRequest request) {
		HttpSession session = request.getSession();
		String sessionID = (String)session.getAttribute("sessionID");
		
		//관리자권한확인
		if(!"admin".equals(sessionID)) {
			request.setAttribute("t_msg", "ACCESS DENIED");
			return;
		}
		
		//주문번호 받기
		long orderId;
		
		try {

            orderId = Long.parseLong(
                request.getParameter("t_orderId"));

        } catch (NumberFormatException e) {

            request.setAttribute("t_msg",
                "INVALID ORDER NUMBER.");

            return;
        }
		
		OrderDao dao = OrderDao.getDao();
		
		//주문상세정보조회
		OrderDto dto = dao.getOrderDetail(orderId, sessionID);
		//주문정보가 없는 경우
		if(dto == null) {
			request.setAttribute("t_msg", "ORDER NOT FOUND.");
			return;
		}
		//구매상품목록조회
		ArrayList<OrderDetailDto> list = dao.getOrderProductList(orderId, sessionID);
		//jsp에 전달
		request.setAttribute("t_dto", dto);
		request.setAttribute("t_list", list);
	}

}
