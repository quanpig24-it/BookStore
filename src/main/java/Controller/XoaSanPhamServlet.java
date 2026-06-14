package Controller;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import dao.SanPhamDAO;
import model.SanPham;

@WebServlet("/xoaSanPham")
public class XoaSanPhamServlet extends HttpServlet {
    
    // Sử dụng doPost để an toàn hơn cho dữ liệu
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            // 1. Lấy mã sản phẩm từ request
            String maSPStr = request.getParameter("maSP");
            if (maSPStr != null) {
                int maSP = Integer.parseInt(maSPStr);
                
                // 2. Gọi DAO để xóa
                SanPhamDAO dao = new SanPhamDAO();
                SanPham spXoa = new SanPham();
                spXoa.setMaSP(maSP);
                
                dao.delete(spXoa);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // 3. Quay trở lại trang quản lý
        response.sendRedirect("quanLySanPham.jsp");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}