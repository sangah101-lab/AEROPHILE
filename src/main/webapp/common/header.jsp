<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<%-- =========================
     AEROPHILE HEADER
========================= --%>

<header class="header">

    <!-- LOGO -->
    <div class="logo">
        <a href="${pageContext.request.contextPath}/IndexServlet">

            <img src="${pageContext.request.contextPath}/images/logo.png"
                 alt="Logo"
                 class="logo-img">

            <img src="${pageContext.request.contextPath}/images/logotext.PNG"
                 alt="AEROPHILE"
                 class="logo-text">

        </a>
    </div>

    <!-- RIGHT MENU -->
    <div class="header-right">

        <!-- NAVIGATION -->
        <nav class="header-menu">

            <!-- PRODUCT -->
            <a href="${pageContext.request.contextPath}/ProductServlet">
                _product
            </a>

            <!-- SUPPORT DROPDOWN -->
            <div class="support-menu">

                <a href="${pageContext.request.contextPath}/NoticeServlet"
                   class="support-link">
                    _support
                </a>

                <div class="support-dropdown">

                    <a href="${pageContext.request.contextPath}/NoticeServlet">
                        NOTICE
                    </a>

                    <a href="${pageContext.request.contextPath}/QnaServlet">
                        Q&A
                    </a>

                    <a href="${pageContext.request.contextPath}/FaqServlet">
                        FAQ
                    </a>

                </div>
            </div>

        </nav>

        <!-- LOGIN USER -->
        <c:if test="${not empty sessionScope.sessionID}">

            <div class="header-user">

                <span class="header-user-id">
                    Welcome, <c:out value="${sessionScope.sessionID}"/>
                </span>

                <a href="${pageContext.request.contextPath}/Member?t_gubun=logout"
                   class="header-logout">
                    LOGOUT
                </a>

            </div>

        </c:if>

        <!-- HEADER ICONS -->
        <div class="header-icons">

<!-- MEMBER -->
<div class="member">
    <a href="#"
       id="openLogin"
       aria-label="Open member popup"
       class="header-tooltip">

        <c:choose>

            <%-- 비로그인 상태 --%>
            <c:when test="${empty sessionScope.sessionID}">

                <img src="${pageContext.request.contextPath}/images/unpluged.png"
                     alt="Guest">

                <span class="tooltip-text">LOG IN</span>

            </c:when>

            <%-- 로그인 상태 --%>
            <c:otherwise>

                <img src="${pageContext.request.contextPath}/images/member.png"
                     alt="Member">

                <span class="tooltip-text">MY ACCOUNT</span>

            </c:otherwise>

        </c:choose>

    </a>
</div>

		<!-- CART -->
<div class="cart">
    <a href="#"
       id="openCart"
       aria-label="Open cart popup"
       class="header-tooltip">

        <img src="${pageContext.request.contextPath}/images/cart.png"
             alt="Cart">

        <span class="tooltip-text">SHOPPING CART</span>

    </a>
</div>

</header>