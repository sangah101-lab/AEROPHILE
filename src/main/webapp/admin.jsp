<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<c:if test="${sessionScope.sessionID ne 'admin'}">
    <c:redirect url="/IndexServlet"/>
</c:if>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>ADMIN | AEROPHILE</title>

<link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/index.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/support.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/popup.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/footer.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/order.css">
<script src="${pageContext.request.contextPath}/js/jquery-1.8.1.min.js"></script>

<script>
    // 관리자 메뉴 이동
    function goAdminMenu(gubun) {
        adminMenu.t_gubun.value = gubun;
        adminMenu.method = "post";
        adminMenu.action = "${pageContext.request.contextPath}/AdminServlet";
        adminMenu.submit();
    }

    // 페이지 이동
    function goPageNumber(num) {
        adminSearch.t_clickPage.value = num;
        adminSearch.t_gubun.value = "list";
        adminSearch.method = "post";
        adminSearch.action = "${pageContext.request.contextPath}/AdminServlet";
        adminSearch.submit();
    }
</script>
</head>

<body data-context-path="${pageContext.request.contextPath}">

<%@ include file="/common/header.jsp" %>

<section class="aero-banner admin-banner">
    <video autoplay muted loop playsinline>
        <source src="${pageContext.request.contextPath}/videos/banner.mp4" type="video/mp4">
    </video>
</section>

