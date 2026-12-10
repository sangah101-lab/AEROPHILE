
<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%-- =========================
     LOGIN POPUP
========================= --%>

<div class="login-overlay" id="loginOverlay">

    <div class="login-window"
         role="dialog"
         aria-modal="true"
         aria-labelledby="loginTitle">

        <div class="login-window-header">
            <div class="login-window-title">
                <span class="window-symbol">◉</span>
                <span>AEROPHILE - User Login</span>
            </div>

            <div class="login-window-controls">
                <span>─</span>
                <span>□</span>
                <button type="button"
                        class="login-close"
                        id="closeLogin">×</button>
            </div>
        </div>

        <div class="login-content">

            <div class="glass-bubble bubble-1"></div>
            <div class="glass-bubble bubble-2"></div>
            <div class="glass-bubble bubble-3"></div>

            <div class="login-brand-icon">
                <img src="${pageContext.request.contextPath}/images/loginicon.png"
                     alt="Login Icon">
            </div>

            <h1 id="loginTitle">WELCOME BACK</h1>
            <p class="login-subtitle">
                Connect to your future.
            </p>

            <div class="login-form-panel">

                <form id="loginForm"
                      action="${pageContext.request.contextPath}/Member"
                      method="post">
					<input type="hidden" name="t_gubun" value="memberLogin">
                    <label for="userId">USER ID</label>
                    <input type="text"
                           id="userId"
                           name="id"
                           placeholder="Enter your ID"
                           autocomplete="username"
                           required>

                    <label for="userPw">PASSWORD</label>
                    <input type="password"
                           id="userPw"
                           name="password"
                           placeholder="Enter your password"
                           autocomplete="current-password"
                           required>

                    <button type="submit"
                            class="login-submit">
                        LOGIN
                    </button>
                </form>

                <div class="login-links">
                    <a href="#" id="openJoin">
                        Create Account
                    </a>

                    <span>|</span>

                    <a href="#" id="openFindPassword">
                        Find Password
                    </a>
                </div>

            </div>

            <p class="login-status">
                ● AERO SYSTEM READY
            </p>
        </div>
    </div>
</div>


<%-- =========================
     JOIN POPUP
========================= --%>

<div class="login-overlay" id="joinOverlay">

    <div class="login-window"
         role="dialog"
         aria-modal="true"
         aria-labelledby="joinTitle">

        <div class="login-window-header">
            <div class="login-window-title">
                <span class="window-symbol">◉</span>
                <span>AEROPHILE - Create Account</span>
            </div>

            <div class="login-window-controls">
                <span>─</span>
                <span>□</span>
                <button type="button"
                        class="login-close"
                        id="closeJoin">×</button>
            </div>
        </div>

        <div class="login-content">

            <h1 id="joinTitle">JOIN AEROPHILE</h1>
            <p class="login-subtitle">
                Your future starts here.
            </p>

            <div class="login-form-panel">

                <form id="joinForm" name="mem" action="${pageContext.request.contextPath}/Member" method="post">
                <input type="hidden" name="t_gubun" value="memberJoin">

                    <div class="join-field">
                        <label for="joinId">USER ID</label>

                        <div class="join-id-row">
                            <input type="text"
                                   id="joinId"
                                   name="id"
                                   placeholder="Enter your ID"
                                   required>

                            <button type="button" id="checkId" onclick="goCheckId()">
                                CHECK
                            </button>
                        </div>
                        <p class="join-message" id="checkIdMessage"></p>
                    </div>

                    <div class="join-field">
                        <label for="joinPw">PASSWORD</label>
                        <input type="password"
                               id="joinPw"
                               name="password"
                               placeholder="Enter your password"
                               required>
                    </div>

                    <div class="join-field">
                        <label for="joinPwConfirm">
                            CONFIRM PASSWORD
                        </label>

                        <input type="password"
                               id="joinPwConfirm"
                               name="passwordConfirm"
                               placeholder="Confirm your password"
                               required>

                        <p class="join-message" id="pwMessage"></p>
                    </div>

                    <div class="join-field">
                        <label for="joinName">NAME</label>
                        <input type="text"
                               id="joinName"
                               name="name"
                               placeholder="Enter your name"
                               required>
                    </div>

                    <div class="join-field">
                        <label for="joinEmail">EMAIL</label>
                        <input type="email"
                               id="joinEmail"
                               name="email"
                               placeholder="example@email.com"
                               required>
                    </div>

                    <div class="join-agreement">
                        <label>
                            <input type="checkbox"
                                   id="agreeTerms"
                                   required>
                            I agree to the Terms of Service
                            and Privacy Policy.
                        </label>
                    </div>

                    <button type="submit" class="login-submit">
                        CREATE ACCOUNT
                    </button>

                </form>

                <p class="join-login-text">
                    Already have an account?
                    <a href="#" id="backToLogin">LOGIN</a>
                </p>

            </div>
        </div>
    </div>
