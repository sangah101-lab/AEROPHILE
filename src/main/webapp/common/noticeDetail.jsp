<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:choose>

    <c:when test="${not empty t_dto}">

        <!-- 공지사항 번호 및 날짜 -->
        <div class="qna-detail-meta">

            <span>NOTICE NO. ${t_dto.noticeId}</span>

            <span>${t_dto.createdAt}</span>

        </div>

        <!-- 제목 -->
        <h2 id="detailTitle">
            <c:out value="${t_dto.noticeTitle}"/>
        </h2>

        <!-- 작성자 및 조회수 -->
        <div class="qna-detail-author">

            POSTED BY <c:out value="${t_dto.memberId}"/>

            &nbsp; | &nbsp;

            VIEWS ${t_dto.noticeHit}

        </div>

        <div class="support-divider"></div>

        <!-- 공지사항 내용 -->
        <div class="qna-detail-content"><c:out value="${t_dto.noticeContent}"/></div>

        <!-- 관리자 수정 및 삭제 -->
        <c:if test="${sessionScope.sessionID eq 'admin'}">

            <div class="support-divider"></div>

            <div class="support-detail-actions">

                <!-- 수정 버튼 -->
                <button type="button"
                        class="support-write-btn"
                        id="editNoticeBtn"
                        data-notice-id="${t_dto.noticeId}">

                    EDIT

                </button>

                <!-- 삭제 -->
                <form action="${pageContext.request.contextPath}/NoticeServlet"
                      method="post"
                      onsubmit="return confirm('ARE YOU SURE YOU WANT TO DELETE THIS NOTICE?');">

                    <input type="hidden"
                           name="t_gubun"
                           value="noticeDelete">

                    <input type="hidden"
                           name="t_noticeId"
                           value="${t_dto.noticeId}">

                    <button type="submit"
                            class="support-write-btn">

                        DELETE

                    </button>

                </form>

            </div>

        </c:if>

    </c:when>

    <c:otherwise>

        <p class="notice-empty">
            NOTICE NOT FOUND.
        </p>

    </c:otherwise>

</c:choose>