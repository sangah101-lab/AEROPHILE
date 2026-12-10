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

    <title>Q&A | AEROPHILE</title>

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
<script type="text/javascript">
function goPageNumber(num) {
    qna.t_clickPage.value = num;
    qna.t_gubun.value = "list";
    qna.method = "post";
    qna.action = "QnaServlet";
    qna.submit();
}
</script>
</head>

<body data-context-path="${pageContext.request.contextPath}">

	<!-- =========================
         HEADER
    ========================= -->

	<%@ include file="/common/header.jsp"%>

<!-- BANNER -->
<section class="aero-banner">
    <img src="${pageContext.request.contextPath}/images/banner.jpg"
         alt="AEROPHILE Banner">
</section>

<!-- Q&A -->
<main class="support-main">

    <div class="support-heading">

        <div>
            <h1>_Q&A</h1>
            <p>Questions from our community.</p>
        </div>

        <span class="support-count">
            TOTAL ${totalCount} QUESTIONS
        </span>

    </div>


    <div class="support-window">

        <div class="support-window-header">

            <span>◉ AERO.Support — Q&A BOARD</span>

            <div class="support-window-buttons">
                <span>─</span>
                <span>□</span>
                <span>×</span>
            </div>

        </div>


        <div class="support-window-body">


            <!-- SEARCH -->

            <form name="qna" action="${pageContext.request.contextPath}/QnaServlet" method="get" class="notice-search">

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

                    <option value="writer"
                        ${t_select eq 'writer' ? 'selected' : ''}>
                        WRITER
                    </option>

                </select>

                <input type="text"
                       name="t_search"
                       value="<c:out value='${t_search}'/>"
                       placeholder="Search questions...">

                <button type="submit"
                        class="support-write-btn">
                    SEARCH
                </button>

            </form>


            <!-- LIST HEADER -->

            <div class="support-list-header qna-list-header">

                <span>NO.</span>
                <span>TITLE</span>
                <span>WRITER</span>
                <span>DATE</span>
                <span>VIEWS</span>
                <span>STATUS</span>

            </div>


            <!-- Q&A LIST -->

            <c:forEach items="${t_list}" var="dto" varStatus="status">

                <button type="button"
                        class="support-post qna-post"
                        data-qna-id="${dto.qnaId}">


                    <!-- 질문 번호 -->

                    <span class="post-number">

                        <fmt:formatNumber
                            value="${startNo - status.index}"
                            pattern="00"/>

                    </span>


                    <!-- 제목 -->

                    <span class="post-name">

                        <c:out value="${dto.qnaTitle}"/>

                    </span>


                    <!-- 작성자 -->

                    <span class="post-writer">

                        <c:out value="${dto.memberId}"/>

                    </span>


                    <!-- 작성일 -->

                    <span class="post-date">

                        ${dto.createdAt}

                    </span>


                    <!-- 조회수 -->

                    <span class="post-hit">

                        ${dto.qnaHit}

                    </span>


                    <!-- 답변 상태 -->

                    <c:choose>

                        <c:when test="${not empty dto.qnaAnswer}">

                            <span class="qna-status answered">
                                ANSWERED
                            </span>

                        </c:when>

                        <c:otherwise>

                            <span class="qna-status waiting">
                                WAITING
                            </span>

                        </c:otherwise>

                    </c:choose>

                </button>

            </c:forEach>

<!-- PAGING -->
<div class="paging">
    ${pageDisplay}
</div>
            <!-- 등록된 질문이 없을 경우 -->

            <c:if test="${empty t_list}">

                <p class="notice-empty">
                    NO QUESTIONS FOUND.
                </p>

            </c:if>


            <!-- WRITE BUTTON -->

            <c:if test="${not empty sessionScope.sessionID and sessionScope.sessionID ne 'admin'}">

                <div class="support-detail-actions">

                    <button type="button"
                            class="support-write-btn"
                            id="openQnaWrite">

                        + WRITE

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

	<script src="${pageContext.request.contextPath}/js/popup.js"></script>

	<script src="${pageContext.request.contextPath}/js/product.js"></script>

	<script src="${pageContext.request.contextPath}/js/index.js"></script>
	
	<script src="${pageContext.request.contextPath}/js/qna.js"></script>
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
	

</body>
</html>
