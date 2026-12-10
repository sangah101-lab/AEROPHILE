<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<c:if test="${sessionScope.sessionID ne 'admin'}">
    <c:redirect url="/IndexServlet"/>
</c:if>

<c:choose>
    <c:when test="${not empty t_dto}">
        <div class="admin-detail-heading">
            <h2>MEMBER INFORMATION</h2>
            <span>◉ AEROPHILE USER DATABASE</span>
        </div>

        <div class="support-divider"></div>

        <div class="admin-detail-info">

            <div class="admin-detail-row">
                <span>MEMBER ID</span>
                <strong><c:out value="${t_dto.memberId}"/></strong>
            </div>

            <div class="admin-detail-row">
                <span>NAME</span>
                <strong><c:out value="${t_dto.memberName}"/></strong>
            </div>

            <div class="admin-detail-row">
                <span>EMAIL</span>
                <strong><c:out value="${t_dto.memberEmail}"/></strong>
            </div>

            <div class="admin-detail-row">
                <span>JOINED DATE</span>
                <strong><fmt:formatDate value="${t_dto.createdAt}" pattern="yyyy-MM-dd"/></strong>
            </div>

            <div class="admin-detail-row">
                <span>LAST UPDATED</span>
                <strong><fmt:formatDate value="${t_dto.updatedAt}" pattern="yyyy-MM-dd"/></strong>
            </div>

            <div class="admin-detail-row">
                <span>ACCOUNT TYPE</span>
                <strong>
                    <c:choose>
                        <c:when test="${t_dto.memberId eq 'admin'}">
                            ADMINISTRATOR
                        </c:when>
                        <c:otherwise>
                            MEMBER
                        </c:otherwise>
                    </c:choose>
                </strong>
            </div>

            <div class="admin-detail-row">
                <span>ACCOUNT STATUS</span>
                <c:choose>
                    <c:when test="${t_dto.memberStatus eq 'Y'}">
                        <strong class="status-active">ACTIVE</strong>
                    </c:when>
                    <c:when test="${t_dto.memberStatus eq 'N'}">
                        <strong class="status-inactive">INACTIVE</strong>
                    </c:when>
                    <c:when test="${t_dto.memberStatus eq 'D'}">
                        <strong class="status-withdrawn">WITHDRAWN</strong>
                    </c:when>
                    <c:otherwise>
                        <strong>UNKNOWN</strong>
                    </c:otherwise>
                </c:choose>
            </div>

            <%-- 탈퇴 회원의 탈퇴일 표시 --%>
            <c:if test="${t_dto.memberStatus eq 'D'}">
                <div class="admin-detail-row">
                    <span>WITHDRAWN DATE</span>
                    <strong class="withdrawn-date">
                        <fmt:formatDate value="${t_dto.withdrawnAt}" pattern="yyyy-MM-dd"/>
                    </strong>
                </div>
            </c:if>

        </div>

        <div class="support-divider"></div>

        <div class="admin-detail-actions">
            <button type="button" class="support-write-btn" id="adminDetailOk">OK</button>
        </div>

    </c:when>

    <c:otherwise>
        <div class="notice-empty">
            MEMBER INFORMATION NOT FOUND.
        </div>
    </c:otherwise>
</c:choose>