</div>


<%-- =========================
     FIND PASSWORD POPUP
========================= --%>

<div class="login-overlay" id="findPasswordOverlay">

    <div class="login-window"
         role="dialog"
         aria-modal="true"
         aria-labelledby="findPasswordTitle">

        <div class="login-window-header">

            <div class="login-window-title">
                <span class="window-symbol">◉</span>
                <span>AEROPHILE - Password Recovery</span>
            </div>

            <div class="login-window-controls">
                <span>─</span>
                <span>□</span>

                <button type="button"
                        class="login-close"
                        id="closeFindPassword">×</button>
            </div>
        </div>

        <div class="login-content">

            <div class="glass-bubble bubble-1"></div>
            <div class="glass-bubble bubble-2"></div>
            <div class="glass-bubble bubble-3"></div>

            <div class="login-brand-icon">
                <img src="${pageContext.request.contextPath}/images/loginicon.png"
                     alt="AEROPHILE">
            </div>

            <h1 id="findPasswordTitle">FIND PASSWORD</h1>

            <p class="login-subtitle">
                Recover access to your future.
            </p>

            <div class="login-form-panel">

                <form id="findPasswordForm"
                      action="${pageContext.request.contextPath}/Member"
                      method="post">
					<input type="hidden" name="t_gubun" value="findPassword">
                    <label for="findUserId">USER ID</label>
                    <input type="text"
                           id="findUserId"
                           name="id"
                           placeholder="Enter your ID"
                           required>

                    <label for="findEmail">EMAIL ADDRESS</label>
                    <input type="email"
                           id="findEmail"
                           name="email"
                           placeholder="example@email.com"
                           required>

                    <button type="submit" class="login-submit">
                        FIND PASSWORD
                    </button>
                </form>

                <div class="find-password-links">
                    <a href="#" id="backToLoginFromFind">
                        ← BACK TO LOGIN
                    </a>
                </div>
            </div>

            <p class="login-status">
                ● AERO SYSTEM READY
            </p>
        </div>
    </div>
</div>


<%-- =========================
     CART POPUP
========================= --%>

<div class="login-overlay cart-overlay" id="cartOverlay">

    <div class="login-window"
         role="dialog"
         aria-modal="true"
         aria-labelledby="cartTitle">

        <div class="login-window-header">

            <div class="login-window-title">
                <span>◉ AEROPHILE - Shopping Cart</span>
            </div>

            <div class="login-window-controls">
                <span>─</span>
                <span>□</span>

                <button type="button"
                        class="login-close"
                        id="closeCart">×</button>
            </div>

        </div>

        <div class="login-content">

            <h1 id="cartTitle">MY CART</h1>

            <p class="login-subtitle">
                Your selected pieces of the future.
            </p>

            <div class="login-form-panel cart-panel">

                <!-- DB 장바구니 상품 목록 -->

<c:choose>

    <%-- 비로그인 상태 --%>

    <c:when test="${empty sessionScope.sessionID}">

        <div class="cart-guest">

            <img class="cart-guest-icon"
                 src="${pageContext.request.contextPath}/images/cart.png"
                 alt="Shopping Cart">

            <h2>YOUR SHOPPING CART</h2>

            <p class="cart-guest-message">
                Please log in to view your cart.
            </p>

            <button type="button"
                    class="login-submit"
                    id="cartLoginBtn">
                LOG IN
            </button>

            <p class="cart-guest-join">
                Don't have an account?
            </p>

            <a href="#" id="cartJoinBtn">
                Create Account
            </a>

        </div>

        <div class="cart-divider"></div>

        <div class="cart-total-row">

            <span>TOTAL PRICE</span>

            <strong>¥ 0</strong>

        </div>

        <button type="button"
                class="login-submit"
                id="checkoutBtn"
                disabled>
            CHECKOUT
        </button>

    </c:when>


    <%-- 로그인 상태 --%>

    <c:otherwise>

        <div id="cartListArea">

            <div class="cart-empty">
                <p>YOUR CART IS EMPTY.</p>
            </div>

        </div>

        <div class="cart-divider"></div>

        <div class="cart-total-row">

            <span>TOTAL PRICE</span>

            <strong id="cartTotal">¥ 0</strong>

        </div>

