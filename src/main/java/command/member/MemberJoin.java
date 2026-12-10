package command.member;

import javax.servlet.http.HttpServletRequest;

import common.CommonExcute;
import dao.MemberDao;
import dto.MemberDto;

public class MemberJoin implements CommonExcute {

	@Override
	public void execute(HttpServletRequest request) {

        String id = request.getParameter("id");
        String password = request.getParameter("password");
        String name = request.getParameter("name");
        String email = request.getParameter("email");

        if(id == null || id.trim().isEmpty()
                || password == null || password.isEmpty()
                || name == null || name.trim().isEmpty()
                || email == null || email.trim().isEmpty()) {

            request.setAttribute("t_msg", "PLEASE FILL IN ALL FIELDS.");
            request.setAttribute("t_url", "IndexServlet");
            return;
        }

        MemberDto dto = new MemberDto();

        dto.setMemberId(id);
        dto.setMemberPassword(password);
        dto.setMemberName(name);
        dto.setMemberEmail(email);

        MemberDao dao = MemberDao.getDao();

        int result = dao.memberJoin(dto);

        String msg = result ==1? "WELCOME TO AEROPHILE.":"SIGN UP FAILED."; 

        request.setAttribute("t_msg", msg);
        request.setAttribute("t_url", "IndexServlet");
	}

}
