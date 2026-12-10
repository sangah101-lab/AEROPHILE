package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import command.order.OrderCheckout;
import command.order.OrderDelivery;
import command.order.OrderDetail;
import command.order.OrderHistory;
import command.order.OrderSave;
import common.CommonExcute;
import dao.MemberDao;

/**
 * Servlet implementation class OrderServlet
 */
@WebServlet("/OrderServlet")
public class OrderServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public OrderServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html; charset=UTF-8");
		
		HttpSession session = request.getSession();
		String sessionID = (String)session.getAttribute("sessionID");
		String gubun = request.getParameter("t_gubun");
		if(gubun == null || gubun.trim().isEmpty()) {
			gubun ="history";
		}
		
		CommonExcute order = null;
		String viewPage = "";
		
		//로그인확인
		if(sessionID == null || sessionID.isEmpty()) {
			request.setAttribute("t_msg", "PLEASE LOG IN FIRST.");
			request.setAttribute("t_url", "IndexServlet");
			viewPage = "common.alert.jsp";
			
		//활성화된 회원인지 확인
		} else if (!"Y".equals(MemberDao.getDao().getMemberStatus(sessionID))) {
			session.invalidate();
			request.setAttribute("t_msg", "YOUR ACCOUNT IS NOT AVAILABLE.");
			request.setAttribute("t_url", "IndexServlet");
			viewPage = "common_alert.jsp";
		//주문확인
		} else if (gubun.equals("checkout")) {
			order = new OrderCheckout();
			order.execute(request);
			
			if(request.getAttribute("t_msg") != null) {
				viewPage = "common_alert.jsp";
			}else {
				viewPage = "checkout.jsp";
			}
		//주문저장
		} else if (gubun.equals("orderSave")) {
			//POST요청만 허용
			if(!"POST".equals(request.getMethod())) {
				response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
				return;
			}
			
			order = new OrderSave();
			order.execute(request);
			
			if(Boolean.TRUE.equals(request.getAttribute("orderSuccess"))) {
				//주문 성공 정보 세션에 임시 저장
				session.setAttribute("orderSuccess", true);
				session.setAttribute("orderId", request.getAttribute("orderId"));
				session.setAttribute("orderTotalPrice", request.getAttribute("totalPrice"));
				response.sendRedirect(request.getContextPath()+"/OrderServlet?t_gubun=history");
				
				return;
			}else {
				viewPage = "common_alert.jsp";
			}
		
		//구매내역
		}else if(gubun.equals("history")) {
			order = new OrderHistory();
			order.execute(request);
			
			//주문완료팝업정보전달
			if(Boolean.TRUE.equals(session.getAttribute("orderSuccess"))) {
				request.setAttribute("orderSuccess", true);
				request.setAttribute("orderId", session.getAttribute("orderId"));
				request.setAttribute("orderTotalPrice", session.getAttribute("orderTotalPrice"));
				
				//팝업이 한 번만 나타나도록 삭제
				session.removeAttribute("orderSuccess");
				session.removeAttribute("orderId");
				session.removeAttribute("orderTotalPrice");	
			}
			viewPage = "orderHistory.jsp";
			
		//주문 상세보기
		}else if(gubun.equals("detail")) {
			order = new OrderDetail();
			order.execute(request);
			viewPage = "common/orderDetail.jsp";
		
		//배송현황
		}else if (gubun.equals("delivery")) {
			order = new OrderDelivery();
			order.execute(request);
			viewPage = "delivery.jsp";
			
		//잘못된 요청	
		}else {
			request.setAttribute("t_msg", "INVALID REQUEST.");
			request.setAttribute("t_url", "IndexServlet");
			viewPage = "common_alert.jsp";
		}
		
		RequestDispatcher dispatcher = request.getRequestDispatcher(viewPage);
		
		dispatcher.forward(request, response);
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
