package command.admin;

import javax.servlet.http.HttpServletRequest;

import common.CommonExcute;
import dao.MemberDao;
import dto.MemberDto;

public class AdminMemberDetail implements CommonExcute {

	@Override
	public void execute(HttpServletRequest request) {
		MemberDao dao = MemberDao.getDao();
		String id = request.getParameter("t_memberId");
		MemberDto dto = dao.getMemberDetail(id);
		request.setAttribute("t_dto", dto);
	}

}
