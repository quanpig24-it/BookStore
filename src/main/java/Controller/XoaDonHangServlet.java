package Controller;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import dao.DonHangDAO;
import model.DonHang;

// Giữ nguyên đường link như bạn yêu cầu
@WebServlet("/xoaDonHang")
public class XoaDonHangServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Lấy mã đơn hàng từ tham số URL
        String maDHStr = request.getParameter("maDH");
        
        if (maDHStr != null) {
            try {
                int maDH = Integer.parseInt(maDHStr);
                
                // 2. Gọi DAO xử lý xóa (DAO đã bao gồm logic xóa Chi tiết đơn hàng)
                DonHangDAO dhDao = new DonHangDAO();
                DonHang dh = new DonHang();
                dh.setMaDH(maDH);
                
                dhDao.delete(dh);
                
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }

        // 3. Quay lại trang quản lý sau khi xử lý xong
        response.sendRedirect("quanLyDonHang.jsp");
    }
}