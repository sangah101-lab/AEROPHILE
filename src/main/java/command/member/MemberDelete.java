package command.member;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExcute;
import dao.MemberDao;

public class MemberDelete implements CommonExcute {

    @Override
    public void execute(HttpServletRequest request) {

        MemberDao dao = MemberDao.getDao();

        HttpSession session = request.getSession();

        String id = (String) session.getAttribute("sessionID");
        String password = request.getParameter("t_password");

        String msg = "";
        String url = "IndexServlet";

        // 로그인 및 관리자 확인
        if(id == null || id.equals("admin")) {

            msg = "ACCESS DENIED.";

        } else if(password == null || password.trim().isEmpty()) {

            msg = "PLEASE ENTER YOUR PASSWORD.";

        } else {

            int result = dao.memberDelete(id, password);

            if(result == 1) {

                msg = "YOUR ACCOUNT HAS BEEN DELETED.";

                // 세션 종료
                session.invalidate();

            } else if(result == -1){
            	//진행 중인 주문이 있는 경우
            	msg = "YOU HAVE ORDERS IN PROGRESS! PLEASE WAIT UNTIL ALL DELIVERIES ARE COMPLETED.";
            	request.setAttribute("withdrawalWarning", true);
            }else {

                msg = "FAILED TO DELETE ACCOUNT. PLEASE CHECK YOUR PASSWORD.";

            }
        }

        request.setAttribute("t_msg", msg);
        request.setAttribute("t_url", url);
    }
}