<button type="button" class="login-submit" id="checkoutBtn">CHECKOUT</button>

    </c:otherwise>

</c:choose>

            </div>

            <p class="login-status">
                ● AERO SYSTEM READY
            </p>

        </div>

    </div>

</div>

<!-- =========================
     PRODUCT DETAIL POPUP
========================= -->

<div class="login-overlay product-detail-overlay"
     id="productDetailOverlay">

    <div class="login-window product-detail-window"
         role="dialog"
         aria-modal="true"
         aria-labelledby="detailProductName">

        <!-- TITLE BAR -->
        <div class="login-window-header">

            <div class="login-window-title">
                <span>◉ AEROPHILE - Product Details</span>
            </div>

            <div class="login-window-controls">
                <span>─</span>
                <span>□</span>

                <button type="button"
                        class="login-close"
                        id="closeProductDetail"
                        aria-label="Close product details">
                    ×
                </button>
            </div>

        </div>

        <!-- PRODUCT CONTENT -->
        <div class="product-detail-content">

            <!-- LEFT : IMAGE -->
            <div class="product-detail-image">

                <img src="${pageContext.request.contextPath}/images/product1.png"
                     id="detailProductImage"
                     alt="Product Image">

            </div>

            <!-- RIGHT : INFORMATION -->
            <div class="product-detail-info">

                <p class="detail-product-code"
                   id="detailProductCode">
                    AERO.Product_01
                </p>

                <h2 id="detailProductName">
                    AQUA LIQUID MOUSE
                </h2>

                <p class="detail-product-price"
                   id="detailProductPrice">
                    ¥ 3,800
                </p>

                <div class="detail-divider"></div>

                <p class="detail-product-description"
                   id="detailProductDescription">
                    A little piece of the future.
                </p>

                <!-- QUANTITY -->
                <div class="detail-quantity-row">

                    <span>QUANTITY</span>

                    <div class="cart-quantity-control">

                        <button type="button"
                                id="detailMinusQty">
                            −
                        </button>

                        <span id="detailQty">1</span>

                        <button type="button"
                                id="detailPlusQty">
                            +
                        </button>

                    </div>

                </div>

                <!-- TOTAL -->
                <div class="detail-total-row">
                    <span>TOTAL</span>

                    <strong id="detailTotal">
                        ¥ 3,800
                    </strong>
                </div>

                <!-- ADD TO CART -->
                <button type="button"
                        class="login-submit detail-cart-btn"
                        id="addToCartBtn">
                    ADD TO CART
                </button>
            </div>
        </div>
        <div class="product-detail-status">
            ● AERO PRODUCT SYSTEM READY
        </div>
    </div>
</div>


<%-- =========================
     SEARCH POPUP
========================= --%>

<div class="login-overlay" id="searchOverlay">

    <div class="login-window"
         role="dialog"
         aria-modal="true"
         aria-labelledby="searchTitle">

        <div class="login-window-header">

            <div class="login-window-title">
                <span class="window-symbol">◉</span>
                <span>AEROPHILE - Product Search</span>
            </div>

            <div class="login-window-controls">
                <span>─</span>
                <span>□</span>

                <button type="button"
                        class="login-close"
                        id="closeSearch">×</button>
            </div>
        </div>

        <div class="login-content">

            <div class="glass-bubble bubble-1"></div>
            <div class="glass-bubble bubble-2"></div>
            <div class="glass-bubble bubble-3"></div>

            <h1 id="searchTitle">SEARCH PRODUCTS</h1>

            <p class="login-subtitle">
                Find your piece of the future.
            </p>

            <div class="login-form-panel">

                <form id="searchForm">

                    <label for="searchInput">
                        PRODUCT NAME OR CODE
                    </label>

                    <input type="text"
                           id="searchInput"
                           placeholder="Enter product name..."
                           autocomplete="off">

                    <button type="submit" class="login-submit">
                        SEARCH
                    </button>

                </form>

                <div id="searchResults" class="search-results">
                    <p class="search-placeholder">
                        Enter a keyword to search.
                    </p>
                </div>

            </div>

            <p class="login-status">
                ● AERO SYSTEM READY
            </p>

        </div>
    </div>