<main class="support-main admin-main">

    <!-- 관리자 페이지 제목 -->
    <div class="support-heading">
        <div>
            <h1>_ADMIN</h1>
            <p>AEROPHILE Member Management System.</p>
        </div>
        <span class="support-count">ADMINISTRATOR ACCESS</span>
    </div>

    <!-- 관리자 메뉴 -->
    <form name="adminMenu" method="post" action="${pageContext.request.contextPath}/AdminServlet">
        <input type="hidden" name="t_gubun">
    </form>

    <div class="order-navigation">
        <button type="button" class="order-nav-btn active" onclick="goAdminMenu('list')">MEMBER MANAGEMENT</button>
        <button type="button" class="order-nav-btn" onclick="goAdminMenu('orderList')">ORDER MANAGEMENT</button>
    </div>

    <!-- 회원 수 통계 -->
    <section class="admin-summary">

        <div class="admin-summary-card">
            <span>TOTAL MEMBERS</span>
            <strong>${allCount}</strong>
        </div>

        <div class="admin-summary-card">
            <span>ACTIVE MEMBERS</span>
            <strong>${activeCount}</strong>
        </div>

        <div class="admin-summary-card">
            <span>INACTIVE MEMBERS</span>
            <strong>${inactiveCount}</strong>
        </div>

        <div class="admin-summary-card">
            <span>WITHDRAWN MEMBERS</span>
            <strong>${withdrawnCount}</strong>
        </div>

    </section>

    <!-- 회원 관리 창 -->
    <section class="support-window">

        <div class="support-window-header">
            <span>◉ AERO.Admin — Member Management</span>
            <div class="support-window-buttons">
                <span>─</span>
                <span>□</span>
                <span>×</span>
            </div>
        </div>

        <div class="support-window-body">

            <!-- 회원 검색 -->
            <form name="adminSearch" class="notice-search admin-search" method="post" action="${pageContext.request.contextPath}/AdminServlet">

                <input type="hidden" name="t_gubun" value="list">
                <input type="hidden" name="t_clickPage" value="1">

                <!-- 검색 조건 -->
                <select name="t_select">
                    <option value="id" ${t_select eq 'id' ? 'selected' : ''}>ID</option>
                    <option value="name" ${t_select eq 'name' ? 'selected' : ''}>NAME</option>
                    <option value="email" ${t_select eq 'email' ? 'selected' : ''}>EMAIL</option>
                </select>

                <!-- 회원 상태 필터 -->
                <select name="t_status">
                    <option value="all" ${t_status eq 'all' ? 'selected' : ''}>ALL</option>
                    <option value="Y" ${t_status eq 'Y' ? 'selected' : ''}>ACTIVE</option>
                    <option value="N" ${t_status eq 'N' ? 'selected' : ''}>INACTIVE</option>
                    <option value="D" ${t_status eq 'D' ? 'selected' : ''}>WITHDRAWN</option>
                </select>

                <!-- 검색어 -->
                <input type="text" name="t_search" value="<c:out value='${t_search}'/>" placeholder="Search members...">
                <button type="submit" class="support-write-btn">SEARCH</button>

            </form>

            <!-- 검색 결과 회원 수 -->
            <div class="admin-result-count">
                TOTAL ${totalCount} MEMBERS FOUND
            </div>

            <!-- 회원 목록 제목 -->
            <div class="admin-list-header">
                <span>NO.</span>
                <span>ID</span>
                <span>NAME</span>
                <span>JOINED</span>
                <span>STATUS</span>
                <span>DETAIL</span>
                <span>MANAGE</span>
            </div>

            <!-- 회원 목록 -->
            <c:forEach items="${t_list}" var="dto" varStatus="status">

                <div class="admin-member-row">

                    <!-- 번호 -->
                    <span class="admin-member-number">
                        <fmt:formatNumber value="${startNo - status.index}" pattern="00"/>
                    </span>

                    <!-- 아이디 -->
                    <span class="admin-member-id">
                        <c:out value="${dto.memberId}"/>
                    </span>

                    <!-- 이름 -->
                    <span class="admin-member-name">
                        <c:out value="${dto.memberName}"/>
                    </span>

                    <!-- 가입일 -->
                    <span class="admin-member-date">
                        <fmt:formatDate value="${dto.createdAt}" pattern="yyyy-MM-dd"/>
                    </span>

                    <!-- 회원 상태 -->
                    <span class="admin-member-status">

                        <c:choose>

                            <c:when test="${dto.memberId eq 'admin'}">
                                <span class="status-admin">ADMIN</span>
                            </c:when>

                            <c:when test="${dto.memberStatus eq 'Y'}">
                                <span class="status-active">ACTIVE</span>
                            </c:when>

                            <c:when test="${dto.memberStatus eq 'N'}">
                                <span class="status-inactive">INACTIVE</span>
                            </c:when>

                            <c:when test="${dto.memberStatus eq 'D'}">
                                <span class="status-withdrawn">WITHDRAWN</span>
                            </c:when>

                            <c:otherwise>
                                <span class="status-inactive">UNKNOWN</span>
                            </c:otherwise>

                        </c:choose>

                    </span>

                    <!-- 회원 상세조회 버튼 -->
                    <button type="button" class="admin-view-btn" data-member-id="<c:out value='${dto.memberId}'/>">VIEW</button>

                    <!-- 회원 상태 변경 -->
                    <div class="admin-member-manage">

                        <c:choose>

                            <c:when test="${dto.memberId eq 'admin'}">
                                <span class="admin-protected">PROTECTED</span>
                            </c:when>

                            <c:when test="${dto.memberStatus eq 'D'}">
                                <span class="admin-withdrawn">—</span>
                            </c:when>

                            <c:when test="${dto.memberStatus eq 'Y' or dto.memberStatus eq 'N'}">

                                <form method="post" class="admin-status-form" action="${pageContext.request.contextPath}/AdminServlet">

                                    <input type="hidden" name="t_gubun" value="memberStatusUpdate">
                                    <input type="hidden" name="t_memberId" value="<c:out value='${dto.memberId}'/>">

                                    <c:choose>

                                        <c:when test="${dto.memberStatus eq 'Y'}">
                                            <input type="hidden" name="t_memberStatus" value="N">
                                            <button type="submit" class="admin-disable-btn">DISABLE</button>
                                        </c:when>

                                        <c:otherwise>
                                            <input type="hidden" name="t_memberStatus" value="Y">
                                            <button type="submit" class="admin-enable-btn">ENABLE</button>
                                        </c:otherwise>

                                    </c:choose>

                                </form>

                            </c:when>

                            <c:otherwise>
                                <span class="admin-protected">—</span>
                            </c:otherwise>

                        </c:choose>

                    </div>

                </div>

            </c:forEach>

            <!-- 검색 결과가 없는 경우 -->
            <c:if test="${empty t_list}">
                <div class="notice-empty">
                    NO MEMBERS FOUND.
                </div>
            </c:if>

            <!-- 페이징 -->
            <div class="paging">
                ${pageDisplay}
            </div>

        </div>

    </section>

</main>

<!-- 회원 상세정보 팝업 -->
<div class="login-overlay" id="adminDetailOverlay">

    <div class="login-window notice-window">

        <div class="login-window-header">

            <span class="login-window-title">
                AERO.Admin — Member Information
            </span>

            <div class="login-window-controls">
                <span>─</span>
                <span>□</span>
                <button type="button" class="login-close" id="closeAdminDetail">×</button>
            </div>

        </div>

        <div class="login-content">
            <div class="login-form-panel" id="adminDetailBody"></div>
        </div>

    </div>

</div>

<%@ include file="/common/footer.jsp" %>
<%@ include file="/common/popup.jsp" %>

<script src="${pageContext.request.contextPath}/js/popup.js"></script>
<script src="${pageContext.request.contextPath}/js/product.js"></script>
<script src="${pageContext.request.contextPath}/js/index.js"></script>
<script src="${pageContext.request.contextPath}/js/admin.js"></script>

</body>
</html>