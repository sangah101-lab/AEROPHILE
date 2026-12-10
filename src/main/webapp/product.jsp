
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<!DOCTYPE html>
<html lang="ko">

<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>AEROPHILE - ALL PRODUCTS</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/common.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/product.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/popup.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/footer.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/support.css">

<script>
    function goPageNumber(num) {
        prod.t_clickPage.value = num;
        prod.t_gubun.value = "productList";
        prod.method = "post";
        prod.action = "${pageContext.request.contextPath}/ProductServlet";
        prod.submit();
    }
</script>

</head>

<body>

<!-- =========================
     COMMON HEADER
========================= -->

<%@ include file="/common/header.jsp" %>


<!-- =========================
     COMMON BANNER
========================= -->

<section class="aero-banner">

    <img src="${pageContext.request.contextPath}/images/banner.jpg"
         alt="AEROPHILE Banner">

</section>

<form name="prod">
    <input type="hidden" name="t_gubun" value="productList">
    <input type="hidden" name="t_clickPage" value="1">
</form>
<!-- =========================
     PRODUCT SECTION
========================= -->

<main class="shop-main">

    <div class="shop-heading">

        <div>
            <h1>_ALL PRODUCTS</h1>
            <p>Explore objects from the future.</p>
        </div>

<div class="shop-heading-buttons">

    <c:if test="${sessionScope.sessionID eq 'admin'}">

        <button type="button"
                id="openAddProduct"
                class="search-open-btn">
            ＋ ADD PRODUCT
        </button>

    </c:if>

    <button type="button"
            id="openSearch"
            class="search-open-btn">
        ⌕ SEARCH
    </button>

</div>

    </div>


    <!-- PRODUCT LIST -->

    <div class="shop-grid">

        <c:forEach var="product" items="${productList}">

            <div class="shop-item"
     			 data-product="${product.productId}"
     			 data-product-code="${fn:escapeXml(product.productCode)}"
      			 data-product-name="${fn:escapeXml(product.productName)}"
     			 data-product-price="${product.productPrice}"
     			 data-product-description="${fn:escapeXml(product.productDescription)}"
     			 data-product-image="${fn:escapeXml(product.productImage)}"
     			 data-product-featured="${product.isFeatured}">

                <div class="aero-window">

                    <!-- WINDOW HEADER -->

                    <div class="window-header">

                        <span>
                            <c:out value="${product.productCode}"/>
                        </span>

                        <div class="window-buttons">
                            <span>─</span>
                            <span>□</span>
                            <span>×</span>
                        </div>

                    </div>


                    <!-- PRODUCT IMAGE -->

                    <div class="window-image">

                        <c:choose>

                            <c:when test="${fn:startsWith(product.productImage, 'upload_')}">

                                <img src="${pageContext.request.contextPath}/ProductServlet?t_gubun=image&amp;name=${product.productImage}"
                                     alt="<c:out value='${product.productName}'/>">

                            </c:when>

                            <c:otherwise>

                                <img src="${pageContext.request.contextPath}/images/${product.productImage}"
                                     alt="<c:out value='${product.productName}'/>">

                            </c:otherwise>

                        </c:choose>

                    </div>


                    <!-- PRODUCT INFORMATION -->

                    <div class="window-info">

    					<p class="product-name">
        					<c:out value="${product.productName}"/>
    					</p>

    					<p class="product-price">

        					¥ <fmt:formatNumber value="${product.productPrice}" pattern="#,##0"/>
						</p>

    <!-- 관리자 전용 상품 관리 버튼 -->

    		<c:if test="${sessionScope.sessionID eq 'admin'}">

        		<div class="product-admin-buttons">

            		<button type="button" class="product-edit-btn">EDIT</button>

            		<button type="button" class="product-delete-btn">DELETE</button>

        		</div>

    		</c:if>

		</div>

      </div>

    </div>

        </c:forEach>

    </div>
<!-- PAGING -->
<div class="paging">
    ${pageDisplay}
