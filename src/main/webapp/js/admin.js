$(function () {

    const contextPath = document.body.dataset.contextPath;

    const adminUrl = contextPath + "/AdminServlet";


    // 회원 상세정보 조회

    $(".admin-view-btn").on("click", function () {

        const memberId = $(this).attr("data-member-id");

        $.ajax({

            url: adminUrl,

            type: "GET",

            data: {
                t_gubun: "detail",
                t_memberId: memberId
            },

            success: function (result) {

                $("#adminDetailBody").html(result);

                $("#adminDetailOverlay").addClass("active");

            },

            error: function () {

                alert("FAILED TO LOAD MEMBER INFORMATION.");

            }

        });

    });


    // 상세정보 팝업 닫기

    $("#closeAdminDetail").on("click", function () {

        $("#adminDetailOverlay").removeClass("active");

    });


    // 상세정보 OK 버튼

    $(document).on("click", "#adminDetailOk", function () {

        $("#adminDetailOverlay").removeClass("active");

    });


    // 팝업 바깥 영역 클릭 시 닫기

    $("#adminDetailOverlay").on("click", function (e) {

        if (e.target === this) {

            $(this).removeClass("active");

        }

    });


    // ESC 키로 팝업 닫기

    $(document).on("keydown", function (e) {

        if (e.key === "Escape") {

            $("#adminDetailOverlay").removeClass("active");

        }

    });


    // 회원 활성화 및 비활성화 확인

    $(".admin-status-form").on("submit", function (e) {

        const memberId = $(this)
            .find("input[name='t_memberId']").val();

        const status = $(this)
            .find("input[name='t_memberStatus']").val();

        let message = "";

        if (status === "Y") {

            message = "Activate this member?\n\nID: " + memberId;

        } else {

            message = "Deactivate this member?\n\nID: " + memberId;

        }

        if (!confirm(message)) {

            e.preventDefault();

        }

    });

});