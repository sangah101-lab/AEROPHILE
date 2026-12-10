$(function() {


    // ==============================
    // 질문 상세보기
    // ==============================

    $(".qna-post").on("click", function() {

        var qnaId = $(this).attr("data-qna-id");

        $.ajax({

            url: window.qnaUrl,

            type: "GET",

            data: {
                t_gubun: "detail",
                t_qnaId: qnaId
            },

            success: function(data) {

                $("#qnaDetailBody").html(data);

                $("#qnaDetailOverlay").addClass("active");

            },

			error: function(xhr) {
			    console.log(xhr.status);
			    console.log(xhr.responseText);

			    alert("FAILED TO LOAD QUESTION. " + xhr.status);
			}

        });

    });


    // ==============================
    // 상세보기 닫기
    // ==============================

    $("#closeQnaDetail").on("click", function() {

        $("#qnaDetailOverlay").removeClass("active");

    });


    // ==============================
    // 새로운 질문 등록
    // ==============================

    $("#openQnaWrite").on("click", function() {

        $("#qnaForm")[0].reset();

        $("#qnaGubun").val("qnaSave");

        $("#editQnaId").val("");

        $("#qnaWriteTitle").text("NEW QUESTION");

        $("#qnaSubmitBtn").text("POST QUESTION");

        $("#qnaWriteOverlay").addClass("active");

    });


    // ==============================
    // 질문 수정
    // ==============================

    $(document).on("click", "#editQnaBtn", function() {

        var qnaId = $(this).attr("data-qna-id");

        var title = $("#qnaDetailTitle").text().trim();

        var content = $("#qnaDetailContent").text();


        // 수정할 데이터 입력

        $("#qnaGubun").val("qnaUpdate");

        $("#editQnaId").val(qnaId);

        $("#editQnaTitle").val(title);

        $("#editQnaContent").val(content);


        // 팝업 제목 및 버튼 변경

        $("#qnaWriteTitle").text("EDIT QUESTION");

        $("#qnaSubmitBtn").text("SAVE CHANGES");


        // 팝업 전환

        $("#qnaDetailOverlay").removeClass("active");

        $("#qnaWriteOverlay").addClass("active");

    });


    // ==============================
    // 질문 등록 및 수정 팝업 닫기
    // ==============================

    $("#closeQnaWrite, #cancelQnaWrite").on("click", function() {

        $("#qnaWriteOverlay").removeClass("active");

    });


    // ==============================
    // 관리자 답변 등록
    // ==============================

    $(document).on("click", "#openQnaAnswer", function() {

        var qnaId = $(this).attr("data-qna-id");

        $("#qnaAnswerForm")[0].reset();

        $("#answerQnaId").val(qnaId);

        $("#qnaAnswerTitle").text("NEW ANSWER");

        $("#qnaAnswerSubmitBtn").text("POST ANSWER");


        // 팝업 전환

        $("#qnaDetailOverlay").removeClass("active");

        $("#qnaAnswerOverlay").addClass("active");

    });


    // ==============================
    // 관리자 답변 수정
    // ==============================

    $(document).on("click", "#editQnaAnswerBtn", function() {

        var qnaId = $(this).attr("data-qna-id");

        var answer = $("#qnaDetailAnswer").text();


        // 기존 답변 입력

        $("#answerQnaId").val(qnaId);

        $("#editQnaAnswer").val(answer);


        // 팝업 제목 및 버튼 변경

        $("#qnaAnswerTitle").text("EDIT ANSWER");

        $("#qnaAnswerSubmitBtn").text("SAVE CHANGES");


        // 팝업 전환

        $("#qnaDetailOverlay").removeClass("active");

        $("#qnaAnswerOverlay").addClass("active");

    });


    // ==============================
    // 답변 팝업 닫기
    // ==============================

    $("#closeQnaAnswer, #cancelQnaAnswer").on("click", function() {

        $("#qnaAnswerOverlay").removeClass("active");

    });


    // ==============================
    // 팝업 바깥 영역 클릭 시 닫기
    // ==============================

    $("#qnaDetailOverlay, #qnaWriteOverlay, #qnaAnswerOverlay")
        .on("click", function(e) {

            if (e.target === this) {

                $(this).removeClass("active");

            }

        });


    // ==============================
    // ESC 키로 팝업 닫기
    // ==============================

    $(document).on("keydown", function(e) {

        if (e.key === "Escape" || e.keyCode === 27) {

            $("#qnaDetailOverlay").removeClass("active");

            $("#qnaWriteOverlay").removeClass("active");

            $("#qnaAnswerOverlay").removeClass("active");

        }

    });


    // ==============================
    // 질문 입력값 검사
    // ==============================

    $("#qnaForm").on("submit", function(e) {

        var title = $("#editQnaTitle").val().trim();

        var content = $("#editQnaContent").val().trim();

        if (title === "" || content === "") {

            alert("PLEASE ENTER TITLE AND CONTENT.");

            e.preventDefault();

        }

    });


    // ==============================
    // 답변 입력값 검사
    // ==============================

    $("#qnaAnswerForm").on("submit", function(e) {

        var answer = $("#editQnaAnswer").val().trim();

        if (answer === "") {

            alert("PLEASE ENTER AN ANSWER.");

            e.preventDefault();

        }

    });


});