</div>
</main>


<!-- =========================
     COMMON FOOTER
========================= -->

<%@ include file="/common/footer.jsp" %>


<!-- =========================
     COMMON POPUPS
========================= -->

<%@ include file="/common/popup.jsp" %>


<!-- =========================
     JAVASCRIPT
========================= -->

<script src="${pageContext.request.contextPath}/js/jquery-1.8.1.min.js"></script>
<script src="${pageContext.request.contextPath}/js/popup.js"></script>


<script>

document.addEventListener("DOMContentLoaded", function() {

    /* =========================
       PRODUCT DATA
    ========================= */

    const items = Array.from(
        document.querySelectorAll(".shop-item")
    );

    const products = items.map(function(item) {

        const img = item.querySelector(".window-image img");

        return {

            id: Number(item.dataset.product),

            name: item.dataset.productName || "",

            code: item.dataset.productCode || "",

            price: Number(item.dataset.productPrice) || 0,

            description: item.dataset.productDescription || "",

            image: img ? img.src : ""

        };

    });


    /* =========================
       COMMON FUNCTIONS
    ========================= */

    function getElement(id) {
        return document.getElementById(id);
    }

    function formatYen(price) {

        return "¥ " + price.toLocaleString("ja-JP");

    }

    function openPopup(id) {

        const overlay = getElement(id);

        if (!overlay) return;

        overlay.classList.add("active");

    }

    function closePopup(id) {

        const overlay = getElement(id);

        if (!overlay) return;

        overlay.classList.remove("active");

    }


    /* =========================
       PRODUCT SEARCH
    ========================= */

    const openSearch = getElement("openSearch");
    const closeSearch = getElement("closeSearch");
    const searchOverlay = getElement("searchOverlay");
    const searchInput = getElement("searchInput");
    const searchForm = getElement("searchForm");
    const searchResults = getElement("searchResults");


    // OPEN SEARCH

    if (openSearch) {

        openSearch.addEventListener("click", function() {

            openPopup("searchOverlay");

            if (searchInput) {
                searchInput.focus();
            }

        });

    }


    // CLOSE SEARCH

    if (closeSearch) {

        closeSearch.addEventListener("click", function() {

            closePopup("searchOverlay");

        });

    }


    // CLICK OUTSIDE

    if (searchOverlay) {

        searchOverlay.addEventListener("click", function(e) {

            if (e.target === searchOverlay) {

                closePopup("searchOverlay");

            }

        });

    }


    // SEARCH PRODUCTS

    if (searchForm) {

        searchForm.addEventListener("submit", function(e) {

            e.preventDefault();

            const keyword = searchInput.value
                .trim()
                .toLowerCase();

            searchResults.innerHTML = "";


            if (keyword === "") {

                searchResults.innerHTML =
                    '<p class="search-placeholder">' +
                    'Please enter a keyword.' +
                    '</p>';

                return;

            }


            const matched = products.filter(function(product) {

                return product.name.toLowerCase().includes(keyword)
                    || product.code.toLowerCase().includes(keyword);

            });


            if (matched.length === 0) {

                searchResults.innerHTML =
                    '<p class="search-placeholder">' +
                    'No products found.' +
                    '</p>';

                return;

            }


            matched.forEach(function(product) {

                const item = document.createElement("div");

                item.className = "search-result-item";
                item.tabIndex = 0;
                item.setAttribute("role", "button");


                const img = document.createElement("img");

                img.src = product.image;
                img.alt = product.name;


                const info = document.createElement("div");


                const name = document.createElement("p");

                name.className = "search-result-name";
                name.textContent = product.name;


                const price = document.createElement("p");

                price.className = "search-result-price";
                price.textContent = formatYen(product.price);


                info.appendChild(name);
                info.appendChild(price);

                item.appendChild(img);
                item.appendChild(info);


                item.addEventListener("click", function() {

                    openProductDetail(product);

                });

                item.addEventListener("keydown", function(e) {

                    if (e.key === "Enter" || e.key === " ") {

                        e.preventDefault();
                        openProductDetail(product);

                    }

                });


                searchResults.appendChild(item);

            });

        });

    }


    /* =========================
       PRODUCT DETAIL POPUP
    ========================= */

    const detailOverlay =
        getElement("productDetailOverlay");

    const closeProductDetail =
        getElement("closeProductDetail");

    const detailProductImage =
        getElement("detailProductImage");

    const detailProductCode =
        getElement("detailProductCode");

    const detailProductName =
        getElement("detailProductName");

    const detailProductPrice =
        getElement("detailProductPrice");

    const detailProductDescription =
        getElement("detailProductDescription");

    const detailQty =
        getElement("detailQty");

    const detailTotal =
        getElement("detailTotal");


    let selectedProduct = null;
    let detailQuantity = 1;


    /* UPDATE DETAIL TOTAL */

    function updateDetailTotal() {

        if (!selectedProduct) return;

        detailQty.textContent = detailQuantity;

        detailTotal.textContent = formatYen(
            selectedProduct.price * detailQuantity
        );

    }


    /* OPEN PRODUCT DETAIL */

    function openProductDetail(product) {

        selectedProduct = product;

        detailQuantity = 1;


        detailProductImage.src = product.image;
        detailProductImage.alt = product.name;

        detailProductCode.textContent = product.code;

        detailProductName.textContent = product.name;

        detailProductPrice.textContent =
            formatYen(product.price);

        detailProductDescription.textContent =
            product.description;


        updateDetailTotal();

        closePopup("searchOverlay");

        openPopup("productDetailOverlay");

    }


    /* CLICK PRODUCT CARD */

    items.forEach(function(item, index) {

        item.setAttribute("tabindex", "0");
        item.setAttribute("role", "button");

        item.addEventListener("click", function(e) {

            // 관리자 버튼 클릭 시 상세보기 방지
            if (e.target.closest(".product-admin-buttons")) {
                return;
            }

            openProductDetail(products[index]);

        });

        item.addEventListener("keydown", function(e) {

            if (e.target !== item) return;

            if (e.key === "Enter" || e.key === " ") {

                e.preventDefault();

                openProductDetail(products[index]);

            }

        });

    });


    /* CLOSE PRODUCT DETAIL */

    if (closeProductDetail) {

        closeProductDetail.addEventListener("click", function() {

            closePopup("productDetailOverlay");

        });

    }


    if (detailOverlay) {

        detailOverlay.addEventListener("click", function(e) {

            if (e.target === detailOverlay) {

                closePopup("productDetailOverlay");

            }

        });

    }


    /* =========================
       DETAIL QUANTITY
    ========================= */

    const detailMinusQty =
        getElement("detailMinusQty");

    const detailPlusQty =
        getElement("detailPlusQty");


    if (detailMinusQty) {

        detailMinusQty.addEventListener("click", function() {

            if (detailQuantity > 1) {

                detailQuantity--;

                updateDetailTotal();

            }

        });

    }


    if (detailPlusQty) {

        detailPlusQty.addEventListener("click", function() {

            detailQuantity++;

            updateDetailTotal();

        });

    }


    /* =========================
    ADD TO CART
 ========================= */

 const addToCartBtn =
     getElement("addToCartBtn");

 if (addToCartBtn) {

     addToCartBtn.addEventListener("click", function() {

         if (!selectedProduct) return;

         window.AeroCart.addProduct(
             selectedProduct.id,
             detailQuantity
         );

     });

 }

    /* =========================
       ESC KEY
    ========================= */

    document.addEventListener("keydown", function(e) {

        if (e.key === "Escape") {

            closePopup("searchOverlay");

            closePopup("productDetailOverlay");

        }

    });

});