</div>
<%-- =========================
    MY INFO POPUP
========================= --%>

<div class="login-overlay" id="myInfoOverlay">

    <div class="login-window"
         role="dialog"
         aria-modal="true"
         aria-labelledby="myInfoTitle">

        <div class="login-window-header">

            <div class="login-window-title">
                <span class="window-symbol">◉</span>
                <span>AEROPHILE - My Information</span>
            </div>

            <div class="login-window-controls">
                <span>─</span>
                <span>□</span>
                <button type="button"
                        class="login-close"
                        id="closeMyInfo">×</button>
            </div>

        </div>

        <div class="login-content">

            <div class="glass-bubble bubble-1"></div>
            <div class="glass-bubble bubble-2"></div>
            <div class="glass-bubble bubble-3"></div>

            <div class="login-brand-icon">
                <img src="${pageContext.request.contextPath}/images/loginicon.png"
                     alt="AEROPHILE">
            </div>

            <h1 id="myInfoTitle">MY INFO</h1>

            <p class="login-subtitle">
                Your personal space in the future.
            </p>

            <div class="login-form-panel">

                <div id="myInfoView">

                    <label>USER ID</label>
                    <input type="text" id="infoId" readonly>

                    <label>NAME</label>
                    <input type="text" id="infoName" readonly>

                    <label>EMAIL</label>
                    <input type="email" id="infoEmail" readonly>

<button type="button" class="login-submit" id="editInfoBtn">EDIT INFO</button>

<%-- 구매내역 및 배송현황 --%>
<c:if test="${not empty sessionScope.sessionID}">

    <button type="button" class="login-submit" onclick="location.href='${pageContext.request.contextPath}/OrderServlet?t_gubun=history'">ORDER HISTORY</button>

    <button type="button" class="login-submit" onclick="location.href='${pageContext.request.contextPath}/OrderServlet?t_gubun=delivery'">DELIVERY STATUS</button>

</c:if>

<%-- 관리자 페이지 --%>
<c:if test="${sessionScope.sessionID eq 'admin'}">

    <button type="button" class="login-submit" onclick="location.href='${pageContext.request.contextPath}/AdminServlet'">ADMIN PAGE</button>

</c:if>

<button type="button" class="login-submit" id="logoutBtn">LOGOUT</button>
                    
                    <%-- 회원 탈퇴 버튼 --%>
					<c:if test="${not empty sessionScope.sessionID and sessionScope.sessionID ne 'admin'}">
    					<button type="button" id="openMemberDelete" class="member-delete-btn">
        					DELETE ACCOUNT
    					</button>
					</c:if>

                </div>

                <form id="myInfoEditForm"
                      action="${pageContext.request.contextPath}/Member"
                      method="post"
                      style="display:none;">

                    <input type="hidden"
                           name="t_gubun"
                           value="memberUpdate">

                    <label>USER ID</label>
                    <input type="text"
                           id="editInfoId"
                           readonly>

                    <label>NAME</label>
                    <input type="text"
                           id="editInfoName"
                           name="name"
                           required>

                    <label>EMAIL</label>
                    <input type="email"
                           id="editInfoEmail"
                           name="email"
                           required>

                    <label>CURRENT PASSWORD</label>
                    <input type="password"
                           name="currentPassword"
                           autocomplete="current-password"
                           required>

                    <label>NEW PASSWORD</label>
                    <input type="password"
                           name="newPassword"
                           autocomplete="new-password"
                           placeholder="Leave blank to keep current password">

                    <button type="submit"
                            class="login-submit">
                        SAVE CHANGES
                    </button>

                    <button type="button"
                            class="login-submit"
                            id="cancelEditInfo">
                        CANCEL
                    </button>

                </form>

            </div>

            <p class="login-status">
                ● AERO SYSTEM READY
            </p>

        </div>
    </div>
