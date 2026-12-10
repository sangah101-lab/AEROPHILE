package command.admin;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExcute;
import common.CommonUtil;
import dao.OrderDao;
import dto.OrderDto;

public class AdminOrderList implements CommonExcute {

	@Override
	public void execute(HttpServletRequest request) {
		HttpSession session = request.getSession();
		String sessionID = (String)session.getAttribute("sessionID");
		
		//관리자 권한확인
		if(!"admin".equals(sessionID)) {
			request.setAttribute("t_msg", "ACCESS DENIED");
			request.setAttribute("t_url", "IndexServlet");
			return;
		}
		
		OrderDao dao = OrderDao.getDao();
		
		//검색조건
		String select = request.getParameter("t_select");
		String search = request.getParameter("t_search");
		String status = request.getParameter("t_status");
		
		if(select == null) {
			select = "id";
		}

		if(search == null) {
			search = "";
		}

		if(status == null) {
			status = "all";
		}
		
		//전체주문목록조회
		List<OrderDto> arr = dao.getAllOrderList(select, search, status);
		int totalCount = arr.size();
		
		//배송상태별 주문 건수
		ArrayList<OrderDto> allList = dao.getAllOrderList("id", "", "all");
		int allCount = allList.size();
		int preparingCount = 0;
		int shippingCount = 0;
		int deliveredCount = 0;
		
		for(OrderDto dto : allList) {
			String deliveryStatus = dto.getDeliveryStatus();
			
			if("PREPARING".equals(deliveryStatus)) {
				preparingCount++;
			} else if("SHIPPING".equals(deliveryStatus)) {
				shippingCount++;
			} else if("DELIVERED".equals(deliveryStatus)) {
				deliveredCount++;
			}
		}
		 // 페이징 처리
        int list_setup_count = 10;
        int pageNumber_count = 3;

        String nowPage =
            request.getParameter("t_clickPage");

        int current_page = 1;
        int total_page = 0;

        if (nowPage != null && !nowPage.equals("")) {

            try {

                current_page = Integer.parseInt(nowPage);

            } catch (NumberFormatException e) {

                current_page = 1;
            }
        }

        total_page = totalCount / list_setup_count;

        int rest = totalCount % list_setup_count;

        if (rest != 0) {
            total_page++;
        }

        if (current_page > total_page) {
            current_page = total_page;
        }

        if (current_page < 1) {
            current_page = 1;
        }

        int start =
            (current_page - 1) * list_setup_count;

        int end =
            Math.min(start + list_setup_count, totalCount);

        arr = arr.subList(start, end);

        String pageDisplay = "";

        if (totalCount > 0) {

            pageDisplay = CommonUtil.getPageSetting(
                current_page,
                total_page,
                pageNumber_count);
        }
		
        //jsp전달
        request.setAttribute("t_list", arr);
        request.setAttribute("t_select", select);
        request.setAttribute("t_search", search);
        request.setAttribute("t_status", status);
        request.setAttribute("totalCount", totalCount);
        request.setAttribute("allCount", allCount);
        request.setAttribute("preparingCount", preparingCount);
        request.setAttribute("shippingCount", shippingCount);
        request.setAttribute("deliveredCount", deliveredCount);
        request.setAttribute("pageDisplay", pageDisplay);
        request.setAttribute("startNo", totalCount - start);
	}

}