</script>
<script>

document.addEventListener("DOMContentLoaded", function() {

    /* =========================
       ADMIN PRODUCT MANAGEMENT
    ========================= */

    const overlay = document.getElementById("editProductOverlay");
    const form = document.getElementById("editProductForm");

    // 관리자가 아니면 실행하지 않음
    if (!overlay || !form) return;

    const openAddProduct = document.getElementById("openAddProduct");
    const closeEditProduct = document.getElementById("closeEditProduct");
    const cancelEditProduct = document.getElementById("cancelEditProduct");

    const productGubun = document.getElementById("productGubun");
    const productId = document.getElementById("editProductId");
    const productCode = document.getElementById("editProductCode");
    const productName = document.getElementById("editProductName");
    const productPrice = document.getElementById("editProductPrice");
    const productImage = document.getElementById("editProductImage");
    const productDescription = document.getElementById("editProductDescription");

    const imageFile = document.getElementById("editProductImageFile");
    const preview = document.getElementById("editProductPreview");
    const placeholder = document.getElementById("productImagePlaceholder");
    const fileName = document.getElementById("editFileName");

    const featuredYes = document.getElementById("featuredYes");
    const featuredNo = document.getElementById("featuredNo");

    const title = document.getElementById("editProductTitle");
    const subtitle = document.getElementById("editProductSubtitle");
    const windowTitle = document.getElementById("productWindowTitle");
    const saveBtn = document.getElementById("saveProductBtn");

    let originalImage = "";
    let previewUrl = null;


    /* =========================
       IMAGE PREVIEW
    ========================= */

    function showPreview(src) {

        if (src) {

            preview.src = src;
            preview.style.display = "block";
            placeholder.style.display = "none";

        } else {

            preview.removeAttribute("src");
            preview.style.display = "none";
            placeholder.style.display = "block";

        }

    }

    function clearPreviewUrl() {

        if (previewUrl) {

            URL.revokeObjectURL(previewUrl);
            previewUrl = null;

        }

    }


    /* =========================
       OPEN / CLOSE POPUP
    ========================= */

    function openProductPopup() {

        overlay.classList.add("active");

    }

    function closeProductPopup() {

        overlay.classList.remove("active");

        clearPreviewUrl();

        form.reset();

        originalImage = "";

        showPreview("");

    }


    /* =========================
       ADD PRODUCT
    ========================= */

    if (openAddProduct) {

        openAddProduct.addEventListener("click", function() {

            form.reset();

            clearPreviewUrl();

            productGubun.value = "productSave";

            productId.value = "";
            productCode.value = "";
            productName.value = "";
            productPrice.value = "";
            productImage.value = "";
            productDescription.value = "";

            featuredNo.checked = true;

            originalImage = "";

            showPreview("");

            fileName.textContent = "No file selected";

            title.textContent = "ADD PRODUCT";

            subtitle.textContent =
                "Create a new product for your collection.";

            windowTitle.textContent =
                "AEROPHILE - Add Product";

            saveBtn.textContent = "ADD PRODUCT";

            openProductPopup();

        });

    }


    /* =========================
       EDIT PRODUCT
    ========================= */

    document.querySelectorAll(".product-edit-btn")
        .forEach(function(button) {

        button.addEventListener("click", function(e) {

            e.stopPropagation();

            const item = button.closest(".shop-item");

            if (!item) return;

            form.reset();

            clearPreviewUrl();

            productGubun.value = "productUpdate";

            productId.value =
                item.dataset.product;

            productCode.value =
                item.dataset.productCode || "";

            productName.value =
                item.dataset.productName || "";

            productPrice.value =
                item.dataset.productPrice || "";

            productImage.value =
                item.dataset.productImage || "";

            productDescription.value =
                item.dataset.productDescription || "";

            // 대표 상품 여부
            if (item.dataset.productFeatured === "Y") {

                featuredYes.checked = true;

            } else {

                featuredNo.checked = true;

            }

            // 기존 상품 이미지
            const img = item.querySelector(".window-image img");

            originalImage = img ? img.src : "";

            showPreview(originalImage);

            fileName.textContent =
                productImage.value || "No file selected";

            title.textContent = "EDIT PRODUCT";

            subtitle.textContent =
                "Customize your collection.";

            windowTitle.textContent =
                "AEROPHILE - Product Editor";

            saveBtn.textContent = "SAVE CHANGES";

            openProductPopup();

        });

    });


    /* =========================
       IMAGE FILE CHANGE
    ========================= */

    imageFile.addEventListener("change", function() {

        const file = imageFile.files[0];

        clearPreviewUrl();

        if (!file) {

            showPreview(originalImage);

            fileName.textContent =
                productImage.value || "No file selected";

            return;

        }

        const allowedTypes = [

            "image/png",
            "image/jpeg",
            "image/gif",
            "image/webp"

        ];

        // 이미지 형식 검사
        if (!allowedTypes.includes(file.type)) {

            alert("INVALID IMAGE FORMAT.");

            imageFile.value = "";

            showPreview(originalImage);

            fileName.textContent =
                productImage.value || "No file selected";

            return;

        }

        // 이미지 크기 검사
        if (file.size > 5 * 1024 * 1024) {

            alert("IMAGE SIZE MUST BE UNDER 5MB.");

            imageFile.value = "";

            showPreview(originalImage);

            fileName.textContent =
                productImage.value || "No file selected";

            return;

        }

        fileName.textContent = file.name;

        previewUrl = URL.createObjectURL(file);

        showPreview(previewUrl);

    });


    /* =========================
       PRODUCT SAVE / UPDATE
    ========================= */

    form.addEventListener("submit", function(e) {

        // 상품 추가 시 이미지 필수
        if (productGubun.value === "productSave" &&
            imageFile.files.length === 0) {

            e.preventDefault();

            alert("PLEASE SELECT A PRODUCT IMAGE.");

            return;

        }

        // 공백 입력 검사
        if (!productCode.value.trim() ||
            !productName.value.trim()) {

            e.preventDefault();

            alert("PLEASE ENTER PRODUCT INFORMATION.");

            return;

        }

        const message =
            productGubun.value === "productSave"
            ? "ADD THIS PRODUCT?"
            : "SAVE PRODUCT CHANGES?";

        if (!confirm(message)) {

            e.preventDefault();

        }

    });


    /* =========================
       DELETE PRODUCT
    ========================= */

    document.querySelectorAll(".product-delete-btn")
        .forEach(function(button) {

        button.addEventListener("click", function(e) {

            e.stopPropagation();

            const item = button.closest(".shop-item");

            if (!item) return;

            const id = item.dataset.product;
            const name = item.dataset.productName;

            if (!confirm(
                "DELETE " + name + "?\n" +
                "THIS ACTION CANNOT BE UNDONE."
            )) {

                return;

            }

            const deleteForm = document.createElement("form");

            deleteForm.method = "post";

            deleteForm.action =
                "${pageContext.request.contextPath}/ProductServlet";

            const gubunInput = document.createElement("input");

            gubunInput.type = "hidden";
            gubunInput.name = "t_gubun";
            gubunInput.value = "productDelete";

            const idInput = document.createElement("input");

            idInput.type = "hidden";
            idInput.name = "productId";
            idInput.value = id;

            deleteForm.appendChild(gubunInput);
            deleteForm.appendChild(idInput);

            document.body.appendChild(deleteForm);

            deleteForm.submit();

        });

    });


    /* =========================
       CLOSE BUTTON
    ========================= */

    closeEditProduct.addEventListener(
        "click", closeProductPopup
    );

    cancelEditProduct.addEventListener(
        "click", closeProductPopup
    );


    /* CLICK OUTSIDE */

    overlay.addEventListener("click", function(e) {

        if (e.target === overlay) {

            closeProductPopup();

        }

    });


    /* ESC KEY */

    document.addEventListener("keydown", function(e) {

        if (e.key === "Escape" &&
            overlay.classList.contains("active")) {

            closeProductPopup();

        }

    });

});

</script>
</body>
</html>
