package command.product;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import common.CommonExcute;
import common.CommonUtil;
import dao.ProductDao;
import dto.ProductDto;

public class ProductList implements CommonExcute {

    @Override
    public void execute(HttpServletRequest request) {

        ProductDao dao = ProductDao.getDao();

        // 전체 상품 목록 가져오기
        List<ProductDto> list = dao.getAllProducts();

        /* paging 설정 start */

        int totalCount = list.size();
        int list_setup_count = 9;
        int pageNumber_count = 3;

        String nowPage = request.getParameter("t_clickPage");

        int current_page = 1;
        int total_page = 0;

        if(nowPage != null && !nowPage.equals("")) {
            try {
                current_page = Integer.parseInt(nowPage);
            } catch(NumberFormatException e) {
                current_page = 1;
            }
        }

        total_page = totalCount / list_setup_count;

        int rest = totalCount % list_setup_count;

        if(rest != 0) total_page = total_page + 1;

        if(current_page > total_page) current_page = total_page;
        if(current_page < 1) current_page = 1;

        int start = (current_page - 1) * list_setup_count;
        int end = Math.min(start + list_setup_count, totalCount);

        list = list.subList(start, end);

        String pageDisplay = CommonUtil.getPageSetting(
                current_page, total_page, pageNumber_count);

        /* paging 설정 end */

        // JSP로 데이터 전달
        request.setAttribute("productList", list);
        request.setAttribute("pageDisplay", pageDisplay);
        request.setAttribute("totalCount", totalCount);
    }
}