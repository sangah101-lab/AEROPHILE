package controller;

import java.io.IOException;
import javax.servlet.http.HttpSession;
import dao.MemberDao;
import dto.MemberDto;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import command.member.MemberLogin;
import command.member.MemberJoin;
import command.member.MemberCheckId;
import command.member.MemberDelete;
import command.member.MemberFindPassword;
import command.member.MemberInfo;
import command.member.MemberLogout;
import command.member.MemberUpdate;
import common.CommonExcute;

@WebServlet("/Member")
public class MemberServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public MemberServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("utf-8");

        String gubun = request.getParameter("t_gubun");

        if(gubun == null || gubun.equals("")) {
            gubun = "login";
        }
        String viewPage = "";

        // 로그인
        if(gubun.equals("memberLogin")) {

            CommonExcute mem = new MemberLogin();
            mem.execute(request);

            viewPage = "common_alert.jsp";

        // 회원가입
        } else if(gubun.equals("memberJoin")) {

            CommonExcute mem = new MemberJoin();
            mem.execute(request);

            viewPage = "common_alert.jsp";

        // 비밀번호 찾기
        } else if(gubun.equals("findPassword")) {

            CommonExcute mem = new MemberFindPassword();
            mem.execute(request);

            viewPage = "common_alert.jsp";

        // 로그아웃
        } else if(gubun.equals("logout")) {

            CommonExcute mem = new MemberLogout();
            mem.execute(request);

            viewPage = "common_alert.jsp";

        // 회원정보 조회
        } else if(gubun.equals("memberInfo")){
        	CommonExcute mem = new MemberInfo();
        	mem.execute(request);
        	
        	viewPage = "member_info_json.jsp";
        
        // 회원정보 수정
        } else if(gubun.equals("memberUpdate")){
        	CommonExcute mem = new MemberUpdate();
        	mem.execute(request);
        	
        	viewPage = "common_alert.jsp";
        } else if(gubun.equals("logout")){
        	CommonExcute mem = new MemberLogout();
        	mem.execute(request);
        	viewPage = "common_alert.jsp";
        } else if(gubun.equals("memberDelete")) {
        	if(!"POST".equalsIgnoreCase(request.getMethod())) {
        		response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
        		return;
        	}
        	
        	CommonExcute member = new MemberDelete();
        	member.execute(request);
        	
        	RequestDispatcher rd = request.getRequestDispatcher("common_alert.jsp");
        	
        	rd.forward(request, response);
        	return;
        	
        } else {

            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        RequestDispatcher rd =
                request.getRequestDispatcher(viewPage);

        rd.forward(request, response);
    }

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);
    }
    private String jsonEscape(String value) {
        if(value == null) return "";

        return value.replace("\\", "\\\\")
                    .replace("\"", "\\\"")
                    .replace("\n", "\\n")
                    .replace("\r", "\\r")
                    .replace("\t", "\\t");
    }
}