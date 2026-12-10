
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="ko">

<head>
<script src="${pageContext.request.contextPath}/js/jquery-1.8.1.min.js"></script>

<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>AEROPHILE</title>

<!-- COMMON CSS -->
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/common.css">

<!-- INDEX CSS -->
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/index.css">

<!-- POPUP CSS -->
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/popup.css">

<!-- FOOTER CSS -->
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/footer.css">

</head>

<body data-context-path="${pageContext.request.contextPath}">

	<!-- =========================
         HEADER
    ========================= -->

	<%@ include file="/common/header.jsp"%>


	<!-- =========================
         MAIN CONTENT
    ========================= -->

	<main>

		<!-- MAIN VISUAL -->
		<div class="main-visual">

			<!-- LEFT IMAGE -->
			<div class="visual-image image-left">
				<img src="${pageContext.request.contextPath}/images/main1.jpg"
					alt="AEROPHILE visual 1">
			</div>

			<!-- RIGHT IMAGE -->
			<div class="visual-image image-right">
				<img src="${pageContext.request.contextPath}/images/main3.jpg"
					alt="AEROPHILE visual 2">
			</div>

			<!-- CENTER VIDEO -->
			<div class="main-video">

				<video autoplay muted loop playsinline>

					<source
						src="${pageContext.request.contextPath}/videos/main2video.mp4"
						type="video/mp4">

				</video>

			</div>

		</div>


		<!-- =========================
             SLOGAN
        ========================= -->

		<section class="slogan">

			<p class="scramble-text">未来は、もう始まっている。</p>

		</section>


		<!-- =========================
             FEATURED PRODUCTS
        ========================= -->

		<section class="featured">

			<h2 class="featured-title">OUR FEATURED PRODUCTS</h2>

			<p class="featured-subtitle">Selected objects from AEROPHILE</p>
			
<div class="product-grid">

    <c:forEach var="product" items="${featuredList}">

        <div class="product-item"
        	  data-product="${product.productId}"
         	  data-name="<c:out value='${product.productName}'/>"
         	  data-code="<c:out value='${product.productCode}'/>"
         	  data-price="${product.productPrice}"
         	  data-description="<c:out value='${product.productDescription}'/>">

            <div class="aero-window">

                <div class="window-header">

                    <span>${product.productCode}</span>

                    <div class="window-buttons">
                        <span>─</span>
                        <span>□</span>
                        <span>×</span>
                    </div>

                </div>

                
				<div class="window-image">

    				<c:choose>
        				<c:when test="${fn:startsWith(product.productImage, 'upload_')}">
            				<img src="${pageContext.request.contextPath}/ProductServlet?t_gubun=image&amp;name=${product.productImage}"
                 				alt="<c:out value='${product.productName}'/>">
        				</c:when>

        				<c:otherwise>
            				<img src="${pageContext.request.contextPath}/images/${product.productImage}"
                 				alt="<c:out value='${product.productName}'/>">
        				</c:otherwise>
    				</c:choose>

				</div>


                <div class="window-info">

                    <p class="product-name">
                        <c:out value="${product.productName}"/>
                    </p>

                    <p class="product-price">
                        ¥ <fmt:formatNumber value="${product.productPrice}" pattern="#,##0"/>
                    </p>

                </div>

                <!-- 관리자 전용 수정 버튼 -->
				<c:if test="${sessionScope.sessionID eq 'admin'}">

				    <button type="button"
            				class="edit-product-btn"
            				data-product-id="${product.productId}"
            				data-product-code="<c:out value='${product.productCode}'/>"
            				data-product-name="<c:out value='${product.productName}'/>"
            				data-product-price="${product.productPrice}"
            				data-product-image="<c:out value='${product.productImage}'/>"
            				data-product-description="<c:out value='${product.productDescription}'/>"
            				data-product-featured="${product.isFeatured}">

					        ✎ EDIT PRODUCT

				    </button>

				</c:if>

            </div>

        </div>

    </c:forEach>

