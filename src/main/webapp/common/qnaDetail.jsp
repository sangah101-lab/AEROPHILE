<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>


<c:choose>

    <c:when test="${not empty t_dto}">


        <%-- 질문 번호 및 작성일 --%>

        <div class="qna-detail-meta">

            <span>QUESTION NO. ${t_dto.qnaId}</span>

            <span>${t_dto.createdAt}</span>

        </div>


        <%-- 질문 제목 --%>

        <h2 id="qnaDetailTitle">

            <c:out value="${t_dto.qnaTitle}"/>

        </h2>


        <%-- 작성자 및 조회수 --%>

        <div class="qna-detail-author">

            POSTED BY <c:out value="${t_dto.memberId}"/>

            &nbsp; | &nbsp;

            VIEWS ${t_dto.qnaHit}

        </div>


        <div class="support-divider"></div>


        <%-- 질문 내용 --%>

        <div class="qna-detail-content" id="qnaDetailContent"><c:out value="${t_dto.qnaContent}"/></div>


        <%-- 질문 수정 및 삭제 --%>

        <div class="support-detail-actions qna-question-actions">


            <%-- 작성자 본인만 수정 가능 --%>

            <c:if test="${sessionScope.sessionID eq t_dto.memberId}">

                <button type="button"
                        class="support-write-btn"
                        id="editQnaBtn"
                        data-qna-id="${t_dto.qnaId}">

                    EDIT

                </button>

            </c:if>


            <%-- 작성자 또는 관리자만 삭제 가능 --%>

            <c:if test="${sessionScope.sessionID eq t_dto.memberId
                       or sessionScope.sessionID eq 'admin'}">

                <form action="${pageContext.request.contextPath}/QnaServlet"
                      method="post"
                      onsubmit="return confirm('ARE YOU SURE YOU WANT TO DELETE THIS QUESTION?');">

                    <input type="hidden"
                           name="t_gubun"
                           value="qnaDelete">

                    <input type="hidden"
                           name="t_qnaId"
                           value="${t_dto.qnaId}">

                    <button type="submit"
                            class="support-write-btn">

                        DELETE

                    </button>

                </form>

            </c:if>

        </div>


        <div class="support-divider"></div>


        <%-- 관리자 답변 영역 --%>

        <div class="qna-answer-panel">

            <div class="qna-answer-heading">

                <h3>◉ ADMIN RESPONSE</h3>

                <c:choose>

                    <c:when test="${not empty t_dto.qnaAnswer}">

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

            </div>


            <c:choose>


                <%-- 답변이 등록된 경우 --%>

                <c:when test="${not empty t_dto.qnaAnswer}">

                    <div class="qna-answer-meta">

                        <span>
                            <c:out value="${t_dto.answerId}"/>
                        </span>

                        <span>${t_dto.answerDate}</span>

                    </div>

                    <div class="qna-answer-content" id="qnaDetailAnswer"><c:out value="${t_dto.qnaAnswer}"/></div>

                </c:when>


                <%-- 답변이 등록되지 않은 경우 --%>

                <c:otherwise>

                    <p class="qna-no-answer">

                        No response has been received yet.

                    </p>

                </c:otherwise>

            </c:choose>


            <%-- 관리자 전용 답변 버튼 --%>

            <c:if test="${sessionScope.sessionID eq 'admin'}">

                <div class="support-detail-actions qna-answer-actions">

                    <c:choose>


                        <%-- 답변 수정 및 삭제 --%>

                        <c:when test="${not empty t_dto.qnaAnswer}">

                            <button type="button"
                                    class="support-write-btn"
                                    id="editQnaAnswerBtn"
                                    data-qna-id="${t_dto.qnaId}">

                                EDIT ANSWER

                            </button>


                            <form action="${pageContext.request.contextPath}/QnaServlet"
                                  method="post"
                                  onsubmit="return confirm('ARE YOU SURE YOU WANT TO DELETE THIS ANSWER?');">

                                <input type="hidden"
                                       name="t_gubun"
                                       value="qnaAnswerDelete">

                                <input type="hidden"
                                       name="t_qnaId"
                                       value="${t_dto.qnaId}">

                                <button type="submit"
                                        class="support-write-btn">

                                    DELETE ANSWER

                                </button>

                            </form>

                        </c:when>


                        <%-- 새로운 답변 등록 --%>

                        <c:otherwise>

                            <button type="button"
                                    class="support-write-btn"
                                    id="openQnaAnswer"
                                    data-qna-id="${t_dto.qnaId}">

                                + ANSWER

                            </button>

                        </c:otherwise>

                    </c:choose>

                </div>

            </c:if>

        </div>

    </c:when>


    <%-- 질문이 존재하지 않는 경우 --%>

    <c:otherwise>

        <p class="notice-empty">

            QUESTION NOT FOUND.

        </p>

    </c:otherwise>

</c:choose>