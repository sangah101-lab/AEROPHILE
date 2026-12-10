$(function() {

    /* ========================================
       URL 설정
    ======================================== */

    var contextPath = $("body").attr("data-context-path") || "";

    var orderUrl = window.orderUrl || contextPath + "/OrderServlet";
    var adminUrl = window.adminUrl || contextPath + "/AdminServlet";


    /* ========================================
       주문 팝업 닫기
    ======================================== */

    function closeOrderPopups() {
        $("#orderDetailOverlay").removeClass("active");
        $("#adminOrderDetailOverlay").removeClass("active");
        $("#orderCompleteOverlay").removeClass("active");
    }


    /* ========================================
       구매자 주문 상세보기
    ======================================== */

    $(document).on("click", ".order-detail-btn", function() {

        var orderId = $(this).attr("data-order-id");

        closeOrderPopups();

        $("#orderDetailBody").html("<p>Loading...</p>");
        $("#orderDetailOverlay").addClass("active");

        $.ajax({

            url: orderUrl,
            type: "GET",
            dataType: "html",

            data: {
                t_gubun: "detail",
                t_orderId: orderId
            },

            success: function(result) {
                $("#orderDetailBody").html(result);
            },

            error: function() {
                $("#orderDetailBody").html("<p>Failed to load order details.</p>");
            }

        });

    });


	/* ========================================
	   관리자 주문 상세보기
	======================================== */

	$(document).on("click", ".admin-order-detail-btn", function(e) {
	    e.preventDefault();

	    var orderId = $(this).attr("data-order-id");

	    // 팝업 존재 여부 확인
	    if ($("#adminOrderDetailOverlay").length === 0) {
	        alert("ORDER DETAIL POPUP NOT FOUND.");
	        return;
	    }

	    if ($("#adminOrderDetailBody").length === 0) {
	        alert("ORDER DETAIL BODY NOT FOUND.");
	        return;
	    }

	    closeOrderPopups();

	    $("#adminOrderDetailBody").html("<p>Loading...</p>");
	    $("#adminOrderDetailOverlay").addClass("active");

	    $.ajax({
	        url: adminUrl,
	        type: "POST",
	        dataType: "html",
	        data: {
	            t_gubun: "orderDetail",
	            t_orderId: orderId
	        },
	        success: function(result) {
	            $("#adminOrderDetailBody").html(result);
	        },
	        error: function(xhr) {
	            console.log(xhr.responseText);
	            $("#adminOrderDetailBody").html("<p>Failed to load order details. (" + xhr.status + ")</p>");
	        }
	    });
	});


    /* ========================================
       구매자 주문 상세보기 닫기
    ======================================== */

    $(document).on("click", "#closeOrderDetail, #orderDetailOk", function() {
        $("#orderDetailOverlay").removeClass("active");
    });


    /* ========================================
       관리자 주문 상세보기 닫기
    ======================================== */

    $(document).on("click", "#closeAdminOrderDetail, #adminOrderDetailOk", function() {
        $("#adminOrderDetailOverlay").removeClass("active");
    });


    /* ========================================
       주문 완료 팝업 닫기
    ======================================== */

    $(document).on("click", "#closeOrderComplete, #orderCompleteOk", function() {
        $("#orderCompleteOverlay").removeClass("active");
    });


    /* ========================================
       팝업 바깥 영역 클릭
    ======================================== */

    $("#orderDetailOverlay, #adminOrderDetailOverlay, #orderCompleteOverlay").on("click", function(e) {

        if (e.target === this) {
            $(this).removeClass("active");
        }

    });


    /* ========================================
       ESC 키로 팝업 닫기
    ======================================== */

    $(document).on("keydown", function(e) {

        if (e.keyCode === 27) {
            closeOrderPopups();
        }

    });


    /* ========================================
       주문하기
    ======================================== */

    var isOrdering = false;

    $("#checkoutForm").on("submit", function(e) {

        if (isOrdering) {
            e.preventDefault();
            return;
        }

        var recipientName = $.trim($("#recipientName").val());
        var phone = $.trim($("#phone").val());
        var postalCode = $.trim($("#postalCode").val());
        var address = $.trim($("#address").val());

        if (recipientName === "") {
            e.preventDefault();
            alert("Please enter the recipient's name.");
            $("#recipientName").focus();
            return;
        }

        if (phone === "") {
            e.preventDefault();
            alert("Please enter your phone number.");
            $("#phone").focus();
            return;
        }

        if (postalCode === "") {
            e.preventDefault();
            alert("Please enter your postal code.");
            $("#postalCode").focus();
            return;
        }

        if (address === "") {
            e.preventDefault();
            alert("Please enter your shipping address.");
            $("#address").focus();
            return;
        }

        if ($("input[name='t_paymentMethod']:checked").length === 0) {
            e.preventDefault();
            alert("Please select a payment method.");
            return;
        }

        if (!confirm("Would you like to place this order?\n")) {
            e.preventDefault();
            return;
        }

        isOrdering = true;

        $("#placeOrderBtn").prop("disabled", true);
        $("#placeOrderBtn").text("PROCESSING...");

    });


    /* ========================================
       뒤로가기 시 주문 버튼 복구
    ======================================== */

    $(window).on("pageshow", function() {

        isOrdering = false;

        $("#placeOrderBtn").prop("disabled", false);
        $("#placeOrderBtn").text("PLACE ORDER");

    });


    /* ========================================
       관리자 배송상태 변경
    ======================================== */

    $(document).on("submit", ".admin-order-status-form", function(e) {

        var form = $(this);

        var deliveryStatus = form.find("input[name='t_deliveryStatus']").val();

        var message = "";

        if (deliveryStatus === "SHIPPING") {

            message = "Would you like to ship this order?";

        } else if (deliveryStatus === "DELIVERED") {

            message = "Would you like to mark this order as delivered?";

        } else {

            e.preventDefault();
            alert("Invalid delivery status.");
            return;

        }

        if (form.data("submitting")) {
            e.preventDefault();
            return;
        }

        if (!confirm(message)) {
            e.preventDefault();
            return;
        }

        form.data("submitting", true);

        form.find("button[type='submit']").prop("disabled", true);
        form.find("button[type='submit']").text("PROCESSING...");

    });

});