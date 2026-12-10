
document.addEventListener("DOMContentLoaded", function () {

	const popupIds = [
	    "loginOverlay",
	    "joinOverlay",
	    "findPasswordOverlay",
	    "cartOverlay",
	    "searchOverlay",
	    "productDetailOverlay",
	    "myInfoOverlay",
	    "memberDeleteOverlay",
	    "orderDetailOverlay",
	    "adminOrderDetailOverlay",
	    "orderCompleteOverlay"
	];

    // 모든 팝업 닫기
    function closeAllPopups() {
        popupIds.forEach(function (id) {
            const popup = document.getElementById(id);

            if (popup) {
                popup.classList.remove("active");
            }
        });
    }

    // 지정한 팝업 열기
    function showPopup(id) {
        closeAllPopups();

        const popup = document.getElementById(id);
        if (!popup) return;

        popup.classList.add("active");

        const focusTarget = {
            loginOverlay: "userId",
            joinOverlay: "joinId",
            findPasswordOverlay: "findUserId",
            searchOverlay: "searchInput"
        };

        const inputId = focusTarget[id];
        const input = inputId
            ? document.getElementById(inputId)
            : null;

        if (input) input.focus();
    }

    // product.js에서도 사용하도록 공개
    window.AeroPopup = {
        open: showPopup,
        closeAll: closeAllPopups
    };

    function bindOpen(buttonId, popupId) {
        const button = document.getElementById(buttonId);
        if (!button) return;

        button.addEventListener("click", function (e) {
            e.preventDefault();
            showPopup(popupId);
        });
    }

    function bindClose(buttonId) {
        const button = document.getElementById(buttonId);
        if (!button) return;

        button.addEventListener("click", closeAllPopups);
    }

    // 팝업 열기
	const openLogin = document.getElementById("openLogin");

	// 회원정보 불러오기
	function loadMemberInfo() {

	    fetch(window.memberInfoUrl)
	        .then(function(response) {

	            if (!response.ok) {
	                throw new Error("FAILED TO LOAD MEMBER INFO.");
	            }

	            return response.json();

	        })
	        .then(function(member) {

	            document.getElementById("infoId").value = member.id;
	            document.getElementById("infoName").value = member.name;
	            document.getElementById("infoEmail").value = member.email;

	            document.getElementById("editInfoId").value = member.id;
	            document.getElementById("editInfoName").value = member.name;
	            document.getElementById("editInfoEmail").value = member.email;

	        })
	        .catch(function(error) {

	            console.error(error);
	            alert("FAILED TO LOAD MEMBER INFO.");

	        });
	}

	// 회원 아이콘 클릭
	if (openLogin) {
	    openLogin.addEventListener("click", function (e) {
	        e.preventDefault();

	        if (window.isLoggedIn) {
	            showPopup("myInfoOverlay");
	            loadMemberInfo();
	        } else {
	            showPopup("loginOverlay");
	        }
	    });
	}
    bindOpen("openJoin", "joinOverlay");
    bindOpen("openFindPassword", "findPasswordOverlay");
	// 장바구니 아이콘 클릭
	const openCart = document.getElementById("openCart");

	if (openCart) {

	    openCart.addEventListener("click", function(e) {

	        e.preventDefault();

	        showPopup("cartOverlay");

	        // 로그인 상태일 때만 DB에서 장바구니 조회
	        if (window.isLoggedIn) {

	            loadCart();

	        }

	    });

	}
	// 장바구니에서 로그인 및 회원가입
	bindOpen("cartLoginBtn", "loginOverlay");
	bindOpen("cartJoinBtn", "joinOverlay");

    // 이전 화면으로 이동
    bindOpen("backToLogin", "loginOverlay");
    bindOpen("backToLoginFromFind", "loginOverlay");

    // 팝업 닫기
    bindClose("closeLogin");
    bindClose("closeJoin");
    bindClose("closeFindPassword");
    bindClose("closeCart");
    bindClose("closeSearch");
    bindClose("closeProductDetail");
	bindClose("closeMyInfo");

    // 바깥쪽 클릭으로 닫기
    popupIds.forEach(function (id) {
        const popup = document.getElementById(id);
        if (!popup) return;

        popup.addEventListener("click", function (e) {
            if (e.target === popup) {
                closeAllPopups();
            }
        });
    });

    // ESC 키로 닫기
    document.addEventListener("keydown", function (e) {
        if (e.key === "Escape") {
            closeAllPopups();
        }
    });

    // 회원가입 비밀번호 확인
    const joinPw = document.getElementById("joinPw");
    const joinPwConfirm =
        document.getElementById("joinPwConfirm");
    const pwMessage = document.getElementById("pwMessage");
    const joinForm = document.getElementById("joinForm");

    function checkPassword() {
        if (!joinPw || !joinPwConfirm || !pwMessage) return;

        if (joinPwConfirm.value === "") {
            pwMessage.textContent = "";
        } else if (joinPw.value === joinPwConfirm.value) {
            pwMessage.textContent = "Passwords match.";
            pwMessage.style.color = "#398c70";
        } else {
            pwMessage.textContent = "Passwords do not match.";
            pwMessage.style.color = "#cb6262";
        }
    }

    if (joinPw && joinPwConfirm) {
        joinPw.addEventListener("input", checkPassword);
        joinPwConfirm.addEventListener("input", checkPassword);
    }

    if (joinForm) {
        joinForm.addEventListener("submit", function (e) {
            if (joinPw.value !== joinPwConfirm.value) {
                e.preventDefault();
                alert("비밀번호가 일치하지 않습니다.");
            }
        });
    }

    
	/* =========================
	   CART MANAGEMENT
	========================= */

	const cartListArea = document.getElementById("cartListArea");
	const cartTotal = document.getElementById("cartTotal");

	let cartBusy = false;


	// 엔화 표시
	function formatYen(price) {

	    return "¥ " + Number(price).toLocaleString("ja-JP");

	}


	// 장바구니 목록 불러오기
	function loadCart() {

	    if (!cartListArea) return;

	    return fetch(window.cartUrl + "?t_gubun=cartList", {
	        cache: "no-store"
	    })

	    .then(function(response) {

	        if (!response.ok) {
	            throw new Error("FAILED TO LOAD CART.");
	        }

	        return response.text();

	    })

	    .then(function(html) {

	        cartListArea.innerHTML = html;

	        const totalValue =
	            document.getElementById("cartTotalValue");

	        if (cartTotal) {

	            cartTotal.textContent = formatYen(
	                totalValue ? totalValue.value : 0
	            );

	        }

	    })

	    .catch(function(error) {

	        console.error(error);

	        cartListArea.textContent = "FAILED TO LOAD CART.";

	        if (cartTotal) {
	            cartTotal.textContent = "¥ 0";
	        }

	    });

	}


	// 장바구니 POST 요청
	function sendCartRequest(data) {

	    return fetch(window.cartUrl, {

	        method: "POST",

	        headers: {
	            "Content-Type":
	                "application/x-www-form-urlencoded;charset=UTF-8"
	        },

	        body: new URLSearchParams(data)

	    })

	    .then(function(response) {

	        if (!response.ok) {
	            throw new Error("CART REQUEST FAILED.");
	        }

	        return response.text();

	    })

	    .then(function(message) {

	        return message.trim();

	    });

	}


	/* =========================
	   ADD TO CART
	========================= */

	window.AeroCart = {

	    addProduct: function(productId, quantity) {

	        if (!window.isLoggedIn) {

	            alert("PLEASE LOGIN FIRST.");

	            showPopup("loginOverlay");

	            return;

	        }

	        if (cartBusy) return;

	        cartBusy = true;

	        sendCartRequest({

	            t_gubun: "cartSave",
	            productId: productId,
	            quantity: quantity

	        })

	        .then(function(message) {

	            alert(message);

	            if (message === "ADDED TO YOUR CART.") {

	                showPopup("cartOverlay");

	                return loadCart();

	            }

	        })

	        .catch(function(error) {

	            console.error(error);

	            alert("FAILED TO ADD PRODUCT.");

	        })

	        .then(function() {

	            cartBusy = false;

	        });

	    }

	};


	/* =========================
	   QUANTITY UPDATE
	========================= */

	function updateCart(cartId, quantity) {

	    if (quantity < 1 || quantity > 99999) return;

	    return sendCartRequest({

	        t_gubun: "cartUpdate",
	        cartId: cartId,
	        quantity: quantity

	    })

	    .then(function(message) {

	        if (message === "CART UPDATED.") {

	            return loadCart();

	        } else {

	            alert(message);

	        }

	    });

	}


	/* =========================
	   DELETE CART ITEM
	========================= */

	function deleteCart(cartId) {

	    if (!confirm("REMOVE THIS PRODUCT FROM YOUR CART?")) {

	        return;

	    }

	    return sendCartRequest({

	        t_gubun: "cartDelete",
	        cartId: cartId

	    })

	    .then(function(message) {

	        if (message === "PRODUCT REMOVED FROM CART.") {

	            return loadCart();

	        } else {

	            alert(message);

	        }

	    });

	}


	/* =========================
	   CART BUTTON EVENTS
	========================= */

	if (cartListArea) {

	    cartListArea.addEventListener("click", function(e) {

	        const button = e.target.closest("button");

	        if (!button || cartBusy) return;

	        const item = button.closest(".cart-item");

	        if (!item) return;

	        const cartId = Number(item.dataset.cartId);

	        const quantity = Number(item.dataset.quantity);

	        let request;

	        // 수량 감소
	        if (button.classList.contains("cart-minus-btn")) {

	            if (quantity > 1) {

	                request = updateCart(cartId, quantity - 1);

	            }

	        }

	        // 수량 증가
	        else if (button.classList.contains("cart-plus-btn")) {

	            request = updateCart(cartId, quantity + 1);

	        }

	        // 상품 삭제
	        else if (button.classList.contains("cart-remove-btn")) {

	            request = deleteCart(cartId);

	        }

	        if (!request) return;

	        cartBusy = true;

	        request

	        .catch(function(error) {

	            console.error(error);

	            alert("CART REQUEST FAILED.");

	        })

	        .then(function() {

	            cartBusy = false;

	        });

	    });

	}


	/* =========================
	   CHECKOUT
	========================= */

	const checkoutBtn = document.getElementById("checkoutBtn");

	if (checkoutBtn) {
	    checkoutBtn.addEventListener("click", function() {

	        if (!window.isLoggedIn) {
	            alert("PLEASE LOGIN FIRST.");
	            showPopup("loginOverlay");
	            return;
	        }

	        if (cartBusy) return;

	        const items = document.querySelectorAll("#cartListArea .cart-item");

	        if (items.length === 0) {
	            alert("YOUR CART IS EMPTY.");
	            return;
	        }

	        window.location.href = window.orderUrl + "?t_gubun=checkout";

	    });
	}
	// 회원정보 수정 화면 열기
	const editInfoBtn = document.getElementById("editInfoBtn");

	if (editInfoBtn) {
	    editInfoBtn.addEventListener("click", function () {

	        document.getElementById("myInfoView").style.display = "none";
	        document.getElementById("myInfoEditForm").style.display = "block";

	    });
	}

	// 회원정보 수정 취소
	const cancelEditInfo = document.getElementById("cancelEditInfo");

	if (cancelEditInfo) {
	    cancelEditInfo.addEventListener("click", function () {

	        document.getElementById("myInfoEditForm").reset();

	        document.getElementById("myInfoEditForm").style.display = "none";
	        document.getElementById("myInfoView").style.display = "block";

	    });
	}
	// 로그아웃
	   const logoutBtn = document.getElementById("logoutBtn");

	   if (logoutBtn) {
	       logoutBtn.addEventListener("click", function () {

	           window.location.href = window.logoutUrl;

	       });
	   }
	   /* =========================
	      MEMBER DELETE
	   ========================= */

	   const deleteForm = document.getElementById("memberDeleteForm");

	   // 회원 탈퇴 팝업 열기
	   bindOpen("openMemberDelete", "memberDeleteOverlay");

	   // 회원정보 팝업으로 돌아가기
	   bindOpen("closeMemberDelete", "myInfoOverlay");
	   bindOpen("cancelMemberDelete", "myInfoOverlay");

	   // 최종 탈퇴 확인
	   if (deleteForm) {
	       deleteForm.addEventListener("submit", function(e) {

	           if (!confirm("Are you sure you want to delete your account?")) {
	               e.preventDefault();
	           }

	       });
	   }
});
/* =========================
   NOTICE POPUP
========================= */

