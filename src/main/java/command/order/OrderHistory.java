package command.order;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExcute;
import dao.OrderDao;
import dto.OrderDto;

public class OrderHistory implements CommonExcute {

	@Override
	public void execute(HttpServletRequest request) {
		HttpSession session = request.getSession();
		String sessionID = (String)session.getAttribute("sessionID");
		
		//로그인 확인
		if(sessionID == null || sessionID.isEmpty()) {
			request.setAttribute("t_msg", "PLEASE LOG IN FIRST.");
			request.setAttribute("t_url", "IndexServlet");
			return;
		}

		OrderDao dao = OrderDao.getDao();
		
		//회원별 구매내역 조회
		ArrayList<OrderDto> list = dao.getOrderList(sessionID);
		
		//전체 주문 건수
		int totalCount = list.size();
		
		//jsp에 전달
		request.setAttribute("t_list", list);
		request.setAttribute("totalCount", totalCount);
		
	}

}
