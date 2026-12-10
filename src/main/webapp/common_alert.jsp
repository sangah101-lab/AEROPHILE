<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>AEROPHILE</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/popup.css">

<script>
    function goNext() {
        work.method = "post";
        work.action = work.t_url.value;
        work.submit();
    }
</script>
</head>
<body>

<form name="work">
    <input type="hidden" name="t_gubun" value="<c:out value='${t_gubun}'/>">
    <input type="hidden" name="t_no" value="<c:out value='${t_no}'/>">
    <input type="hidden" name="t_url" value="<c:out value='${t_url}'/>">
</form>

<c:choose>
    <%-- 진행 중인 주문으로 탈퇴가 불가능한 경우 --%>
    <c:when test="${withdrawalWarning eq true}">
        <div class="login-overlay active" style="display: flex;">
            <div class="login-window alert-window">
                <div class="login-window-header">
                    <span class="login-window-title">AERO.System</span>
                    <div class="login-window-controls">
                        <span>─</span>
                        <span>□</span>
                        <button type="button" class="login-close" onclick="goNext()">×</button>
                    </div>
                </div>
                <div class="alert-message">
                    <p><c:out value="${t_msg}"/></p>
                </div>
                <div class="alert-actions">
                    <button type="button" class="login-submit" onclick="goNext()">OK</button>
                </div>
            </div>
        </div>
    </c:when>

    <%-- 나머지는 기존 알림창 사용 --%>
    <c:otherwise>
        <input type="hidden" id="alertMsg" value="<c:out value='${t_msg}'/>">
        <script>
            alert(document.getElementById("alertMsg").value);
            goNext();
        </script>
    </c:otherwise>
</c:choose>

</body>
</html>