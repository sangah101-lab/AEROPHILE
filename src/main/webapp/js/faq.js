$(function() {

    /* =========================
       FAQ ACCORDION
    ========================= */

    $(".faq-question").on("click", function() {

        var item = $(this).closest(".faq-item");

        var isOpen = item.hasClass("open");


        // 다른 FAQ 닫기

        $(".faq-item").removeClass("open");

        $(".faq-question").attr("aria-expanded", "false");

        $(".faq-arrow").text("+");


        // 선택한 FAQ 열기

        if (!isOpen) {

            item.addClass("open");

            item.find(".faq-question")
                .attr("aria-expanded", "true");

            item.find(".faq-arrow").text("−");

        }

    });


    /* =========================
       NEW FAQ
    ========================= */

    $("#openFaqWrite").on("click", function() {


        // 입력창 초기화

        $("#faqForm")[0].reset();

        $("#editFaqId").val("");


        // 등록 모드

        $("#faqGubun").val("faqSave");

        $("#faqWriteTitle").text("NEW FAQ");

        $("#faqSubmitBtn").text("POST FAQ");


        // 팝업 열기

        $("#faqWriteOverlay").addClass("active");

    });


    /* =========================
       EDIT FAQ
    ========================= */

    $(".edit-faq-btn").on("click", function() {


        // 선택한 FAQ 가져오기

        var item = $(this).closest(".faq-item");

        var faqId = $(this).attr("data-faq-id");

        var question = item.find(".faq-title").text();

        var answer = item.find(".faq-answer-text").text();


        // 수정 모드

        $("#faqGubun").val("faqUpdate");

        $("#faqWriteTitle").text("EDIT FAQ");

        $("#faqSubmitBtn").text("SAVE CHANGES");


        // 기존 데이터 입력

        $("#editFaqId").val(faqId);

        $("#editFaqQuestion").val(question);

        $("#editFaqAnswer").val(answer);


        // 팝업 열기

        $("#faqWriteOverlay").addClass("active");

    });


    /* =========================
       CLOSE FAQ POPUP
    ========================= */

    $("#closeFaqWrite, #cancelFaqWrite").on("click", function() {

        $("#faqWriteOverlay").removeClass("active");

    });


    // 팝업 바깥쪽 클릭 시 닫기

    $("#faqWriteOverlay").on("click", function(e) {

        if (e.target == this) {

            $(this).removeClass("active");

        }

    });


    // ESC 키로 팝업 닫기

    $(document).on("keydown", function(e) {

        if (e.key === "Escape" || e.keyCode === 27) {

            $("#faqWriteOverlay").removeClass("active");

        }

    });


    /* =========================
       FAQ FORM VALIDATION
    ========================= */

    $("#faqForm").on("submit", function(e) {

        var question = $("#editFaqQuestion").val().trim();

        var answer = $("#editFaqAnswer").val().trim();


        if (question == "") {

            alert("PLEASE ENTER A QUESTION.");

            $("#editFaqQuestion").focus();

            e.preventDefault();

            return;

        }


        if (answer == "") {

            alert("PLEASE ENTER AN ANSWER.");

            $("#editFaqAnswer").focus();

            e.preventDefault();

            return;

        }

    });

});