package command.member;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExcute;
import dao.MemberDao;

public class MemberUpdate implements CommonExcute {

    @Override
    public void execute(HttpServletRequest request) {

        HttpSession session = request.getSession(false);

        // 로그인 확인
        if(session == null || session.getAttribute("sessionID") == null) {

            request.setAttribute("t_msg", "PLEASE LOGIN FIRST.");
            request.setAttribute("t_url", "IndexServlet");

            return;
        }

        String id = (String) session.getAttribute("sessionID");

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String currentPassword = request.getParameter("currentPassword");
        String newPassword = request.getParameter("newPassword");

        // 입력값 확인
        if(name == null || name.trim().isEmpty()
                || email == null || email.trim().isEmpty()
                || currentPassword == null || currentPassword.isEmpty()) {

            request.setAttribute("t_msg", "PLEASE CHECK YOUR INFORMATION.");
            request.setAttribute("t_url", "IndexServlet");

            return;
        }

        name = name.trim();
        email = email.trim();

        // 새 비밀번호를 입력하지 않은 경우
        if(newPassword != null && newPassword.isEmpty()) {
            newPassword = null;
        }

        MemberDao dao = MemberDao.getDao();

        int result = dao.memberUpdate(
                id, currentPassword, name, email, newPassword);

        String msg = "";

        // 회원정보 수정 성공
        if(result == 1) {

            // 비밀번호를 변경한 경우
            if(newPassword != null
                    && !newPassword.equals(currentPassword)) {

                // 세션 삭제 및 자동 로그아웃
                session.invalidate();

                msg = "PASSWORD CHANGED. PLEASE LOGIN AGAIN.";

            } else {

                // 이름 또는 이메일만 변경한 경우
                session.setAttribute("sessionName", name);

                msg = "YOUR INFORMATION HAS BEEN UPDATED.";
            }

        } else {

            // 회원정보 수정 실패
            msg = "INCORRECT PASSWORD OR UPDATE FAILED.";
        }

        request.setAttribute("t_msg", msg);
        request.setAttribute("t_url", "IndexServlet");
    }
}