</div>

<%-- =========================
     ADMIN PRODUCT POPUP
========================= --%>

<c:if test="${sessionScope.sessionID eq 'admin'}">

<div class="login-overlay" id="editProductOverlay">

    <div class="login-window"
         role="dialog"
         aria-modal="true"
         aria-labelledby="editProductTitle">

        <div class="login-window-header">

            <div class="login-window-title">
                <span class="window-symbol">◉</span>
                <span id="productWindowTitle">
                    AEROPHILE - Product Editor
                </span>
            </div>

            <div class="login-window-controls">
                <span>─</span>
                <span>□</span>

                <button type="button"
                        class="login-close"
                        id="closeEditProduct">×</button>
            </div>

        </div>

        <div class="login-content">

            <div class="glass-bubble bubble-1"></div>
            <div class="glass-bubble bubble-2"></div>
            <div class="glass-bubble bubble-3"></div>

            <h1 id="editProductTitle">EDIT PRODUCT</h1>

            <p class="login-subtitle"
               id="editProductSubtitle">
                Customize your collection.
            </p>

            <div class="login-form-panel">

                <form id="editProductForm"
                      action="${pageContext.request.contextPath}/ProductServlet"
                      method="post"
                      enctype="multipart/form-data">

                    <input type="hidden"
                           name="t_gubun"
                           id="productGubun"
                           value="productUpdate">

                    <input type="hidden"
                           name="productId"
                           id="editProductId">

                    <!-- 상품 코드 -->

                    <label for="editProductCode">
                        PRODUCT CODE
                    </label>

                    <input type="text"
                           name="productCode"
                           id="editProductCode"
                           maxlength="30"
                           required>

                    <!-- 상품 이름 -->

                    <label for="editProductName">
                        PRODUCT NAME
                    </label>

                    <input type="text"
                           name="productName"
                           id="editProductName"
                           maxlength="100"
                           required>

                    <!-- 상품 가격 -->

                    <label for="editProductPrice">
                        PRICE (¥)
                    </label>

                    <input type="number"
                           name="productPrice"
                           id="editProductPrice"
                           min="0"
                           max="999999999"
                           required>

                    <!-- 상품 이미지 -->

                    <label for="editProductImageFile">
                        PRODUCT IMAGE
                    </label>

                    <div class="edit-image-preview-box">

                        <img id="editProductPreview"
                             alt="Product Image Preview"
                             style="display:none;">

                        <span id="productImagePlaceholder">
                            IMAGE PREVIEW
                        </span>

                    </div>

                    <div class="edit-file-upload">

                        <label for="editProductImageFile"
                               class="edit-file-button">
                            CHOOSE FILE
                        </label>

                        <span id="editFileName">
                            No file selected
                        </span>

                        <input type="file"
                               name="productImageFile"
                               id="editProductImageFile"
                               accept="image/png,image/jpeg,image/gif,image/webp"
                               style="display:none;">

                    </div>

                    <input type="hidden"
                           name="productImage"
                           id="editProductImage">

                    <p class="product-image-guide">
                        PNG, JPG, GIF, WEBP / MAX 5MB
                    </p>

                    <!-- 상품 설명 -->

                    <label for="editProductDescription">
                        DESCRIPTION
                    </label>

                    <textarea name="productDescription"
                              id="editProductDescription"
                              maxlength="4000"
                              rows="4"></textarea>

                    <!-- 대표 상품 설정 -->

                    <label>FEATURED PRODUCT</label>

                    <div class="product-featured-row">

                        <label>
                            <input type="radio"
                                   name="isFeatured"
                                   id="featuredYes"
                                   value="Y">
                            YES
                        </label>

                        <label>
                            <input type="radio"
                                   name="isFeatured"
                                   id="featuredNo"
                                   value="N"
                                   checked>
                            NO
                        </label>

                    </div>

                    <p class="product-featured-guide">
                        Display this product on the main page.
                    </p>

                    <!-- 저장 버튼 -->

                    <button type="submit"
                            class="login-submit"
                            id="saveProductBtn">
                        SAVE CHANGES
                    </button>

                    <button type="button"
                            class="login-submit"
                            id="cancelEditProduct">
                        CANCEL
                    </button>

                </form>

            </div>

            <p class="login-status">
                ● AERO SYSTEM READY
            </p>

        </div>

    </div>

