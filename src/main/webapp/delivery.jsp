<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>DELIVERY STATUS | AEROPHILE</title>

    <script src="${pageContext.request.contextPath}/js/jquery-1.8.1.min.js"></script>

    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/index.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/support.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/popup.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/footer.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/order.css">
</head>

<body data-context-path="${pageContext.request.contextPath}">

    <%@ include file="/common/header.jsp" %>

    <!-- 상단 배너 -->
    <section class="aero-banner order-banner">
        <video autoplay muted loop playsinline>
            <source src="${pageContext.request.contextPath}/videos/banner.mp4" type="video/mp4">
        </video>
    </section>

    <!-- 배송현황 -->
    <main class="order-main">

        <div class="order-heading">
            <div>
                <h1>_DELIVERY STATUS</h1>
                <p>The future is on its way to you.</p>
            </div>

            <span class="order-count">TOTAL ${totalCount} ORDERS</span>
        </div>

        <!-- 구매내역 / 배송현황 이동 -->
        <div class="order-navigation">
            <a class="order-nav-btn" href="${pageContext.request.contextPath}/OrderServlet?t_gubun=history">ORDER HISTORY</a>
            <a class="order-nav-btn active" href="${pageContext.request.contextPath}/OrderServlet?t_gubun=delivery">DELIVERY STATUS</a>
        </div>

        <!-- 배송상태별 통계 -->
        <div class="delivery-summary">

            <div class="delivery-summary-card">
                <span class="delivery-summary-label">PREPARING</span>
                <strong>${preparingCount}</strong>
                <span class="delivery-summary-description">Preparing your orders.</span>
            </div>

            <div class="delivery-summary-card">
                <span class="delivery-summary-label">SHIPPING</span>
                <strong>${shippingCount}</strong>
                <span class="delivery-summary-description">On the way to you.</span>
            </div>

            <div class="delivery-summary-card">
                <span class="delivery-summary-label">DELIVERED</span>
                <strong>${deliveredCount}</strong>
                <span class="delivery-summary-description">Successfully delivered.</span>
            </div>

        </div>

        <!-- 배송현황 목록 -->
        <section class="order-window">

            <div class="order-window-header">
                <span>◉ AERO.Delivery Status</span>

                <div class="order-window-buttons">
                    <span>─</span>
                    <span>□</span>
                    <span>×</span>
                </div>
            </div>

            <div class="order-window-body">

                <c:choose>

                    <c:when test="${not empty t_list}">

                        <div class="delivery-list">

                            <c:forEach items="${t_list}" var="dto">

                                <div class="delivery-card">

                                    <!-- 주문번호 및 주문일자 -->
                                    <div class="order-card-header">
                                        <h2>ORDER #<fmt:formatNumber value="${dto.orderId}" pattern="00000"/></h2>
                                        <span class="order-card-date"><fmt:formatDate value="${dto.createdAt}" pattern="yyyy-MM-dd"/></span>
                                    </div>

                                    <div class="order-card-body">

                                        <!-- 배송상태 -->
                                        <div class="delivery-current-status">

                                            <c:choose>

                                                <c:when test="${dto.deliveryStatus eq 'PREPARING'}">
                                                    <span class="order-status preparing">PREPARING</span>
                                                    <p>Your order is being prepared.</p>
                                                </c:when>

                                                <c:when test="${dto.deliveryStatus eq 'SHIPPING'}">
                                                    <span class="order-status shipping">SHIPPING</span>
                                                    <p>Your order is on its way.</p>
                                                </c:when>

                                                <c:when test="${dto.deliveryStatus eq 'DELIVERED'}">
                                                    <span class="order-status delivered">DELIVERED</span>
                                                    <p>Your order has been successfully delivered.</p>
                                                </c:when>

                                            </c:choose>

                                        </div>

                                        <!-- 배송 진행 단계 -->
                                        <div class="delivery-progress">

                                            <!-- 배송준비중 -->
                                            <div class="delivery-step ${dto.deliveryStatus eq 'PREPARING' ? 'current' : 'completed'}">
                                                <div class="delivery-step-circle">1</div>
                                                <span>PREPARING</span>
                                            </div>

                                            <!-- 연결선 -->
                                            <div class="delivery-line ${dto.deliveryStatus eq 'SHIPPING' or dto.deliveryStatus eq 'DELIVERED' ? 'completed' : ''}"></div>

                                            <!-- 배송중 -->
                                            <div class="delivery-step ${dto.deliveryStatus eq 'SHIPPING' ? 'current' : (dto.deliveryStatus eq 'DELIVERED' ? 'completed' : '')}">
                                                <div class="delivery-step-circle">2</div>
                                                <span>SHIPPING</span>
                                            </div>

                                            <!-- 연결선 -->
                                            <div class="delivery-line ${dto.deliveryStatus eq 'DELIVERED' ? 'completed' : ''}"></div>

                                            <!-- 배송완료 -->
                                            <div class="delivery-step ${dto.deliveryStatus eq 'DELIVERED' ? 'completed current' : ''}">
                                                <div class="delivery-step-circle">3</div>
                                                <span>DELIVERED</span>
                                            </div>

                                        </div>

                                        <div class="order-divider"></div>

                                        <!-- 수령인 -->
                                        <div class="order-card-row">
                                            <span>RECIPIENT</span>
                                            <strong><c:out value="${dto.recipientName}"/></strong>
                                        </div>

                                        <!-- 배송지 -->
                                        <div class="order-card-row delivery-address">
                                            <span>SHIPPING ADDRESS</span>
                                            <strong>
                                                <c:out value="${dto.address}"/>
                                                <c:out value="${dto.detailAddress}"/>
                                            </strong>
                                        </div>

                                        <!-- 마지막 업데이트 -->
                                        <div class="order-card-row">
                                            <span>LAST UPDATED</span>
                                            <strong><fmt:formatDate value="${dto.updatedAt}" pattern="yyyy-MM-dd"/></strong>
                                        </div>

                                        <!-- 총 주문금액 -->
                                        <div class="order-card-row">
                                            <span>TOTAL</span>
                                            <strong>¥ <fmt:formatNumber value="${dto.totalPrice}" pattern="#,##0"/></strong>
                                        </div>

                                        <!-- 주문 상세보기 -->
                                        <button type="button" class="order-detail-btn" data-order-id="${dto.orderId}">VIEW DETAILS</button>

                                    </div>

                                </div>

                            </c:forEach>

                        </div>

                    </c:when>

                    <c:otherwise>

                        <!-- 주문내역이 없는 경우 -->
                        <div class="order-empty">
                            <h2>NO DELIVERIES YET.</h2>
                            <p>Your future is waiting for you.</p>
                            <a class="order-submit-btn" href="${pageContext.request.contextPath}/ProductServlet">START SHOPPING</a>
                        </div>

                    </c:otherwise>

                </c:choose>

            </div>

        </section>

    </main>

    <%@ include file="/common/footer.jsp" %>
    <%@ include file="/common/popup.jsp" %>

    <script src="${pageContext.request.contextPath}/js/popup.js"></script>
    <script src="${pageContext.request.contextPath}/js/product.js"></script>
    <script src="${pageContext.request.contextPath}/js/index.js"></script>
    <script src="${pageContext.request.contextPath}/js/order.js"></script>

</body>
</html>