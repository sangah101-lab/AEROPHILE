<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>ORDER MANAGEMENT | AEROPHILE</title>

    <script src="${pageContext.request.contextPath}/js/jquery-1.8.1.min.js"></script>

    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/index.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/support.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/popup.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/footer.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/order.css">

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
        orderAdmin.t_clickPage.value = num;
        orderAdmin.t_gubun.value = "orderList";
        orderAdmin.method = "post";
        orderAdmin.action = "${pageContext.request.contextPath}/AdminServlet";
        orderAdmin.submit();
    }
</script>

</head>

<body data-context-path="${pageContext.request.contextPath}">

    <%@ include file="/common/header.jsp" %>

    <%-- 상단 배너 --%>
    <section class="aero-banner order-banner">
        <video autoplay muted loop playsinline>
            <source src="${pageContext.request.contextPath}/videos/banner.mp4" type="video/mp4">
        </video>
    </section>

    <%-- 관리자 주문관리 --%>
    <main class="order-main admin-order-main">

        <div class="order-heading">
            <div>
                <h1>_ORDER MANAGEMENT</h1>
                <p>Manage customer orders and deliveries.</p>
            </div>

            <span class="order-count">TOTAL ${totalCount} ORDERS</span>
        </div>

<%-- 관리자 메뉴 --%>
<form name="adminMenu" method="post" action="${pageContext.request.contextPath}/AdminServlet">
    <input type="hidden" name="t_gubun">
</form>

<div class="order-navigation">
    <button type="button" class="order-nav-btn" onclick="goAdminMenu('list')">MEMBER MANAGEMENT</button>
    <button type="button" class="order-nav-btn active" onclick="goAdminMenu('orderList')">ORDER MANAGEMENT</button>
