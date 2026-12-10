package command.member;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExcute;
import dao.MemberDao;
import dto.MemberDto;

public class MemberLogin implements CommonExcute {

	@Override
	public void execute(HttpServletRequest request) {
		String id = request.getParameter("id");
		String password = request.getParameter("password");
		
		MemberDao dao = MemberDao.getDao();
		MemberDto dto = dao.memberLogin(id, password);
		
		if(dto != null) {
			HttpSession session = request.getSession();
			
			session.setAttribute("sessionID", dto.getMemberId());
			session.setAttribute("sessionName", dto.getMemberName());
		
			request.setAttribute("t_msg", "WELCOME TO AEROPHILE.");
			request.setAttribute("t_url", "IndexServlet");
		}else {
			
			request.setAttribute("t_msg", "ACCOUNT NOT FOUND.");
			request.setAttribute("t_url", "IndexServlet");
		}
		
	}

}
