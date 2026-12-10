package command.notice;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExcute;
import dao.NoticeDao;
import dto.NoticeDto;

public class NoticeSave implements CommonExcute {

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

		//입력값 가져오기
		String title = request.getParameter("t_title");
		String content = request.getParameter("t_content");
		
		//입력값 확인
		if(title == null || title.trim().isEmpty()
				|| content == null || content.trim().isEmpty()) {
			
			request.setAttribute("t_msg", "PLEASE ENTER TITLE AND CONTENT.");
			request.setAttribute("t_url", "NoticeServlet");
			
			return;
		}
		
		//공지사항 번호 생성
		int noticeId = dao.getNoticeId();
		
		//Dto에 데이터 저장
		NoticeDto dto = new NoticeDto();
		
		dto.setNoticeId(noticeId);
		dto.setNoticeTitle(title);
		dto.setNoticeContent(content);
		dto.setMemberId(sessionID);
		
		//db등록
		int result = dao.noticeSave(dto);
		
		String msg = result ==1? "NOTICE HAS BEEN POSTED.":"FAILED TO POST NOTICE.";
		
		request.setAttribute("t_msg", msg);
		request.setAttribute("t_url", "NoticeServlet");
	}

}
