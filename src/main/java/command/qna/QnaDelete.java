package command.qna;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExcute;
import dao.QnaDao;

public class QnaDelete implements CommonExcute {

    @Override
    public void execute(HttpServletRequest request) {

        QnaDao dao = QnaDao.getDao();


        // 로그인 정보 가져오기

        HttpSession session = request.getSession();

        String sessionID = (String) session.getAttribute("sessionID");


        // 로그인 여부 확인

        if (sessionID == null || sessionID.isEmpty()) {

            request.setAttribute("t_msg", "PLEASE LOG IN FIRST.");

            request.setAttribute("t_url", "QnaServlet");

            return;

        }


        // 삭제할 질문 번호 가져오기

        int qnaId = Integer.parseInt(
            request.getParameter("t_qnaId")
        );


        // 질문 삭제

        int result = dao.qnaDelete(qnaId, sessionID);


        // 삭제 결과

        String msg = result==1? "QUESTION HAS BEEN DELETED.":"FAILED TO DELETE QUESTION.";


        request.setAttribute("t_msg", msg);
        request.setAttribute("t_url", "QnaServlet");

    }

}