</div>
			

		</section>


		<!-- =========================
             ABOUT FRUTIGER AERO
        ========================= -->

		<section class="about-aero" id="about">

			<h2 class="about-title scramble-text">What is FRUTIGER AERO?</h2>

			<div class="about-image">

				<img src="${pageContext.request.contextPath}/images/aboutaero.png"
					alt="Frutiger Aero CD">

			</div>

			<div class="about-content">

				<p class="scramble-text">Frutiger Aero is a design aesthetic
					that emerged in the mid-2000s, reflecting an optimistic vision of
					the future.</p>

				<p class="scramble-text">Clear blue skies, flowing water, glossy
					surfaces, and vibrant nature. A world where technology and nature
					exist in perfect harmony.</p>

				<p class="scramble-text">At AEROPHILE, we bring back the future
					we once imagined. A future filled with wonder, possibility, and
					beauty in everyday life.</p>

			</div>

		</section>

	</main>


	<!-- =========================
         FOOTER
    ========================= -->

	<%@ include file="/common/footer.jsp"%>


	<!-- =========================
         COMMON POPUPS
    ========================= -->

	<%@ include file="/common/popup.jsp"%>


	<!-- =========================
         JAVASCRIPT
    ========================= -->

	<script src="${pageContext.request.contextPath}/js/popup.js">
		
	</script>

	<script src="${pageContext.request.contextPath}/js/product.js">
		
	</script>

	<script src="${pageContext.request.contextPath}/js/index.js">
		
	</script>
	<script type="text/javascript">
		var checkedId = "";

		//아이디 중복확인
		function goCheckId() {

			var mem = document.forms["mem"];
			var id = mem.id.value.trim();

			if (id == "") {
				alert("PLEASE ENTER YOUR ID.");
				mem.id.focus();
				return;
			}

			checkedId = "";

			$.ajax({

				type : "POST",
				url : "${pageContext.request.contextPath}/MemberCheckId",
				data : "t_id=" + encodeURIComponent(id),
				dataType : "text",

				error : function() {
					alert("! CONNECTION FAILED !");
				},

				success : function(data) {

					var result = $.trim(data);

					// 중복확인 도중 아이디를 변경했다면 무시
					if (mem.id.value.trim() != id) {
						return;
					}

					if (result == "AVAILABLE") {

						$("#checkIdMessage").text("AVAILABLE ID!");
						$("#checkIdMessage").css("color", "green");

						checkedId = id;

					} else if (result == "UNAVAILABLE") {

						$("#checkIdMessage").text("ID ALREADY EXISTS.");
						$("#checkIdMessage").css("color", "red");

						checkedId = "";

					} else {

						$("#checkIdMessage").text("CHECK FAILED.");
						$("#checkIdMessage").css("color", "red");

						checkedId = "";
					}
				}
			});
		}

		$(function() {

			// 아이디 변경 시 중복확인 초기화
			$("#joinId").on("input", function() {

				checkedId = "";

				$("#checkIdMessage").text("");

			});

			// 회원가입 버튼 클릭 시 검사
			$("#joinForm").on("submit", function(e) {

				var mem = document.forms["mem"];
				var id = mem.id.value.trim();

				// 아이디 중복확인 여부
				if (checkedId == "" || checkedId != id) {

					alert("PLEASE CHECK YOUR ID FIRST.");
					mem.id.focus();

					e.preventDefault();
					return;
				}

				// 비밀번호 일치 여부
				var pw = $("#joinPw").val();
				var pwConfirm = $("#joinPwConfirm").val();

				if (pw != pwConfirm) {

					alert("PASSWORDS DO NOT MATCH.");

					$("#joinPwConfirm").focus();

					e.preventDefault();
					return;
				}

			});

		});
	</script>
	
<script>
$(function() {

    $(".edit-product-btn").on("click", function(e) {

        e.stopPropagation();

        var btn = $(this);

        // 기존 입력값 초기화
        $("#editProductForm")[0].reset();

        // 상품 수정 모드
        $("#productGubun").val("productUpdate");

        // 기존 상품 정보 불러오기
        $("#editProductId").val(
            btn.attr("data-product-id")
        );

        $("#editProductCode").val(
            btn.attr("data-product-code")
        );

        $("#editProductName").val(
            btn.attr("data-product-name")
        );

        $("#editProductPrice").val(
            btn.attr("data-product-price")
        );

        $("#editProductImage").val(
            btn.attr("data-product-image")
        );

        $("#editProductDescription").val(
            btn.attr("data-product-description")
        );

        // 기존 상품 이미지 불러오기
        var imageName = btn.attr("data-product-image");

        var imageUrl = btn.closest(".product-item")
                          .find(".window-image img")
                          .attr("src");

        if(imageUrl) {

            $("#editProductPreview")
                .attr("src", imageUrl)
                .show();

            $("#productImagePlaceholder").hide();

        } else {

            $("#editProductPreview")
                .removeAttr("src")
                .hide();

            $("#productImagePlaceholder").show();
        }

        // 기존 이미지 파일명 표시
        $("#editProductImageFile").val("");

        $("#editFileName").text(
            imageName || "No file selected"
        );

        // 대표 상품 여부
        if(btn.attr("data-product-featured") === "Y") {

            $("#featuredYes").prop("checked", true);

        } else {

            $("#featuredNo").prop("checked", true);
        }

        // 팝업 제목 설정
        $("#editProductTitle").text("EDIT PRODUCT");

        $("#editProductSubtitle").text(
            "Customize your collection."
        );

        $("#productWindowTitle").text(
            "AEROPHILE - Product Editor"
        );

        $("#saveProductBtn").text("SAVE CHANGES");

        // 수정 팝업 열기
        $("#editProductOverlay").addClass("active");

    });

    // 수정 팝업 닫기
    $("#closeEditProduct, #cancelEditProduct").on("click", function() {

        $("#editProductOverlay").removeClass("active");

    });

});
</script>
</body>
</html>