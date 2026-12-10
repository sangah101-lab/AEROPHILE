package command.notice;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExcute;
import dao.NoticeDao;

public class NoticeDelete implements CommonExcute {

	@Override
	public void execute(HttpServletRequest request) {
		NoticeDao dao = NoticeDao.getDao();
		
		HttpSession session = request.getSession();
		
		String sessionID = (String)session.getAttribute("sessionID");

		//관리자 권한 확인
		if(!"admin".equals(sessionID)) {
			request.setAttribute("t_msg", "ACCESS DENIED");
			request.setAttribute("t_url", "NoticeServlet");
		
			return;
		}
		
		//삭제할 공지사항 번호
		int noticeId = Integer.parseInt(request.getParameter("t_noticeId"));
		
		//DB삭제
		int result = dao.noticeDelete(noticeId);
		
		String msg = result ==1? "NOTICE HAS BEEN DENIED.":"FAILED TO DELETE NOTICE.";
	
		request.setAttribute("t_msg", msg);
		request.setAttribute("t_url", "NoticeServlet");
	}

}
