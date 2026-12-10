
package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import command.product.ProductDelete;
import command.product.ProductList;
import command.product.ProductSave;
import command.product.ProductUpdate;
import common.CommonExcute;

@WebServlet("/ProductServlet")
@MultipartConfig(
	    fileSizeThreshold = 1024 * 1024,
	    maxFileSize = 5 * 1024 * 1024,
	    maxRequestSize = 6 * 1024 * 1024
	)
public class ProductServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    public ProductServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("utf-8");

        String gubun = request.getParameter("t_gubun");

        if (gubun == null) {
            gubun = "productList";
        }


        // 업로드된 상품 이미지 표시
        if (gubun.equals("image")) {

            String fileName = request.getParameter("name");

            // 허용된 이미지 파일명만 사용
            if (fileName == null ||
                !fileName.matches(
                    "upload_[a-f0-9-]{36}\\.(png|jpg|jpeg|gif|webp)")) {

                response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST);
                return;
            }

            Path uploadDir = Paths.get(
                System.getProperty("user.home"),
                "AEROPHILE",
                "uploads"
            );

            Path imagePath = uploadDir.resolve(fileName);

            if (!Files.isRegularFile(imagePath)) {
                response.sendError(
                    HttpServletResponse.SC_NOT_FOUND);
                return;
            }

            String extension = fileName.substring(
                fileName.lastIndexOf('.') + 1);

            if ("jpg".equals(extension)) {
                extension = "jpeg";
            }

            response.setContentType("image/" + extension);
            response.setHeader(
                "X-Content-Type-Options", "nosniff");

            response.setContentLengthLong(Files.size(imagePath));

            Files.copy(
                imagePath,
                response.getOutputStream()
            );

            return;
        }

        
        String viewPage = "";

     // 상품 목록
     if (gubun == null || gubun.trim().isEmpty()
             || gubun.equals("productList")) {

         CommonExcute product = new ProductList();
         product.execute(request);

         viewPage = "product.jsp";

     // 상품 등록, 수정, 삭제
     } else if (gubun.equals("productSave")
             || gubun.equals("productUpdate")
             || gubun.equals("productDelete")) {

         // POST 요청만 허용
         if (!"POST".equals(request.getMethod())) {

             response.sendError(
                 HttpServletResponse.SC_METHOD_NOT_ALLOWED);
             return;
         }

         // 관리자 권한 확인
         if (request.getSession(false) == null ||
             !"admin".equals(request.getSession(false)
                     .getAttribute("sessionID"))) {

             response.sendError(
                 HttpServletResponse.SC_FORBIDDEN);
             return;
         }

         CommonExcute product = null;

         // 상품 등록
         if (gubun.equals("productSave")) {

             product = new ProductSave();

         // 상품 수정
         } else if (gubun.equals("productUpdate")) {

             product = new ProductUpdate();

         // 상품 삭제
         } else if (gubun.equals("productDelete")) {

             product = new ProductDelete();
         }

         product.execute(request);

         viewPage = "common_alert.jsp";

     } else {

         response.sendError(
             HttpServletResponse.SC_BAD_REQUEST);
         return;
     }

     RequestDispatcher rd =
             request.getRequestDispatcher(viewPage);

     rd.forward(request, response);
    }

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);
    }
}
