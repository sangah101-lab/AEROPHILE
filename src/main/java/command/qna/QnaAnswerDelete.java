package command.qna;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExcute;
import dao.QnaDao;

public class QnaAnswerDelete implements CommonExcute {

	@Override
	public void execute(HttpServletRequest request) {
		QnaDao dao = QnaDao.getDao();
		//로그인정보가져오기
		HttpSession session = request.getSession();
		String sessionID = (String)session.getAttribute("sessionID");
		
		//관리자권한확인
		if(!"admin".equals(sessionID)) {
			request.setAttribute("t_msg", "ACCESS DENIED.");
			request.setAttribute("t_url", "QnaServlet");
			
			return;
		}
		//질문번호가져오기
		int qnaId = Integer.parseInt(request.getParameter("t_qnaId"));
		
		//관리자답변삭제
		int result = dao.qnaDelete(qnaId, sessionID);
		
		String msg = result ==1? "ANSWER HAS BEEN DELETED.":"FAILED TO DELETE ANSWER.";
	
		request.setAttribute("t_msg", msg); 
		request.setAttribute("t_url", "QnaServlet"); 
	
	}

}
