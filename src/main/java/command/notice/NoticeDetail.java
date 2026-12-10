package command.notice;

import javax.servlet.http.HttpServletRequest;

import common.CommonExcute;
import dao.NoticeDao;
import dto.NoticeDto;

public class NoticeDetail implements CommonExcute {

	@Override
	public void execute(HttpServletRequest request) {
		NoticeDao dao = NoticeDao.getDao();
		
		int noticeId = Integer.parseInt(request.getParameter("t_noticeId"));
		
		//조회수 증가
		dao.noticeHit(noticeId);
		
		//공지사항 상세 조회
		NoticeDto dto = dao.getNoticeDetail(noticeId);
		
		request.setAttribute("t_dto", dto);
	}

}