</div>

</c:if>
<!-- NOTICE DETAIL POPUP -->

<div class="login-overlay" id="noticeDetailOverlay">

    <div class="login-window notice-window">

        <div class="login-window-header">

            <div class="login-window-title">
                <span>◉ AEROPHILE - Notice Details</span>
            </div>

            <div class="login-window-controls">
                <span>─</span>
                <span>□</span>

                <button type="button"
                        class="login-close"
                        id="closeNoticeDetail">×</button>
            </div>

        </div>

        <div class="login-content">

            <div class="login-form-panel"
                 id="noticeDetailBody">
            </div>

        </div>

    </div>

</div>

<!-- NOTICE WRITE & EDIT POPUP -->

<c:if test="${sessionScope.sessionID eq 'admin'}">

    <div class="login-overlay" id="noticeWriteOverlay">

        <div class="login-window notice-window">

            <div class="login-window-header">

                <div class="login-window-title">

                    <span>◉</span>

                    <span id="noticeWriteTitle">
                        AEROPHILE - Write Notice
                    </span>

                </div>

                <div class="login-window-controls">

                    <span>─</span>
                    <span>□</span>

                    <button type="button"
                            class="login-close"
                            id="closeNoticeWrite">×</button>

                </div>

            </div>

            <div class="login-content">

                <div class="login-form-panel">

                    <form id="noticeForm"
                          action="${pageContext.request.contextPath}/NoticeServlet"
                          method="post">

                        <input type="hidden"
                               name="t_gubun"
                               id="noticeGubun"
                               value="noticeSave">

                        <input type="hidden"
                               name="t_noticeId"
                               id="editNoticeId">

                        <label for="editNoticeTitle">
                            TITLE
                        </label>

                        <input type="text"
                               name="t_title"
                               id="editNoticeTitle"
                               placeholder="Enter notice title..."
                               maxlength="200"
                               required>

                        <label for="editNoticeContent">
                            CONTENT
                        </label>

                        <textarea name="t_content"
                                  id="editNoticeContent"
                                  placeholder="Write your notice here..."
                                  rows="10"
                                  maxlength="4000"
                                  required></textarea>

                        <button type="submit"
                                class="login-submit"
                                id="noticeSubmitBtn">

                            POST NOTICE

                        </button>

                        <button type="button"
                                class="login-submit"
                                id="cancelNoticeWrite">

                            CANCEL

                        </button>

                    </form>

                </div>

            </div>

        </div>

    </div>

</c:if>

<!-- =========================
     FAQ WRITE / EDIT POPUP
========================= -->

<c:if test="${sessionScope.sessionID eq 'admin'}">

    <div class="login-overlay" id="faqWriteOverlay">

        <div class="login-window notice-window">

            <!-- WINDOW HEADER -->

            <div class="login-window-header">

                <div class="login-window-title"
                     id="faqWriteTitle">

                    NEW FAQ

                </div>

                <div class="login-window-controls">

                    <span>─</span>
                    <span>□</span>

                    <button type="button"
                            class="login-close"
                            id="closeFaqWrite">

                        ×

                    </button>

                </div>

            </div>


            <!-- WINDOW CONTENT -->

            <div class="login-content">

                <div class="login-form-panel">

                    <form id="faqForm"
                          action="${pageContext.request.contextPath}/FaqServlet"
                          method="post">


                        <!-- 등록 / 수정 구분 -->

                        <input type="hidden"
                               name="t_gubun"
                               id="faqGubun"
                               value="faqSave">


                        <!-- FAQ 번호 -->

                        <input type="hidden"
                               name="t_faqId"
                               id="editFaqId">


                        <!-- QUESTION -->

                        <label for="editFaqQuestion">
                            QUESTION
                        </label>

                        <input type="text"
                               name="t_question"
                               id="editFaqQuestion"
                               placeholder="Enter your question..."
                               maxlength="200"
                               required>


                        <!-- ANSWER -->

                        <label for="editFaqAnswer">
                            ANSWER
                        </label>

                        <textarea name="t_answer"
                                  id="editFaqAnswer"
                                  placeholder="Enter your answer..."
                                  maxlength="4000"
                                  required></textarea>


                        <!-- SUBMIT -->

                        <button type="submit"
                                class="login-submit"
                                id="faqSubmitBtn">

                            POST FAQ

                        </button>


                        <!-- CANCEL -->

                        <button type="button"
                                class="login-submit"
                                id="cancelFaqWrite">

                            CANCEL

                        </button>

                    </form>

                </div>

            </div>

        </div>

    </div>

