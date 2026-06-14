package Controller;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import dao.SanPhamDAO;
import model.*;

@WebServlet("/suaSanPham")
public class SuaSanPhamServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        try {
            // 1. Lấy các thông tin từ request
            int maSP = Integer.parseInt(request.getParameter("maSP"));
            String tenSP = request.getParameter("tenSP");
            double gia = Double.parseDouble(request.getParameter("gia"));
            String anh = request.getParameter("anh");
            String moTa = request.getParameter("moTa");
            
            // 2. Lấy các thông tin mới (Số lượng, Năm XB, Nhà XB)
            int soLuong = Integer.parseInt(request.getParameter("soLuong"));
            int namXuatBan = Integer.parseInt(request.getParameter("namXuatBan"));
            String nhaXuatBan = request.getParameter("nhaXuatBan");
            
            // Lấy mã Thể loại và Tác giả
            int maTL = Integer.parseInt(request.getParameter("maTL"));
            int maTG = Integer.parseInt(request.getParameter("maTG"));

            // 3. Khởi tạo đối tượng SanPham (Khớp với Constructor 10 tham số)
            // Cấu trúc: maSP, tenSP, gia, anh, moTa, soLuong, namXB, nhaXB, theLoai, tacGia
            SanPham sp = new SanPham(maSP, tenSP, gia, anh, moTa, soLuong, namXuatBan, nhaXuatBan, new TheLoai(maTL, ""), new TacGia(maTG, "", null, "", "")); // Truyền thêm ảnh tác giả rỗng);

            // 4. Gọi DAO để cập nhật
            SanPhamDAO spDAO = new SanPhamDAO();
            spDAO.update(sp);

            // 5. Thành công -> Quay lại trang quản lý
            response.sendRedirect("quanLySanPham.jsp?updateSuccess=true");

        } catch (Exception e) {
            e.printStackTrace();
            // Nếu lỗi -> Quay lại kèm thông báo lỗi
            response.sendRedirect("quanLySanPham.jsp?updateError=true");
        }
    }
}