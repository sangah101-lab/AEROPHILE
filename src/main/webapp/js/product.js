
document.addEventListener("DOMContentLoaded", function () {

	// =========================
	// PRODUCT DATA
	// =========================

	const products = [];

	document.querySelectorAll(
	    ".product-item[data-product], .shop-item[data-product]"
	).forEach(function(item) {

	    const image = item.querySelector(".window-image img")
	        || item.querySelector("img");

	    const product = {

	        id: Number(item.dataset.product),

	        name: item.dataset.name,

	        code: item.dataset.code,

	        price: Number(item.dataset.price),

	        image: image ? image.src : "",

	        description: item.dataset.description || ""

	    };

	    products.push(product);

	});
	
    function formatYen(price) {
        return "¥ " + price.toLocaleString("ja-JP");
    }

    // =========================
    // PRODUCT DETAIL
    // =========================

    let selectedProduct = null;
    let detailQuantity = 1;

    const detailImage =
        document.getElementById("detailProductImage");
    const detailCode =
        document.getElementById("detailProductCode");
    const detailName =
        document.getElementById("detailProductName");
    const detailPrice =
        document.getElementById("detailProductPrice");
    const detailDescription =
        document.getElementById("detailProductDescription");
    const detailQty =
        document.getElementById("detailQty");
    const detailTotal =
        document.getElementById("detailTotal");

    function updateDetailTotal() {
        if (!selectedProduct) return;

        if (detailQty) {
            detailQty.textContent = detailQuantity;
        }

        if (detailTotal) {
            detailTotal.textContent =
                formatYen(selectedProduct.price * detailQuantity);
        }
    }

    function openProductDetail(product) {
        selectedProduct = product;
        detailQuantity = 1;

        if (detailImage) {
            detailImage.src = product.image;
            detailImage.alt = product.name;
        }

        if (detailCode) detailCode.textContent = product.code;
        if (detailName) detailName.textContent = product.name;

        if (detailPrice) {
            detailPrice.textContent = formatYen(product.price);
        }

        if (detailDescription) {
            detailDescription.textContent = product.description;
        }

        updateDetailTotal();

        window.AeroPopup.open("productDetailOverlay");
    }

    // 상품 클릭 시 상세보기
	document.querySelectorAll(
	    ".product-item[data-product], .shop-item[data-product]"
	).forEach(function (item) {

        item.setAttribute("tabindex", "0");
        item.setAttribute("role", "button");

        function openDetail() {
            const productId = Number(item.dataset.product);

            const product = products.find(function (p) {
                return p.id === productId;
            });

            if (product) {
                openProductDetail(product);
            }
        }

        item.addEventListener("click", openDetail);

        item.addEventListener("keydown", function (e) {
            if (e.key === "Enter" || e.key === " ") {
                e.preventDefault();
                openDetail();
            }
        });
    });

    // 상세보기 수량 감소
    const detailMinusQty =
        document.getElementById("detailMinusQty");

    if (detailMinusQty) {
        detailMinusQty.addEventListener("click", function () {
            if (detailQuantity > 1) {
                detailQuantity--;
                updateDetailTotal();
            }
        });
    }

    // 상세보기 수량 증가
    const detailPlusQty =
        document.getElementById("detailPlusQty");

    if (detailPlusQty) {
        detailPlusQty.addEventListener("click", function () {
            detailQuantity++;
            updateDetailTotal();
        });
    }

	// =========================
	// ADD TO CART
	// =========================

	const addToCartBtn =
	    document.getElementById("addToCartBtn");

	if (addToCartBtn) {

	    addToCartBtn.addEventListener("click", function () {

	        if (!selectedProduct) return;

	        window.AeroCart.addProduct(

	            selectedProduct.id,

	            detailQuantity

	        );

	    });

	}

    // =========================
    // PRODUCT SEARCH
    // =========================

    const searchForm =
        document.getElementById("searchForm");
    const searchInput =
        document.getElementById("searchInput");
    const searchResults =
        document.getElementById("searchResults");

    if (searchForm && searchInput && searchResults) {

        searchForm.addEventListener("submit", function (e) {
            e.preventDefault();

            const keyword =
                searchInput.value.trim().toLowerCase();

            searchResults.innerHTML = "";

            if (!keyword) {
                showSearchMessage("Please enter a keyword.");
                return;
            }

            const matched = products.filter(function (product) {
                return product.name.toLowerCase().includes(keyword) ||
                       product.code.toLowerCase().includes(keyword);
            });

            if (matched.length === 0) {
                showSearchMessage("No products found.");
                return;
            }

            matched.forEach(function (product) {

                const item = document.createElement("div");
                item.className = "search-result-item";
                item.setAttribute("role", "button");
                item.setAttribute("tabindex", "0");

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

                function selectResult() {
                    openProductDetail(product);
                }

                item.addEventListener("click", selectResult);

                item.addEventListener("keydown", function (e) {
                    if (e.key === "Enter" || e.key === " ") {
                        e.preventDefault();
                        selectResult();
                    }
                });

                searchResults.appendChild(item);
            });
        });
    }

    function showSearchMessage(message) {
        if (!searchResults) return;

        const p = document.createElement("p");
        p.className = "search-placeholder";
        p.textContent = message;

        searchResults.appendChild(p);
    }

	// =========================
	// ADMIN PRODUCT IMAGE PREVIEW
	// =========================

	const editProductImageFile =
	    document.getElementById("editProductImageFile");

	const editProductPreview =
	    document.getElementById("editProductPreview");

	if (editProductImageFile && editProductPreview) {

	    editProductImageFile.addEventListener("change", function () {

	        const file = this.files[0];

	        if (!file) return;
			document.getElementById("editFileName").textContent = file.name;
	        const allowedTypes = [
	            "image/png",
	            "image/jpeg",
	            "image/gif",
	            "image/webp"
	        ];

	        if (!allowedTypes.includes(file.type)) {
	            alert("PLEASE SELECT AN IMAGE FILE.");
	            this.value = "";
	            return;
	        }

	        if (file.size > 5 * 1024 * 1024) {
	            alert("IMAGE MUST BE UNDER 5MB.");
	            this.value = "";
	            return;
	        }

	        const reader = new FileReader();

	        reader.onload = function (e) {
	            editProductPreview.src = e.target.result;
	        };

	        reader.readAsDataURL(file);

	    });
	}
});
