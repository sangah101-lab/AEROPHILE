package command.qna;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExcute;
import dao.QnaDao;
import dto.QnaDto;

public class QnaAnswerSave implements CommonExcute {

	@Override
	public void execute(HttpServletRequest request) {
		QnaDao dao = QnaDao.getDao();
		
		//로그인정보가져오기
		HttpSession session = request.getSession();
		String sessionID = (String)session.getAttribute("sessionID");
		
		//관리자 권한 확인
		if(!"admin".equals(sessionID)) {
			request.setAttribute("t_msg", "ACCESS DENIED");
			request.setAttribute("t_url", "QnaServlet");
		
			return;
		}
		
		//질문번호 가져오기
		int qnaId = Integer.parseInt(request.getParameter("t_qnaId"));
		
		//답변내용가져오기
		String answer = request.getParameter("t_answer");
		
		// 빈 입력값 검사

        if (answer == null || answer.trim().isEmpty()) {

            request.setAttribute("t_msg", "PLEASE ENTER AN ANSWER.");

            request.setAttribute("t_url", "QnaServlet");

            return;

        }
        
        //DTO에 답변데이터 저장
        QnaDto dto = new QnaDto();
        dto.setQnaId(qnaId);
        dto.setQnaAnswer(answer);
        dto.setAnswerId(sessionID);
        
        //답변등록 및 수정
        int result = dao.qnaAnswerSave(dto);
        
        //결과
        String msg = result ==1? "ANSWER HAS BEEN SAVED.":"FAILED TO SAVE ANSWER.";

        request.setAttribute("t_msg", msg);
        request.setAttribute("t_url", "QnaServlet");
	}

}
