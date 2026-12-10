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

public class ProductSave implements CommonExcute {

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

            ProductDao dao = ProductDao.getDao();

            // 상품 번호 자동 생성
            int productId = dao.getProductNo();

            String productCode =
                    request.getParameter("productCode");

            String productName =
                    request.getParameter("productName");

            int productPrice = Integer.parseInt(
                    request.getParameter("productPrice"));

            String productDescription =
                    request.getParameter("productDescription");

            String isFeatured =
                    request.getParameter("isFeatured");

            // 대표 상품 여부 기본값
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
                (productDescription != null &&
                 productDescription.length() > 4000) ||
                (!"Y".equals(isFeatured) &&
                 !"N".equals(isFeatured))) {

                request.setAttribute(
                    "t_msg", "INVALID PRODUCT DATA.");
                return;
            }

            // 상품 이미지 가져오기
            Part imagePart =
                    request.getPart("productImageFile");

            // 상품 등록 시 이미지 필수
            if (imagePart == null ||
                imagePart.getSize() == 0) {

                request.setAttribute(
                    "t_msg", "PLEASE SELECT AN IMAGE.");
                return;
            }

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

            // 이미지 파일 내용 확인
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

            // 이미지 파일 저장
            try (InputStream input =
                    imagePart.getInputStream()) {

                Files.copy(input, savedFile);
            }

            // DTO에 상품 정보 저장
            ProductDto dto = new ProductDto();

            dto.setProductId(productId);
            dto.setProductCode(productCode.trim());
            dto.setProductName(productName.trim());
            dto.setProductPrice(productPrice);
            dto.setProductImage(fileName);
            dto.setProductDescription(productDescription);
            dto.setIsFeatured(isFeatured);

            // DB 상품 등록
            int result = dao.saveProduct(dto);

            if (result == 1) {

                request.setAttribute(
                    "t_msg",
                    "PRODUCT ADDED SUCCESSFULLY.");

            } else {

                // DB 등록 실패 시 이미지 삭제
                Files.deleteIfExists(savedFile);

                request.setAttribute(
                    "t_msg", "PRODUCT SAVE FAILED.");
            }

        } catch (NumberFormatException e) {

            request.setAttribute(
                "t_msg", "INVALID PRODUCT PRICE.");

        } catch (Exception e) {

            e.printStackTrace();

            // 오류 발생 시 이미지 파일 정리
            if (savedFile != null) {
                try {
                    Files.deleteIfExists(savedFile);
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }

            request.setAttribute(
                "t_msg", "PRODUCT SAVE ERROR.");
        }
    }

    // 이미지 파일 형식 검사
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

        // PNG
        if (".png".equals(extension) && length >= 8) {

            byte[] png = {
                (byte) 137, 80, 78, 71, 13, 10, 26, 10
            };

            for (int i = 0; i < png.length; i++) {
                if (header[i] != png[i]) return false;
            }

            return true;
        }

        // JPG
        if (".jpg".equals(extension) && length >= 3) {

            return (header[0] & 0xff) == 0xff &&
                   (header[1] & 0xff) == 0xd8 &&
                   (header[2] & 0xff) == 0xff;
        }

        // GIF
        if (".gif".equals(extension) && length >= 6) {

            String signature = new String(
                header, 0, 6,
                java.nio.charset.StandardCharsets.US_ASCII
            );

            return "GIF87a".equals(signature) ||
                   "GIF89a".equals(signature);
        }

        // WEBP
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