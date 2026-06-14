package Controller;

import java.io.IOException;
import java.sql.Date;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import dao.UserDAO;
import model.User;

@WebServlet("/suaThongTin")
public class SuaThongTinServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession();
        User userLogged = (User) session.getAttribute("user");

        // Kiểm tra nếu phiên đăng nhập bị hết hạn
        if (userLogged == null) {
            response.sendRedirect("dangNhap.jsp");
            return;
        }

        // 1. Đọc các dữ liệu thay đổi từ Form gửi lên
        String hoVaTen = request.getParameter("hoVaTen");
        String gioiTinh = request.getParameter("gioiTinh");
        String ngaySinhStr = request.getParameter("ngaySinh");
        String diaChi = request.getParameter("diaChi");
        String soDienThoai = request.getParameter("soDienThoai");
        String email = request.getParameter("email");

        // Ép kiểu chuỗi ngày sang date
        Date ngaySinh = null;
        if (ngaySinhStr != null && !ngaySinhStr.isEmpty()) {
            try {
                ngaySinh = Date.valueOf(ngaySinhStr);
            } catch (Exception e) {
                System.out.println("Lỗi chuyển đổi ngày sinh: " + e.getMessage());
            }
        }

        // 2. Gán các giá trị mới vào đối tượng user hiện tại
        userLogged.setHoVaTen(hoVaTen);
        userLogged.setGioiTinh(gioiTinh);
        userLogged.setNgaySinh(ngaySinh);
        userLogged.setSoDienThoai(soDienThoai);
        userLogged.setEmail(email);
        
        try { userLogged.setDiaChi(diaChi); } catch (Exception e) { }


        // 3. Gọi UserDAO thực hiện cập nhật xuống bảng NguoiDung
        UserDAO userDAO = new UserDAO();
        int result = userDAO.update(userLogged); 

        if (result > 0) {
            session.setAttribute("user", userLogged);
            request.setAttribute("baoThanhCong", "Cập nhật thông tin tài khoản thành công!");
        } else {
            request.setAttribute("baoLoi", "Lỗi hệ thống: Không thể cập nhật dữ liệu vào cơ sở dữ liệu!");
        }

        request.getRequestDispatcher("/thongTinTaiKhoan.jsp").forward(request, response);
    }
}