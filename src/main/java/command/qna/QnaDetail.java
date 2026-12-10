package command.qna;

import javax.servlet.http.HttpServletRequest;

import common.CommonExcute;
import dao.QnaDao;
import dto.QnaDto;

public class QnaDetail implements CommonExcute {

	@Override
	public void execute(HttpServletRequest request) {
		QnaDao dao = QnaDao.getDao();
		
		//질문번호 가져오기
		int qnaId = Integer.parseInt(request.getParameter("t_qnaId"));
		
		//조회수 증가
		dao.qnaHit(qnaId);
		
		//질문 상세정보 가져오기
		QnaDto dto = dao.getQnaDetail(qnaId);
		
		//JSP로 데이터 전달
		request.setAttribute("t_dto", dto);

	}

}
