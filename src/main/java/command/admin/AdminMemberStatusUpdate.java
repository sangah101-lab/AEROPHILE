package command.admin;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExcute;
import dao.MemberDao;

public class AdminMemberStatusUpdate implements CommonExcute {

	@Override
	public void execute(HttpServletRequest request) {
		MemberDao dao = MemberDao.getDao();
		HttpSession session = request.getSession();
		String sessionID = (String)session.getAttribute("sessionID");
		
		String id = request.getParameter("t_memberId");
		String status = request.getParameter("t_memberStatus");
		
		String msg = "";
		String url = "AdminServlet";

		
		//관리자 권한 확인
		if(!"admin".equals(sessionID)) {
			msg = "ACCESS DENIED.";
			url = "IndexServlet";
		} else if ("admin".equals(id)) {
			msg = "THE ADMIN ACCOUNT CANNOT BE DISABLED.";
		} else if (!"Y".equals(status) && !"N".equals(status)) {
			msg = "INVALID MEMBER STATUS";
		} else if("D".equals(dao.getMemberStatus(id))){
			msg = "WITHDRAWN ACCOUNTS CANNOT BE REACTIVATED.";
		} else {
			int result = dao.memberStatusUpdate(id, status);
			
			if(result == 1) {
				if("Y".equals(status)) {
					msg = "THE MEMBER HAS BEEN ACTIVATED.";
				} else {
					msg = "THE MEMBER HAS BEEN DEACTIVATED.";
				}
			}else {
				msg = "FAILED TO UPDATE MEMBER STATUS.";
			}
		}
		request.setAttribute("t_msg", msg);
		request.setAttribute("t_url", url);
	}

}
