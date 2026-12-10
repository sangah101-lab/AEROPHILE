<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>CHECKOUT | AEROPHILE</title>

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

    <!-- 주문 화면 -->
    <main class="order-main">

        <div class="order-heading">
            <h1>_CHECKOUT</h1>
            <p>One step closer to the future.</p>
        </div>

        <form id="checkoutForm" action="${pageContext.request.contextPath}/OrderServlet" method="post">
            <input type="hidden" name="t_gubun" value="orderSave">

            <div class="checkout-layout">

                <!-- 왼쪽 영역 -->
                <div class="checkout-left">

                    <!-- 배송 정보 -->
                    <section class="order-window">

                        <div class="order-window-header">
                            <span>◉ AERO.Shipping Information</span>

                            <div class="order-window-buttons">
                                <span>─</span>
                                <span>□</span>
                                <span>×</span>
                            </div>
                        </div>

                        <div class="order-window-body">

                            <!-- 수령인 -->
                            <div class="order-field">
                                <label for="recipientName">RECIPIENT NAME *</label>
                                <input type="text" id="recipientName" name="t_recipientName" placeholder="Enter recipient name" maxlength="50" required>
                            </div>

                            <!-- 전화번호 -->
                            <div class="order-field">
                                <label for="phone">PHONE NUMBER *</label>
                                <input type="tel" id="phone" name="t_phone" placeholder="Enter phone number" maxlength="30" required>
                            </div>

                            <!-- 우편번호 -->
                            <div class="order-field">
                                <label for="postalCode">POSTAL CODE *</label>
                                <input type="text" id="postalCode" name="t_postalCode" placeholder="Enter postal code" maxlength="20" required>
                            </div>

                            <!-- 기본 주소 -->
                            <div class="order-field">
                                <label for="address">ADDRESS *</label>
                                <input type="text" id="address" name="t_address" placeholder="Enter shipping address" maxlength="300" required>
                            </div>

                            <!-- 상세 주소 -->
                            <div class="order-field">
                                <label for="detailAddress">DETAIL ADDRESS</label>
                                <input type="text" id="detailAddress" name="t_detailAddress" placeholder="Apartment, building, etc." maxlength="200">
                            </div>

                            <!-- 배송 요청사항 -->
                            <div class="order-field">
                                <label for="deliveryMessage">DELIVERY MESSAGE</label>
                                <textarea id="deliveryMessage" name="t_deliveryMessage" placeholder="Leave a message for delivery" maxlength="300"></textarea>
                            </div>

                        </div>
                    </section>

                    <!-- 결제수단 -->
                    <section class="order-window">

                        <div class="order-window-header">
                            <span>◉ AERO.Payment Method</span>

                            <div class="order-window-buttons">
                                <span>─</span>
                                <span>□</span>
                                <span>×</span>
                            </div>
                        </div>

                        <div class="order-window-body">

                            <div class="payment-options">

                                <!-- 카드 결제 -->
                                <label class="payment-option">
                                    <input type="radio" name="t_paymentMethod" value="CARD" checked required>

                                    <div class="payment-text">
                                        <strong>CREDIT CARD</strong>
                                        <span>Pay by credit or debit card.</span>
                                    </div>
                                </label>

                                <!-- 계좌이체 -->
                                <label class="payment-option">
                                    <input type="radio" name="t_paymentMethod" value="BANK">

                                    <div class="payment-text">
                                        <strong>BANK TRANSFER</strong>
                                        <span>Pay by bank transfer.</span>
                                    </div>
                                </label>

                                <!-- 편의점 결제 -->
                                <label class="payment-option">
                                    <input type="radio" name="t_paymentMethod" value="CONVENIENCE">

                                    <div class="payment-text">
                                        <strong>CONVENIENCE STORE</strong>
                                        <span>Pay at a convenience store.</span>
                                    </div>
                                </label>

                            </div>

                            <p class="payment-notice">
                                This is a demonstration payment system.
                                No actual payment will be processed.
                            </p>

                        </div>
                    </section>

                </div>

                <!-- 오른쪽 영역 -->
                <div class="checkout-right">

                    <section class="order-window order-summary">

                        <div class="order-window-header">
                            <span>◉ AERO.Order Summary</span>

                            <div class="order-window-buttons">
                                <span>─</span>
                                <span>□</span>
                                <span>×</span>
                            </div>
                        </div>

                        <div class="order-window-body">

                            <!-- 구매 상품 목록 -->
                            <div class="checkout-product-list">

                                <c:forEach items="${t_list}" var="dto">

                                    <div class="checkout-product">

                                        <!-- 상품 이미지 -->
                                        <c:choose>
                                            <c:when test="${fn:startsWith(dto.productImage, 'upload_')}">
                                                <c:url var="productImageUrl" value="/ProductServlet">
                                                    <c:param name="t_gubun" value="image"/>
                                                    <c:param name="name" value="${dto.productImage}"/>
                                                </c:url>
                                            </c:when>

                                            <c:otherwise>
                                                <c:url var="productImageUrl" value="/images/${dto.productImage}"/>
                                            </c:otherwise>
                                        </c:choose>

                                        <img class="checkout-product-image" src="<c:out value='${productImageUrl}'/>" alt="<c:out value='${dto.productName}'/>">

                                        <!-- 상품 정보 -->
                                        <div class="checkout-product-info">
                                            <h3><c:out value="${dto.productName}"/></h3>
                                            <p>¥ <fmt:formatNumber value="${dto.productPrice}" pattern="#,##0"/></p>
                                            <span>Quantity : ${dto.quantity}</span>
                                        </div>

                                        <!-- 상품별 합계 -->
                                        <div class="checkout-product-price">
                                            ¥ <fmt:formatNumber value="${dto.productPrice * dto.quantity}" pattern="#,##0"/>
                                        </div>

                                    </div>

                                </c:forEach>

                            </div>

                            <!-- 주문금액 -->
                            <div class="order-divider"></div>

                            <div class="order-price-row">
                                <span>SUBTOTAL</span>
                                <span>¥ <fmt:formatNumber value="${totalPrice}" pattern="#,##0"/></span>
                            </div>

                            <div class="order-price-row">
                                <span>SHIPPING</span>
                                <span>FREE</span>
                            </div>

                            <div class="order-divider"></div>

                            <div class="order-total">
                                <span>TOTAL</span>
                                <strong>¥ <fmt:formatNumber value="${totalPrice}" pattern="#,##0"/></strong>
                            </div>

                            <!-- 주문 버튼 -->
                            <button type="submit" id="placeOrderBtn" class="order-submit-btn">PLACE ORDER</button>

                            <a class="back-shopping" href="${pageContext.request.contextPath}/ProductServlet">BACK TO SHOPPING</a>

                        </div>

                    </section>

                </div>

            </div>

        </form>

    </main>

    <%@ include file="/common/footer.jsp" %>
    <%@ include file="/common/popup.jsp" %>

    <script src="${pageContext.request.contextPath}/js/popup.js"></script>
    <script src="${pageContext.request.contextPath}/js/product.js"></script>
    <script src="${pageContext.request.contextPath}/js/index.js"></script>
    <script src="${pageContext.request.contextPath}/js/order.js"></script>

</body>
</html>