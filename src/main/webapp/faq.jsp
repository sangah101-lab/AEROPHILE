<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>FAQ | AEROPHILE</title>

<script src="${pageContext.request.contextPath}/js/jquery-1.8.1.min.js"></script>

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
        faq.t_clickPage.value = num;
        faq.t_gubun.value = "list";
        faq.method = "post";
        faq.action = "FaqServlet";
        faq.submit();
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

    <img src="${pageContext.request.contextPath}/images/banner.jpg"
         alt="AEROPHILE Banner">

</section>


<!-- =========================
     FAQ
========================= -->

<main class="support-main">

    <div class="support-heading">

        <div>
            <h1>_FAQ</h1>
            <p>Frequently asked questions.</p>
        </div>

        <span class="support-count">
            TOTAL ${totalCount} FAQS
        </span>

    </div>


    <div class="support-window">

        <div class="support-window-header">

            <span>◉ AERO.Support — FAQ</span>

            <div class="support-window-buttons">
                <span>─</span>
                <span>□</span>
                <span>×</span>
            </div>

        </div>


        <div class="support-window-body">


            <!-- =========================
                 FAQ SEARCH
            ========================= -->

            <form name="faq" action="${pageContext.request.contextPath}/FaqServlet" method="get" class="notice-search">

                <input type="hidden" name="t_gubun" value="list">
                <input type="hidden" name="t_clickPage" value="1">

                <select name="t_select">

                    <option value="question"
                        ${t_select eq 'question' ? 'selected' : ''}>
                        QUESTION
                    </option>

                    <option value="answer"
                        ${t_select eq 'answer' ? 'selected' : ''}>
                        ANSWER
                    </option>

                </select>

                <input type="text"
                       name="t_search"
                       placeholder="Search..."
                       value="<c:out value='${t_search}'/>">

                <button type="submit"
                        class="support-write-btn">
                    SEARCH
                </button>

            </form>


            <!-- =========================
                 FAQ LIST
            ========================= -->

            <c:forEach items="${t_list}" var="dto" varStatus="status">

                <div class="faq-item"
                     data-faq-id="${dto.faqId}">


                    <!-- QUESTION -->

                    <button type="button"
                            class="faq-question"
                            aria-expanded="false">

                        <span class="faq-number">

                            Q.<fmt:formatNumber
                                value="${startNo - status.index}"
                                pattern="00"/>

                        </span>

                        <span class="faq-title"><c:out value="${dto.faqQuestion}"/></span>

                        <span class="faq-arrow">+</span>

                    </button>


                    <!-- ANSWER -->

                    <div class="faq-answer">

                        <p class="faq-answer-text"><c:out value="${dto.faqAnswer}"/></p>


                        <!-- ADMIN ONLY -->

                        <c:if test="${sessionScope.sessionID eq 'admin'}">

                            <div class="support-detail-actions faq-admin-actions">


                                <!-- EDIT -->

                                <button type="button"
                                        class="support-write-btn edit-faq-btn"
                                        data-faq-id="${dto.faqId}">

                                    EDIT

                                </button>


                                <!-- DELETE -->

                                <form action="${pageContext.request.contextPath}/FaqServlet"
                                      method="post"
                                      onsubmit="return confirm('ARE YOU SURE YOU WANT TO DELETE THIS FAQ?');">

                                    <input type="hidden"
                                           name="t_gubun"
                                           value="faqDelete">

                                    <input type="hidden"
                                           name="t_faqId"
                                           value="${dto.faqId}">

                                    <button type="submit"
                                            class="support-write-btn">

                                        DELETE

                                    </button>

                                </form>

                            </div>

                        </c:if>

                    </div>

                </div>

            </c:forEach>
<!-- PAGING -->
<div class="paging">
    ${pageDisplay}
</div>

            <!-- EMPTY LIST -->

            <c:if test="${empty t_list}">

                <p class="notice-empty">
                    NO FAQS FOUND.
                </p>

            </c:if>


            <!-- =========================
                 NEW FAQ BUTTON
            ========================= -->

            <c:if test="${sessionScope.sessionID eq 'admin'}">

                <div class="support-detail-actions">

                    <button type="button"
                            class="support-write-btn"
                            id="openFaqWrite">

                        NEW FAQ

                    </button>

                </div>

            </c:if>


        </div>

    </div>


    <!-- Q&A LINK -->

    <div class="support-help">

        <p>Still have questions?</p>

        <a href="${pageContext.request.contextPath}/qna.jsp">
            VISIT Q&A BOARD →
        </a>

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

<script src="${pageContext.request.contextPath}/js/faq.js"></script>


<script type="text/javascript">

    var checkedId = "";


    // 아이디 중복확인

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


        // 회원가입 검사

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