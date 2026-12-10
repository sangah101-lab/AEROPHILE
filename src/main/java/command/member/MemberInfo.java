package command.member;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExcute;
import dao.MemberDao;
import dto.MemberDto;

public class MemberInfo implements CommonExcute {

    @Override
    public void execute(HttpServletRequest request) {

        HttpSession session = request.getSession(false);

        if(session == null || session.getAttribute("sessionID") == null) {
            request.setAttribute("memberInfoStatus", "LOGIN_REQUIRED");
            return;
        }

        String id = (String) session.getAttribute("sessionID");

        MemberDao dao = MemberDao.getDao();
        MemberDto dto = dao.memberInfo(id);

        request.setAttribute("memberInfo", dto);
    }
}