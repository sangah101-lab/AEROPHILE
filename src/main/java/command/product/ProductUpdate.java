
package command.product;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;

import common.CommonExcute;
import dao.ProductDao;
import dto.ProductDto;

public class ProductUpdate implements CommonExcute {

    @Override
    public void execute(HttpServletRequest request) {

        request.setAttribute("t_url", "ProductServlet");

        HttpSession session = request.getSession(false);

        // 관리자 권한 확인
        if (session == null ||
            !"admin".equals(session.getAttribute("sessionID"))) {

            request.setAttribute("t_msg", "ADMIN ACCESS ONLY.");
            return;
        }

        Path savedFile = null;

        try {

        	int productId = Integer.parseInt(
        	        request.getParameter("productId"));

        	String productCode =
        	        request.getParameter("productCode");

        	String productName =
        	        request.getParameter("productName");

        	int productPrice = Integer.parseInt(
        	        request.getParameter("productPrice"));

        	String productImage =
        	        request.getParameter("productImage");

        	String productDescription =
        	        request.getParameter("productDescription");

        	String isFeatured =
        	        request.getParameter("isFeatured");

        	if (isFeatured == null) {
        	    isFeatured = "N";
        	}

        	// 입력값 검사
        	if (productId < 1 || productId > 99 ||
        	    productCode == null ||
        	    productCode.trim().isEmpty() ||
        	    productCode.length() > 30 ||
        	    productName == null ||
        	    productName.trim().isEmpty() ||
        	    productName.length() > 100 ||
        	    productPrice < 0 ||
        	    productPrice > 999999999 ||
        	    productImage == null ||
        	    !productImage.matches(
        	        "[a-zA-Z0-9_-]+\\.(png|jpg|jpeg|gif|webp)") ||
        	    (productDescription != null &&
        	     productDescription.length() > 4000) ||
        	    (!"Y".equals(isFeatured) &&
        	     !"N".equals(isFeatured))) {

        	    request.setAttribute(
        	        "t_msg", "INVALID PRODUCT DATA.");
        	    return;
        	}

            // 새 이미지 파일 가져오기
            Part imagePart =
                    request.getPart("productImageFile");

            if (imagePart != null && imagePart.getSize() > 0) {

                // 파일 크기 확인
                if (imagePart.getSize() > 5 * 1024 * 1024) {
                    request.setAttribute(
                        "t_msg", "IMAGE MUST BE UNDER 5MB.");
                    return;
                }

                // 이미지 형식 확인
                String contentType = imagePart.getContentType();
                String extension;

                if ("image/png".equals(contentType)) {
                    extension = ".png";

                } else if ("image/jpeg".equals(contentType)) {
                    extension = ".jpg";

                } else if ("image/gif".equals(contentType)) {
                    extension = ".gif";

                } else if ("image/webp".equals(contentType)) {
                    extension = ".webp";

                } else {
                    request.setAttribute(
                        "t_msg", "INVALID IMAGE TYPE.");
                    return;
                }

                // 실제 이미지 파일인지 확인
                if (!isValidImage(imagePart, extension)) {
                    request.setAttribute(
                        "t_msg", "INVALID IMAGE FILE.");
                    return;
                }

                // 이미지 저장 폴더
                Path uploadDir = Paths.get(
                    System.getProperty("user.home"),
                    "AEROPHILE",
                    "uploads"
                );

                Files.createDirectories(uploadDir);

                // 중복되지 않는 파일명 생성
                String fileName =
                    "upload_" + UUID.randomUUID().toString()
                    + extension;

                savedFile = uploadDir.resolve(fileName);

                // 실제 파일 저장
                try (InputStream input =
                        imagePart.getInputStream()) {

                    Files.copy(input, savedFile);
                }

                // DB에 저장할 파일명 변경
                productImage = fileName;
            }

         // DTO
            ProductDto dto = new ProductDto();

            dto.setProductId(productId);
            dto.setProductCode(productCode.trim());
            dto.setProductName(productName.trim());
            dto.setProductPrice(productPrice);
            dto.setProductImage(productImage);
            dto.setProductDescription(productDescription);
            dto.setIsFeatured(isFeatured);
            
            // DAO
            ProductDao dao = ProductDao.getDao();

            int result = dao.updateProduct(dto);

            if (result == 1) {

                request.setAttribute(
                    "t_msg",
                    "PRODUCT UPDATED SUCCESSFULLY.");

            } else {

                // DB 수정 실패 시 새 파일 삭제
                if (savedFile != null) {
                    Files.deleteIfExists(savedFile);
                }

                request.setAttribute(
                    "t_msg", "PRODUCT UPDATE FAILED.");
            }

        } catch (NumberFormatException e) {

            request.setAttribute(
                "t_msg", "INVALID PRODUCT NUMBER.");

        } catch (Exception e) {

            e.printStackTrace();

            // 오류 발생 시 업로드 파일 정리
            if (savedFile != null) {
                try {
                    Files.deleteIfExists(savedFile);
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }

            request.setAttribute(
                "t_msg", "PRODUCT UPDATE ERROR.");
        }
    }

    // 파일 내용의 이미지 형식 검사
    private boolean isValidImage(Part part, String extension)
            throws IOException {

        byte[] header = new byte[12];
        int length = 0;

        try (InputStream input = part.getInputStream()) {

            while (length < header.length) {
                int count = input.read(
                    header, length, header.length - length);

                if (count == -1) break;

                length += count;
            }
        }

        if (".png".equals(extension) && length >= 8) {
            byte[] png = {
                (byte) 137, 80, 78, 71, 13, 10, 26, 10
            };

            for (int i = 0; i < png.length; i++) {
                if (header[i] != png[i]) return false;
            }
            return true;
        }

        if (".jpg".equals(extension) && length >= 3) {
            return (header[0] & 0xff) == 0xff &&
                   (header[1] & 0xff) == 0xd8 &&
                   (header[2] & 0xff) == 0xff;
        }

        if (".gif".equals(extension) && length >= 6) {
            String signature = new String(
                header, 0, 6,
                java.nio.charset.StandardCharsets.US_ASCII
            );

            return "GIF87a".equals(signature) ||
                   "GIF89a".equals(signature);
        }

        if (".webp".equals(extension) && length >= 12) {
            String riff = new String(
                header, 0, 4,
                java.nio.charset.StandardCharsets.US_ASCII
            );

            String webp = new String(
                header, 8, 4,
                java.nio.charset.StandardCharsets.US_ASCII
            );

            return "RIFF".equals(riff) &&
                   "WEBP".equals(webp);
        }

        return false;
    }
}
