<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>

<c:choose>

    <c:when test="${not empty t_dto}">

        <div class="order-detail-content">

            <!-- 주문번호 및 주문일자 -->
            <div class="order-detail-heading">
                <h2>ORDER #<fmt:formatNumber value="${t_dto.orderId}" pattern="00000"/></h2>
                <span><fmt:formatDate value="${t_dto.createdAt}" pattern="yyyy-MM-dd"/></span>
            </div>

            <!-- 배송상태 -->
            <div class="order-detail-status">

                <c:choose>
                    <c:when test="${t_dto.deliveryStatus eq 'PREPARING'}">
                        <span class="order-status preparing">PREPARING</span>
                    </c:when>

                    <c:when test="${t_dto.deliveryStatus eq 'SHIPPING'}">
                        <span class="order-status shipping">SHIPPING</span>
                    </c:when>

                    <c:when test="${t_dto.deliveryStatus eq 'DELIVERED'}">
                        <span class="order-status delivered">DELIVERED</span>
                    </c:when>
                </c:choose>

            </div>

            <div class="order-divider"></div>

            <!-- 구매 상품 -->
            <section class="order-detail-section">

                <h3>_ORDERED PRODUCTS</h3>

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
                                ¥ <fmt:formatNumber value="${dto.subtotal}" pattern="#,##0"/>
                            </div>

                        </div>

                    </c:forEach>

                </div>

            </section>

            <div class="order-divider"></div>

            <!-- 배송 정보 -->
            <section class="order-detail-section">

                <h3>_SHIPPING INFORMATION</h3>

                <div class="order-card-row">
                    <span>RECIPIENT</span>
                    <strong><c:out value="${t_dto.recipientName}"/></strong>
                </div>

                <div class="order-card-row">
                    <span>PHONE NUMBER</span>
                    <strong><c:out value="${t_dto.phone}"/></strong>
                </div>

                <div class="order-card-row">
                    <span>POSTAL CODE</span>
                    <strong><c:out value="${t_dto.postalCode}"/></strong>
                </div>

                <div class="order-card-row delivery-address">
                    <span>ADDRESS</span>
                    <strong><c:out value="${t_dto.address}"/></strong>
                </div>

                <div class="order-card-row delivery-address">
                    <span>DETAIL ADDRESS</span>
                    <strong><c:out value="${t_dto.detailAddress}" default="-"/></strong>
                </div>

                <div class="order-card-row delivery-address">
                    <span>DELIVERY MESSAGE</span>
                    <strong><c:out value="${t_dto.deliveryMessage}" default="-"/></strong>
                </div>

            </section>

            <div class="order-divider"></div>

            <!-- 결제 정보 -->
            <section class="order-detail-section">

                <h3>_PAYMENT INFORMATION</h3>

                <div class="order-card-row">

                    <span>PAYMENT METHOD</span>

                    <strong>
                        <c:choose>
                            <c:when test="${t_dto.paymentMethod eq 'CARD'}">CREDIT CARD</c:when>
                            <c:when test="${t_dto.paymentMethod eq 'BANK'}">BANK TRANSFER</c:when>
                            <c:when test="${t_dto.paymentMethod eq 'CONVENIENCE'}">CONVENIENCE STORE</c:when>
                            <c:otherwise>UNKNOWN</c:otherwise>
                        </c:choose>
                    </strong>

                </div>

                <div class="order-card-row">
                    <span>PAYMENT TYPE</span>
                    <strong>DEMO PAYMENT</strong>
                </div>

                <div class="order-card-row">
                    <span>SUBTOTAL</span>
                    <strong>¥ <fmt:formatNumber value="${t_dto.totalPrice}" pattern="#,##0"/></strong>
                </div>

                <div class="order-card-row">
                    <span>SHIPPING</span>
                    <strong>FREE</strong>
                </div>

                <div class="order-divider"></div>

                <div class="order-total">
                    <span>TOTAL</span>
                    <strong>¥ <fmt:formatNumber value="${t_dto.totalPrice}" pattern="#,##0"/></strong>
                </div>

            </section>

            <!-- 확인 버튼 -->
            <button type="button" class="login-submit" id="orderDetailOk">OK</button>

        </div>

    </c:when>

    <c:otherwise>

        <div class="order-empty">
            <p><c:out value="${t_msg}" default="ORDER NOT FOUND."/></p>
            <button type="button" class="login-submit" id="orderDetailOk">OK</button>
        </div>

    </c:otherwise>

</c:choose>