</c:if>

<!-- Q&A DETAIL POPUP -->

<div class="login-overlay" id="qnaDetailOverlay">

    <div class="login-window notice-window">

        <div class="login-window-header">

            <span class="login-window-title">
                ◉ AERO.Support — QUESTION
            </span>

            <div class="login-window-controls">

                <span>─</span>

                <span>□</span>

                <button type="button"
                        class="login-close"
                        id="closeQnaDetail">×</button>

            </div>

        </div>


        <div class="login-content">

            <div class="login-form-panel"
                 id="qnaDetailBody">

                <!-- AJAX로 qnaDetail.jsp 출력 -->

            </div>

        </div>

    </div>

</div>
<!-- Q&A WRITE / EDIT POPUP -->

<c:if test="${not empty sessionScope.sessionID}">

    <div class="login-overlay" id="qnaWriteOverlay">

        <div class="login-window notice-window">

            <div class="login-window-header">

                <span class="login-window-title"
                      id="qnaWriteTitle">
                    NEW QUESTION
                </span>

                <div class="login-window-controls">

                    <span>─</span>
                    <span>□</span>

                    <button type="button"
                            class="login-close"
                            id="closeQnaWrite">×</button>

                </div>

            </div>

            <div class="login-content">

                <div class="login-form-panel">

                    <form id="qnaForm"
                          action="${pageContext.request.contextPath}/QnaServlet"
                          method="post">

                        <input type="hidden"
                               name="t_gubun"
                               id="qnaGubun"
                               value="qnaSave">

                        <input type="hidden"
                               name="t_qnaId"
                               id="editQnaId">

                        <label for="editQnaTitle">TITLE</label>

                        <input type="text"
                               name="t_title"
                               id="editQnaTitle"
                               placeholder="Enter your question title"
                               maxlength="200"
                               required>

                        <label for="editQnaContent">CONTENT</label>

                        <textarea name="t_content"
                                  id="editQnaContent"
                                  placeholder="What would you like to ask?"
                                  maxlength="4000"
                                  required></textarea>

                        <button type="submit"
                                class="login-submit"
                                id="qnaSubmitBtn">
                            POST QUESTION
                        </button>

                        <button type="button"
                                class="login-submit"
                                id="cancelQnaWrite">
                            CANCEL
                        </button>

                    </form>

                </div>

            </div>

        </div>

    </div>

</c:if>

<!-- Q&A ANSWER POPUP -->

<c:if test="${sessionScope.sessionID eq 'admin'}">

    <div class="login-overlay" id="qnaAnswerOverlay">

        <div class="login-window notice-window">

            <div class="login-window-header">

                <span class="login-window-title"
                      id="qnaAnswerTitle">
                    NEW ANSWER
                </span>

                <div class="login-window-controls">

                    <span>─</span>
                    <span>□</span>

                    <button type="button"
                            class="login-close"
                            id="closeQnaAnswer">×</button>

                </div>

            </div>

            <div class="login-content">

                <div class="login-form-panel">

                    <form id="qnaAnswerForm"
                          action="${pageContext.request.contextPath}/QnaServlet"
                          method="post">

                        <input type="hidden"
                               name="t_gubun"
                               value="qnaAnswerSave">

                        <input type="hidden"
                               name="t_qnaId"
                               id="answerQnaId">

                        <label for="editQnaAnswer">
                            ADMIN RESPONSE
                        </label>

                        <textarea name="t_answer"
                                  id="editQnaAnswer"
                                  placeholder="Enter your response..."
                                  maxlength="4000"
                                  required></textarea>

                        <button type="submit"
                                class="login-submit"
                                id="qnaAnswerSubmitBtn">
                            POST ANSWER
                        </button>

                        <button type="button"
                                class="login-submit"
                                id="cancelQnaAnswer">
                            CANCEL
                        </button>

                    </form>

                </div>

            </div>

        </div>

    </div>

