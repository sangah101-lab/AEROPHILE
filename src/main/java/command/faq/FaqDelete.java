package command.faq;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExcute;
import dao.FaqDao;

public class FaqDelete implements CommonExcute {

	@Override
	public void execute(HttpServletRequest request) {
		HttpSession session = request.getSession();
		
		String sessionID = (String)session.getAttribute("sessionID");
		
		//관리자 권한 확인
		if(!"admin".equals(sessionID)) {
			
			request.setAttribute("t_msg", "ACCESS DENIED.");
			request.setAttribute("t_url", "FaqServlet");
			
			return;
		}

		//삭제할 FAQ 번호 받기
		int faqId = Integer.parseInt(request.getParameter("t_faqId"));
		
		FaqDao dao = FaqDao.getDao();
		
		//DB삭제
		int result = dao.faqDelete(faqId);
		
		//삭제결과
		String msg = result ==1? "FAQ HAS BEEN DELETED.":"FAILED TO DELETE FAQ.";
	
		request.setAttribute("t_msg", msg);
		request.setAttribute("t_url", "FaqServlet");
	}

}
