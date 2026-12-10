package command.member;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExcute;

public class MemberLogout implements CommonExcute {

	@Override
	public void execute(HttpServletRequest request) {
		HttpSession session = request.getSession();
		
		if(session != null) {
			session.invalidate();
		}
		
		request.setAttribute("t_msg", "YOU HAVE BEEN LOGGED OUT");
		request.setAttribute("t_url", "IndexServlet");		
	}

}
