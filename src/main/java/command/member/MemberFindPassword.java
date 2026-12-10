package command.member;

import java.security.SecureRandom;

import javax.servlet.http.HttpServletRequest;

import common.CommonExcute;
import dao.MemberDao;
import mail.SendMail;

public class MemberFindPassword implements CommonExcute {

    @Override
    public void execute(HttpServletRequest request) {

        String id = request.getParameter("id");
        String email = request.getParameter("email");

        String msg = "IF THE ACCOUNT EXISTS, PLEASE CHECK YOUR EMAIL.";

        if(id != null && !id.trim().isEmpty()
                && email != null && !email.trim().isEmpty()) {

            MemberDao dao = MemberDao.getDao();

            int count = dao.memberFindPassword(id, email);

            if(count == 1) {

                // 임시 비밀번호 생성
                String chars = "ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnopqrstuvwxyz23456789";
                SecureRandom random = new SecureRandom();
                String tempPassword = "";

                for(int i = 0; i < 12; i++) {
                    tempPassword += chars.charAt(random.nextInt(chars.length()));
                }

                // Gmail 발신 계정
                String fromUserEmail = System.getenv("AEROPHILE_MAIL_USER");
                String fromUserPassword = System.getenv("AEROPHILE_MAIL_PASSWORD");

                if(fromUserEmail != null && fromUserPassword != null) {

                    SendMail sm = new SendMail(fromUserEmail, fromUserPassword);

                    String mailTitle = "AEROPHILE - Temporary Password";
                    String mailContent =
                            "WELCOME TO AEROPHILE!\n\n"
                            + "Your temporary password is: " + tempPassword
                            + "\n\nPlease change your password after logging in.";

                    boolean tf = sm.sendPassword(email, mailTitle, mailContent);

                    if(tf) {
                        int result = dao.memberResetPassword(id, email, tempPassword);

                        if(result != 1) {
                            System.out.println("memberResetPassword ERROR");
                        }
                    }
                } else {
                    System.out.println("GMAIL SETTINGS NOT FOUND");
                }
            }
        }

        request.setAttribute("t_msg", msg);
        request.setAttribute("t_url", "IndexServlet");
    }
}