$(function() {

    // 공지사항 상세보기
    $(".notice-post").on("click", function() {

        var noticeId = $(this).attr("data-notice-id");

        $.ajax({

            type: "GET",
            url: window.noticeUrl,

            data: {
                t_gubun: "detail",
                t_noticeId: noticeId
            },

            success: function(data) {

                $("#noticeDetailBody").html(data);
                $("#noticeDetailOverlay").addClass("active");

            },

            error: function() {

                alert("FAILED TO LOAD NOTICE.");

            }

        });

    });


    // 상세보기 팝업 닫기
    $("#closeNoticeDetail").on("click", function() {

        $("#noticeDetailOverlay").removeClass("active");

    });


    // 공지사항 등록 팝업 열기
    $("#openNoticeWrite").on("click", function() {

        $("#noticeForm")[0].reset();

        $("#noticeGubun").val("noticeSave");
        $("#editNoticeId").val("");

        $("#noticeWriteTitle").text(
            "AERO.Support — Write Notice"
        );

        $("#noticeSubmitBtn").text("POST NOTICE");

        $("#noticeWriteOverlay").addClass("active");

    });


    // 공지사항 수정 팝업 열기
    $(document).on("click", "#editNoticeBtn", function() {

        var noticeId = $(this).attr("data-notice-id");

        var title = $("#noticeDetailBody #detailTitle")
                    .text().trim();

        var content = $("#noticeDetailBody .qna-detail-content")
                      .text();

        $("#noticeForm")[0].reset();

        $("#noticeGubun").val("noticeUpdate");

        $("#editNoticeId").val(noticeId);
        $("#editNoticeTitle").val(title);
        $("#editNoticeContent").val(content);

        $("#noticeWriteTitle").text(
            "AERO.Support — Edit Notice"
        );

        $("#noticeSubmitBtn").text("SAVE CHANGES");

        $("#noticeDetailOverlay").removeClass("active");
        $("#noticeWriteOverlay").addClass("active");

    });


    // 등록 및 수정 팝업 닫기
    $("#closeNoticeWrite, #cancelNoticeWrite").on("click", function() {

        $("#noticeWriteOverlay").removeClass("active");

    });


    // 팝업 외부 클릭 시 닫기
    $("#noticeDetailOverlay, #noticeWriteOverlay").on("click", function(e) {

        if (e.target === this) {

            $(this).removeClass("active");

        }

    });

});