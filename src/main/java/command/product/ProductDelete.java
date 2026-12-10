package command.product;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExcute;
import dao.ProductDao;

public class ProductDelete implements CommonExcute {

    @Override
    public void execute(HttpServletRequest request) {

        request.setAttribute("t_url", "ProductServlet");

        HttpSession session = request.getSession(false);

        // 관리자 권한 확인
        if (session == null ||
            !"admin".equals(session.getAttribute("sessionID"))) {

            request.setAttribute(
                "t_msg", "ADMIN ACCESS ONLY.");
            return;
        }

        try {

            // 삭제할 상품 번호
            int productId = Integer.parseInt(
                    request.getParameter("productId"));

            // 상품 번호 검사
            if (productId < 1 || productId > 99) {

                request.setAttribute(
                    "t_msg", "INVALID PRODUCT ID.");
                return;
            }

            // 상품 삭제
            ProductDao dao = ProductDao.getDao();

            int result = dao.deleteProduct(productId);

            if (result == 1) {

                request.setAttribute(
                    "t_msg", "PRODUCT DELETED SUCCESSFULLY.");

            } else {

                request.setAttribute(
                    "t_msg", "PRODUCT DELETE FAILED.");
            }

        } catch (Exception e) {

            e.printStackTrace();

            request.setAttribute(
                "t_msg", "PRODUCT DELETE ERROR.");
        }
    }
}