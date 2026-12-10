package command.faq;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExcute;
import dao.FaqDao;
import dto.FaqDto;

public class FaqUpdate implements CommonExcute {

	@Override
	public void execute(HttpServletRequest request) {
		HttpSession session = request.getSession();
		
		String sessionID = (String)session.getAttribute("sessionID");
		
		//관리자 권환 확인
		if(!"admin".equals(sessionID)) {
			request.setAttribute("t_msg", "ACCESS DENIED");
			request.setAttribute("t_url", "FaqSerlvet");
			
			return;
		}
		
		//입력값 받기
		int faqId = Integer.parseInt(request.getParameter("t_faqId"));
		
		String question = request.getParameter("t_question");
		String answer = request.getParameter("t_answer");
		
		//빈 입력값 확인
		if(question == null || question.trim().isEmpty() || answer == null || answer.trim().isEmpty()) {
			
			request.setAttribute("t_msg", "PLAESE ENTER QUESTION AND ANSWER");
			
			request.setAttribute("t_url", "FaqServlet");
			
			return;
		}
		
		FaqDao dao = FaqDao.getDao();
		
		//DTO에 수정할 데이터 저장
		FaqDto dto = new FaqDto();
		
		dto.setFaqId(faqId);
		dto.setFaqQuestion(question);
		dto.setFaqAnswer(answer);
		
		//DB수정
		int result = dao.faqUpdate(dto);
		
		//수정 결과
		String msg = result ==1? "FAQ HAS BEEN UPDATED.":"FAILED TO UPDATE FAQ.";
		
		request.setAttribute("t_msg", msg);
		request.setAttribute("t_url", "FaqServlet");
		
	}

}
