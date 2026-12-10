<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="en">
<head>
<script src="${pageContext.request.contextPath}/js/jquery-1.8.1.min.js"></script>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>NOTICE | AEROPHILE</title>
    
	<!-- COMMON CSS -->
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">

<!-- SUPPORT CSS -->
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/support.css">

<!-- INDEX CSS -->
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/index.css">

<!-- POPUP CSS -->
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/popup.css">

<!-- FOOTER CSS -->
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/footer.css">

<script>
    function goPageNumber(num) {
        noti.t_clickPage.value = num;
        noti.t_gubun.value = "list";
        noti.method = "post";
        noti.action = "NoticeServlet";
        noti.submit();
    }
</script>
</head>

<body data-context-path="${pageContext.request.contextPath}">


	<!-- =========================
         HEADER
    ========================= -->

	<%@ include file="/common/header.jsp"%>

<!-- COMMON BANNER -->
<section class="aero-banner">
    <img src="images/banner.jpg"
         alt="AEROPHILE Banner">
</section>

<!-- NOTICE -->
<main class="support-main">

    <div class="support-heading">
        <div>
            <h1>_NOTICE</h1>
            <p>Announcements from AEROPHILE.</p>
        </div>

        <span class="support-count">TOTAL ${totalCount} POSTS</span>
    </div>

    <div class="support-window">

        <div class="support-window-header">
            <span>◉ AERO.Support — NOTICE BOARD</span>

            <div class="support-window-buttons">
                <span>─</span>
                <span>□</span>
                <span>×</span>
            </div>
        </div>

        <div class="support-window-body">

    <!-- 검색 -->
    <form name="noti" class="notice-search" action="${pageContext.request.contextPath}/NoticeServlet" method="get">

        <input type="hidden" name="t_gubun" value="list">
        <input type="hidden" name="t_clickPage" value="1">

        <select name="t_select">

            <option value="title"
                ${t_select eq 'title' ? 'selected' : ''}>
                TITLE
            </option>

            <option value="content"
                ${t_select eq 'content' ? 'selected' : ''}>
                CONTENT
            </option>

        </select>

        <input type="text"
               name="t_search"
               value="<c:out value='${t_search}'/>"
               placeholder="Search notices...">

        <button type="submit" class="support-write-btn">
            SEARCH
        </button>

    </form>

    <!-- 목록 제목 -->
    <div class="support-list-header notice-list-header">

        <span>NO.</span>
        <span>TITLE</span>
        <span>DATE</span>
        <span>VIEWS</span>

    </div>

    <!-- 공지사항 목록 -->
    <c:forEach items="${t_list}" var="dto" varStatus="status">

        <button type="button"
                class="support-post notice-post"
                data-notice-id="${dto.noticeId}">

            <span class="post-number">
                <fmt:formatNumber value="${startNo - status.index}"
                                  pattern="00"/>
            </span>

            <span class="post-name">
                <c:out value="${dto.noticeTitle}"/>
            </span>

            <span class="post-date">
                ${dto.createdAt}
            </span>

            <span class="post-hit">
                ${dto.noticeHit}
            </span>

        </button>

    </c:forEach>
	
	<div class="paging">${pageDisplay}</div>
    
    <!-- 등록된 공지사항이 없을 경우 -->
    <c:if test="${empty t_list}">

        <div class="notice-empty">
            NO NOTICES FOUND.
        </div>

    </c:if>

    <!-- 관리자 작성 버튼 -->
    <c:if test="${sessionScope.sessionID eq 'admin'}">

        <div class="support-detail-actions">

            <button type="button"
                    class="support-write-btn"
                    id="openNoticeWrite">

                + WRITE NOTICE

            </button>

        </div>

    </c:if>

</div>
    </div>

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
