package command.faq;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExcute;
import dao.FaqDao;
import dto.FaqDto;

public class FaqSave implements CommonExcute {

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

		//입력값 받기
		String question = request.getParameter("t_question");
		String answer = request.getParameter("t_answer");
		
		//빈 입력값 확인
		if(question == null || question.trim().isEmpty() || answer == null || answer.trim().isEmpty()) {
			
			request.setAttribute("t_msg", "PLEASE ENTER QUESTION AND ANSWER.");
			request.setAttribute("t_url", "FaqServlet");

            return;
		}
		FaqDao dao = FaqDao.getDao();

        // DTO에 데이터 저장
        FaqDto dto = new FaqDto();

        dto.setFaqId(dao.getFaqId());
        dto.setFaqQuestion(question);
        dto.setFaqAnswer(answer);
        dto.setMemberId(sessionID);


        // DB 등록
        int result = dao.faqSave(dto);


        // 등록 결과
        String msg = result ==1? "FAQ HAS BEEN POSTED.":"FAILED TO POST FAQ.";

        request.setAttribute("t_msg", msg);
        request.setAttribute("t_url", "FaqServlet");
	}

}
