<%@ page contentType="application/json; charset=UTF-8" %>
<%@ page import="dto.MemberDto" %>

<%!
    private String jsonEscape(String value) {
        if(value == null) return "";

        return value.replace("\\", "\\\\")
                    .replace("\"", "\\\"")
                    .replace("\n", "\\n")
                    .replace("\r", "\\r")
                    .replace("\t", "\\t");
    }
%>

<%
    MemberDto dto = (MemberDto) request.getAttribute("memberInfo");

    if(dto == null) {
        response.setStatus(401);
        out.print("{\"error\":\"MEMBER INFO NOT AVAILABLE\"}");
    } else {
        out.print("{"
                + "\"id\":\"" + jsonEscape(dto.getMemberId()) + "\","
                + "\"name\":\"" + jsonEscape(dto.getMemberName()) + "\","
                + "\"email\":\"" + jsonEscape(dto.getMemberEmail()) + "\""
                + "}");
    }
%>