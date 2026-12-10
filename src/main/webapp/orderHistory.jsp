<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>ORDER HISTORY | AEROPHILE</title>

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

    <!-- 구매내역 -->
    <main class="order-main">

        <div class="order-heading">
            <div>
                <h1>_ORDER HISTORY</h1>
                <p>Your memories with AEROPHILE.</p>
            </div>

            <span class="order-count">TOTAL ${totalCount} ORDERS</span>
        </div>

        <!-- 구매내역 / 배송현황 이동 -->
        <div class="order-navigation">
            <a class="order-nav-btn active" href="${pageContext.request.contextPath}/OrderServlet?t_gubun=history">ORDER HISTORY</a>
            <a class="order-nav-btn" href="${pageContext.request.contextPath}/OrderServlet?t_gubun=delivery">DELIVERY STATUS</a>
        </div>

        <section class="order-window">

            <div class="order-window-header">
                <span>◉ AERO.Order History</span>

                <div class="order-window-buttons">
                    <span>─</span>
                    <span>□</span>
                    <span>×</span>
                </div>
            </div>

            <div class="order-window-body">

                <c:choose>

                    <c:when test="${not empty t_list}">

                        <!-- 주문 목록 -->
                        <div class="order-history-list">

                            <c:forEach items="${t_list}" var="dto">

                                <div class="order-history-card">

                                    <!-- 주문번호 및 주문일자 -->
                                    <div class="order-card-header">

                                        <h2>
                                            ORDER #<fmt:formatNumber value="${dto.orderId}" pattern="00000"/>
                                        </h2>

                                        <span class="order-card-date">
                                            <fmt:formatDate value="${dto.createdAt}" pattern="yyyy-MM-dd"/>
                                        </span>

                                    </div>

                                    <div class="order-card-body">

                                        <!-- 결제수단 -->
                                        <div class="order-card-row">
                                            <span>PAYMENT METHOD</span>

                                            <strong>
                                                <c:choose>
                                                    <c:when test="${dto.paymentMethod eq 'CARD'}">CREDIT CARD</c:when>
                                                    <c:when test="${dto.paymentMethod eq 'BANK'}">BANK TRANSFER</c:when>
                                                    <c:when test="${dto.paymentMethod eq 'CONVENIENCE'}">CONVENIENCE STORE</c:when>
                                                    <c:otherwise>UNKNOWN</c:otherwise>
                                                </c:choose>
                                            </strong>
                                        </div>

                                        <!-- 배송상태 -->
                                        <div class="order-card-row">
                                            <span>DELIVERY STATUS</span>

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
                                        </div>

                                        <div class="order-divider"></div>

                                        <!-- 총 주문금액 -->
                                        <div class="order-card-total">
                                            <span>TOTAL</span>

                                            <strong>¥ <fmt:formatNumber value="${dto.totalPrice}" pattern="#,##0"/></strong>
                                        </div>

                                        <!-- 상세보기 -->
                                        <button type="button" class="order-detail-btn" data-order-id="${dto.orderId}">VIEW DETAILS</button>

                                    </div>

                                </div>

                            </c:forEach>

                        </div>

                    </c:when>

                    <c:otherwise>

                        <!-- 구매내역이 없는 경우 -->
                        <div class="order-empty">
                            <h2>NO ORDERS YET.</h2>
                            <p>Your future is waiting for you.</p>

                            <a class="order-submit-btn" href="${pageContext.request.contextPath}/ProductServlet">START SHOPPING</a>
                        </div>

                    </c:otherwise>

                </c:choose>

            </div>

        </section>

    </main>


    <!-- 주문 완료 팝업 -->
    <c:if test="${orderSuccess eq true}">

        <div class="login-overlay active" id="orderCompleteOverlay">

            <div class="login-window order-complete-window">

                <div class="login-window-header">

                    <span class="login-window-title">◉ AERO.Order Complete</span>

                    <div class="login-window-controls">
                        <span>─</span>
                        <span>□</span>
                        <button type="button" class="login-close" id="closeOrderComplete">×</button>
                    </div>

                </div>

                <div class="login-content">

                    <div class="login-form-panel order-complete-content">

                        <div class="order-complete-icon">✓</div>

                        <h2>ORDER COMPLETE!</h2>

                        <p>Thank you for shopping with AEROPHILE.</p>
                        <p>Your order has been successfully placed.</p>

                        <div class="order-divider"></div>

                        <div class="order-card-row">
                            <span>ORDER NUMBER</span>
                            <strong>#<fmt:formatNumber value="${orderId}" pattern="00000"/></strong>
                        </div>

                        <div class="order-card-row">
                            <span>TOTAL</span>
                            <strong>¥ <fmt:formatNumber value="${orderTotalPrice}" pattern="#,##0"/></strong>
                        </div>

                        <div class="order-divider"></div>

                        <button type="button" class="login-submit" id="orderCompleteOk">OK</button>

                    </div>

                </div>

            </div>

        </div>

    </c:if>


    <%@ include file="/common/footer.jsp" %>
    <%@ include file="/common/popup.jsp" %>

    <script src="${pageContext.request.contextPath}/js/popup.js"></script>
    <script src="${pageContext.request.contextPath}/js/product.js"></script>
    <script src="${pageContext.request.contextPath}/js/index.js"></script>
    <script src="${pageContext.request.contextPath}/js/order.js"></script>

</body>
</html>