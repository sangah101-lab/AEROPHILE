package command.admin;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExcute;
import dao.OrderDao;

public class AdminOrderStatusUpdate implements CommonExcute {

	@Override
	public void execute(HttpServletRequest request) {
		HttpSession session = request.getSession();
		String sessionID = (String)session.getAttribute("sessionID");
		String url = "AdminSerlvet";
		
		//관리자권환하\ㄱ인
		if(!"admin".equals(sessionID)) {
			request.setAttribute("t_msg", "ACCESS DENIED");
			request.setAttribute("t_url", "IndexServlet");
			return;
		}
		//주문번호받기
		long orderId;
		
		try {

            orderId = Long.parseLong(
                request.getParameter("t_orderId"));

        } catch (NumberFormatException e) {

            request.setAttribute("t_msg",
                "INVALID ORDER NUMBER.");

            request.setAttribute("t_url", url);

            return;
        }

        // 변경할 배송상태 받기
        String status =
            request.getParameter("t_deliveryStatus");

        // 배송상태 확인
        if (!"SHIPPING".equals(status) &&
            !"DELIVERED".equals(status)) {

            request.setAttribute("t_msg",
                "INVALID DELIVERY STATUS.");

            request.setAttribute("t_url", url);

            return;
        }
     // 배송상태 변경
        OrderDao dao = OrderDao.getDao();

        int result =
            dao.orderStatusUpdate(orderId, status);

        if (result == 1) {

            if ("SHIPPING".equals(status)) {

                request.setAttribute("t_msg",
                    "THE ORDER HAS BEEN SHIPPED.");

            } else {

                request.setAttribute("t_msg",
                    "DELIVERY HAS BEEN COMPLETED.");
            }

        } else {

            request.setAttribute("t_msg",
                "FAILED TO UPDATE DELIVERY STATUS.");
        }

        request.setAttribute("t_url", url);
	}

}
