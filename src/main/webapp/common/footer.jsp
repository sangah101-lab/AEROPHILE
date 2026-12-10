<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!-- =========================
     AEROPHILE FOOTER
========================= -->

<footer class="footer">

    <div class="footer-top">

        <!-- BRAND -->
        <div class="footer-brand">
            <strong>AEROPHILE</strong>
            <p>A little piece of tomorrow, today.</p>
        </div>

        <!-- FOOTER MENU -->
        <div class="footer-links">

            <!-- SHOP -->
            <div>
                <h3>SHOP</h3>
                <a href="${pageContext.request.contextPath}/ProductServlet">
    				All Products
				</a>
            </div>

            <!-- CUSTOMER SERVICE -->
            <div>
                <h3>CUSTOMER SERVICE</h3>
                <a href="NoticeServlet">Notice</a>
                <a href="QnaServlet">Q&A</a>
                <a href="FaqServlet">FAQ</a>
            </div>

            <!-- CONTACT -->
            <div>
                <h3>CONTACT</h3>
                	<p class="contact-email">aerophile.shop@gmail.com</p>
            </div>

        </div>

    </div>

    <!-- COPYRIGHT -->
    <div class="footer-bottom">
        © 2026 AEROPHILE. ALL RIGHTS RESERVED.
    </div>

</footer>