</div>

        <%-- 주문 통계 --%>
        <div class="delivery-summary admin-order-summary">

            <div class="delivery-summary-card">
                <span class="delivery-summary-label">TOTAL ORDERS</span>
                <strong>${allCount}</strong>
                <span class="delivery-summary-description">All customer orders.</span>
            </div>

            <div class="delivery-summary-card">
                <span class="delivery-summary-label">PREPARING</span>
                <strong>${preparingCount}</strong>
                <span class="delivery-summary-description">Waiting for shipment.</span>
            </div>

            <div class="delivery-summary-card">
                <span class="delivery-summary-label">SHIPPING</span>
                <strong>${shippingCount}</strong>
                <span class="delivery-summary-description">Currently in transit.</span>
            </div>

            <div class="delivery-summary-card">
                <span class="delivery-summary-label">DELIVERED</span>
                <strong>${deliveredCount}</strong>
                <span class="delivery-summary-description">Completed deliveries.</span>
            </div>

        </div>

        <%-- 주문관리 목록 --%>
        <section class="order-window">

            <div class="order-window-header">
                <span>◉ AERO.Admin — Order Management</span>

                <div class="order-window-buttons">
                    <span>─</span>
                    <span>□</span>
                    <span>×</span>
                </div>
            </div>

            <div class="order-window-body">

                <%-- 검색 및 배송상태 필터 --%>
                <form name="orderAdmin" class="notice-search admin-order-search" action="${pageContext.request.contextPath}/AdminServlet" method="post">

                    <input type="hidden" name="t_gubun" value="orderList">
                    <input type="hidden" name="t_clickPage" value="1">

                    <select name="t_select">
                        <option value="id" ${t_select eq 'id' ? 'selected' : ''}>MEMBER ID</option>
                        <option value="name" ${t_select eq 'name' ? 'selected' : ''}>RECIPIENT</option>
                        <option value="orderId" ${t_select eq 'orderId' ? 'selected' : ''}>ORDER NUMBER</option>
                    </select>

                    <input type="text" name="t_search" value="<c:out value='${t_search}'/>" placeholder="Search orders...">

                    <select name="t_status">
                        <option value="all" ${t_status eq 'all' ? 'selected' : ''}>ALL STATUS</option>
                        <option value="PREPARING" ${t_status eq 'PREPARING' ? 'selected' : ''}>PREPARING</option>
                        <option value="SHIPPING" ${t_status eq 'SHIPPING' ? 'selected' : ''}>SHIPPING</option>
                        <option value="DELIVERED" ${t_status eq 'DELIVERED' ? 'selected' : ''}>DELIVERED</option>
                    </select>

                    <button type="submit" class="support-write-btn">SEARCH</button>

                </form>

                <%-- 주문 목록 --%>
                <div class="admin-order-table-wrap">

                    <table class="admin-order-table">

                        <thead>
                            <tr>
                                <th>NO.</th>
                                <th>ORDER</th>
                                <th>MEMBER ID</th>
                                <th>DATE</th>
                                <th>TOTAL</th>
                                <th>STATUS</th>
                                <th>DETAIL</th>
                                <th>MANAGE</th>
                            </tr>
                        </thead>

                        <tbody>

                            <c:choose>

                                <c:when test="${not empty t_list}">

                                    <c:forEach items="${t_list}" var="dto" varStatus="status">

                                        <tr>

                                            <%-- 목록 번호 --%>
                                            <td>
                                                <fmt:formatNumber value="${startNo - status.index}" pattern="00"/>
                                            </td>

                                            <%-- 주문번호 --%>
                                            <td>
                                                #<fmt:formatNumber value="${dto.orderId}" pattern="00000"/>
                                            </td>

                                            <%-- 회원 ID --%>
                                            <td>
                                                <c:out value="${dto.memberId}"/>
                                            </td>

                                            <%-- 주문일자 --%>
                                            <td>
                                                <fmt:formatDate value="${dto.createdAt}" pattern="yyyy-MM-dd"/>
                                            </td>

                                            <%-- 총 주문금액 --%>
                                            <td class="admin-order-price">
                                                ¥ <fmt:formatNumber value="${dto.totalPrice}" pattern="#,##0"/>
                                            </td>

                                            <%-- 배송상태 --%>
                                            <td>

                                                <c:choose>

                                                    <c:when test="${dto.deliveryStatus eq 'PREPARING'}">
                                                        <span class="order-status preparing">PREPARING</span>
                                                    </c:when>

                                                    <c:when test="${dto.deliveryStatus eq 'SHIPPING'}">
                                                        <span class="order-status shipping">SHIPPING</span>
                                                    </c:when>

                                                    <c:when test="${dto.deliveryStatus eq 'DELIVERED'}">
                                                        <span class="order-status delivered">DELIVERED</span>
                                                    </c:when>

                                                </c:choose>

                                            </td>

                                            <%-- 상세보기 버튼 --%>
                                            <td>
                                                <button type="button" class="admin-order-detail-btn" data-order-id="${dto.orderId}">VIEW</button>
                                            </td>

                                            <%-- 배송상태 변경 --%>
                                            <td>

                                                <c:choose>

                                                    <%-- 배송준비중 --%>
                                                    <c:when test="${dto.deliveryStatus eq 'PREPARING'}">

                                                        <form class="admin-order-status-form" action="${pageContext.request.contextPath}/AdminServlet" method="post">

                                                            <input type="hidden" name="t_gubun" value="orderStatusUpdate">
                                                            <input type="hidden" name="t_orderId" value="${dto.orderId}">
                                                            <input type="hidden" name="t_deliveryStatus" value="SHIPPING">

                                                            <button type="submit" class="admin-order-manage-btn ship-btn">SHIP ORDER</button>

                                                        </form>

                                                    </c:when>

                                                    <%-- 배송중 --%>
                                                    <c:when test="${dto.deliveryStatus eq 'SHIPPING'}">

                                                        <form class="admin-order-status-form" action="${pageContext.request.contextPath}/AdminServlet" method="post">

                                                            <input type="hidden" name="t_gubun" value="orderStatusUpdate">
                                                            <input type="hidden" name="t_orderId" value="${dto.orderId}">
                                                            <input type="hidden" name="t_deliveryStatus" value="DELIVERED">

                                                            <button type="submit" class="admin-order-manage-btn complete-btn">COMPLETE</button>

                                                        </form>

                                                    </c:when>

                                                    <%-- 배송완료 --%>
                                                    <c:when test="${dto.deliveryStatus eq 'DELIVERED'}">

                                                        <button type="button" class="admin-order-manage-btn completed-btn" disabled>COMPLETED</button>

                                                    </c:when>

                                                </c:choose>

                                            </td>

                                        </tr>

                                    </c:forEach>

                                </c:when>

                                <c:otherwise>

                                    <tr>
                                        <td colspan="8" class="admin-order-empty">NO ORDERS FOUND.</td>
                                    </tr>

                                </c:otherwise>

                            </c:choose>

                        </tbody>

                    </table>

                </div>

                <%-- 페이징 --%>
                <c:if test="${not empty pageDisplay}">
                    <div class="paging">${pageDisplay}</div>
                </c:if>

            </div>

        </section>

    </main>

    <%@ include file="/common/footer.jsp" %>
    <%@ include file="/common/popup.jsp" %>

    <script src="${pageContext.request.contextPath}/js/popup.js"></script>
    <script src="${pageContext.request.contextPath}/js/product.js"></script>
    <script src="${pageContext.request.contextPath}/js/index.js"></script>
    <script src="${pageContext.request.contextPath}/js/order.js"></script>
<%-- 배송상태 변경 결과 --%>
<c:if test="${not empty orderMsg}">
    <input type="hidden" id="orderMsg" value="<c:out value='${orderMsg}'/>">
    <script>
        alert(document.getElementById("orderMsg").value);
    </script>
</c:if>
</body>
</html>