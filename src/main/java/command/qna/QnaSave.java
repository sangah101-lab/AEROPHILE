package command.qna;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExcute;
import dao.QnaDao;
import dto.QnaDto;

public class QnaSave implements CommonExcute {

	@Override
	public void execute(HttpServletRequest request) {
		
		QnaDao dao = QnaDao.getDao();
		
		//로그인 정보 가져오기
		HttpSession session = request.getSession();
		String sessionID = (String)session.getAttribute("sessionID");
		
		//로그인 여부 확인
		if(sessionID == null || sessionID.isEmpty()) {
			request.setAttribute("t_msg", "PLEASE LOG IN FIRST");
			request.setAttribute("t_url", "Qnaservlet");
		
			return;
		}
		
		//질문 데이터 가져오기
		String title = request.getParameter("t_title");
		String content = request.getParameter("t_content");
		
		//빈 입력값 검사
		if(title == null || title.trim().isEmpty() || content == null || content.trim().isEmpty()) {
			
			request.setAttribute("t_msg", "PLEASE ENTER TITLE AND CONTENT.");
			request.setAttribute("t_url", "QnaServlet");
			
			return;
			
		}
		
		//새로운 질문 번호 생성
		int qnaId = dao.getQnaId();
		
		//Dto에 데이터 저장
		QnaDto dto = new QnaDto();
		
		dto.setQnaId(qnaId);
		dto.setQnaTitle(title);
		dto.setQnaContent(content);
		dto.setMemberId(sessionID);
		
		//DB에 질문 등록
		int result = dao.qnaSave(dto);
		
		//등록결과
		String msg = result ==1? "YOUR QUESTION HAS BEEN POSTED.":"FAILED TP POST QUESTION.";
		
		request.setAttribute("t_msg", msg);
		request.setAttribute("t_url", "QnaServlet");
	}

}
