<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c"
    uri="http://java.sun.com/jsp/jstl/core"%>

<%@ taglib prefix="fmt"
    uri="http://java.sun.com/jsp/jstl/fmt"%>


<!-- 장바구니가 비어 있는 경우 -->

<c:if test="${empty cartList}">

    <div class="cart-empty">

        <p>YOUR CART IS EMPTY.</p>

        <span>Find something beautiful.</span>

    </div>

</c:if>


<!-- 장바구니 상품 목록 -->

<c:forEach var="cart" items="${cartList}">

    <div class="cart-item"
         data-cart-id="${cart.cartId}"
         data-quantity="${cart.quantity}"
         data-price="${cart.productPrice}">

        <!-- 상품 이미지 -->

        <div class="cart-item-image">

            <c:choose>

                <c:when test="${cart.productImage.startsWith('upload_')}">

                    <img src="${pageContext.request.contextPath}/ProductServlet?t_gubun=image&amp;name=${cart.productImage}"
                         alt="Product Image">

                </c:when>

                <c:otherwise>

                    <img src="${pageContext.request.contextPath}/images/${cart.productImage}"
                         alt="Product Image">

                </c:otherwise>

            </c:choose>

        </div>


        <!-- 상품 정보 -->

        <div class="cart-item-info">

            <p class="cart-item-name">

                <c:out value="${cart.productName}"/>

            </p>

            <p class="cart-item-price">

                ¥ <fmt:formatNumber
                    value="${cart.productPrice}"
                    pattern="#,##0"/>

            </p>


            <!-- 수량 변경 -->

            <div class="cart-quantity">

                <button type="button"
                        class="cart-minus-btn"
                        <c:if test="${cart.quantity le 1}">
                            disabled
                        </c:if>>
                    −
                </button>

                <span class="cart-item-quantity">
                    ${cart.quantity}
                </span>

                <button type="button"
                        class="cart-plus-btn">
                    ＋
                </button>

            </div>


            <!-- 상품별 합계 -->

            <p class="cart-item-subtotal">

                SUBTOTAL:

                ¥ <fmt:formatNumber
                    value="${cart.productPrice * cart.quantity}"
                    pattern="#,##0"/>

            </p>

        </div>


        <!-- 상품 삭제 -->

        <button type="button"
                class="cart-remove-btn">
            ×
        </button>

    </div>

</c:forEach>


<!-- 전체 상품 금액 -->

<input type="hidden"
       id="cartTotalValue"
       value="${cartTotal}">