</c:if>

<c:if test="${not empty sessionScope.sessionID and sessionScope.sessionID ne 'admin'}">

    <div class="login-overlay" id="memberDeleteOverlay">

        <div class="login-window">

            <div class="login-window-header">

                <span class="login-window-title">
                    AERO.Member — Delete Account
                </span>

                <div class="login-window-controls">
                    <span>─</span>
                    <span>□</span>
                    <button type="button" class="login-close"
                            id="closeMemberDelete">×</button>
                </div>

            </div>

            <div class="login-content">

                <div class="login-form-panel">

                    <h2>Leaving AEROPHILE?</h2>

                    <p class="member-delete-message">
                        Your account will be permanently deleted.
                        This action cannot be undone.
                    </p>

                    <form id="memberDeleteForm"
                          method="post"
                          action="${pageContext.request.contextPath}/Member">

                        <input type="hidden"
                               name="t_gubun"
                               value="memberDelete">

                        <input type="password"
                               name="t_password"
                               placeholder="Current Password"
                               autocomplete="current-password"
                               required>

                        <button type="submit" class="login-submit">
                            DELETE ACCOUNT
                        </button>

                        <button type="button" class="login-submit"
                                id="cancelMemberDelete">
                            CANCEL
                        </button>

                    </form>

                </div>

            </div>

        </div>

    </div>

</c:if>
<%-- =========================
     ORDER DETAIL POPUP
========================= --%>

<c:if test="${not empty sessionScope.sessionID}">

    <div class="login-overlay" id="orderDetailOverlay">

        <div class="login-window order-detail-window" role="dialog" aria-modal="true" aria-labelledby="orderDetailTitle">

            <div class="login-window-header">

                <div class="login-window-title">
                    <span class="window-symbol">◉</span>
                    <span id="orderDetailTitle">AEROPHILE - Order Details</span>
                </div>

                <div class="login-window-controls">
                    <span>─</span>
                    <span>□</span>
                    <button type="button" class="login-close" id="closeOrderDetail">×</button>
                </div>

            </div>

            <div class="login-content">

                <div class="login-form-panel" id="orderDetailBody">

                    <%-- AJAX 주문 상세정보 출력 --%>

                </div>

            </div>

        </div>

    </div>

</c:if>
<%-- =========================
     ADMIN ORDER DETAIL POPUP
========================= --%>
<c:if test="${sessionScope.sessionID eq 'admin'}">
    <div class="login-overlay" id="adminOrderDetailOverlay">
        <div class="login-window order-detail-window" role="dialog" aria-modal="true" aria-labelledby="adminOrderDetailTitle">
            <div class="login-window-header">
                <div class="login-window-title">
                    <span class="window-symbol">◉</span>
                    <span id="adminOrderDetailTitle">AEROPHILE - Admin Order Details</span>
                </div>
                <div class="login-window-controls">
                    <span>─</span>
                    <span>□</span>
                    <button type="button" class="login-close" id="closeAdminOrderDetail">×</button>
                </div>
            </div>
            <div class="login-content">
                <div class="login-form-panel" id="adminOrderDetailBody">
                    <%-- AJAX 관리자 주문 상세정보 출력 --%>
                </div>
            </div>
        </div>
    </div>
</c:if>
<script>
    window.isLoggedIn = ${not empty sessionScope.sessionID};

    window.memberInfoUrl = "${pageContext.request.contextPath}/Member?t_gubun=memberInfo";
    window.logoutUrl = "${pageContext.request.contextPath}/Member?t_gubun=logout";

    window.cartUrl = "${pageContext.request.contextPath}/CartServlet";
    window.noticeUrl = "${pageContext.request.contextPath}/NoticeServlet";
    window.qnaUrl = "${pageContext.request.contextPath}/QnaServlet";

    window.orderUrl = "${pageContext.request.contextPath}/OrderServlet";
    window.adminUrl = "${pageContext.request.contextPath}/AdminServlet";
</script>