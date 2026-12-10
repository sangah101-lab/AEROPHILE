package command.member;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.MemberDao;

@WebServlet("/MemberCheckId")
public class MemberCheckId extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public MemberCheckId() {
        super();
    }

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain; charset=utf-8");

        PrintWriter out = response.getWriter();

        String id = request.getParameter("t_id");

        if(id == null || id.trim().equals("")) {
            out.print("INPUT REQUIRED");
            return;
        }

        MemberDao dao = MemberDao.getDao();

        int count = dao.memberCheckId(id);

        if(count == 0) {
            out.print("AVAILABLE");
        } else if(count == 1) {
            out.print("UNAVAILABLE");
        } else {
            out.print("ERROR");
        }
    }

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}