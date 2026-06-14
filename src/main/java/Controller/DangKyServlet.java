package Controller;

import java.io.IOException;
import java.sql.Date;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import dao.UserDAO;
import model.User;

@WebServlet("/dang-ky")
public class DangKyServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        // 1. Lấy dữ liệu từ form
        String tenDangNhap = request.getParameter("tenDangNhap");
        String matKhau = request.getParameter("matKhau");
        String matKhauNhapLai = request.getParameter("matKhauNhapLai");
        String hoVaTen = request.getParameter("hoVaTen");
        String gioiTinh = request.getParameter("gioiTinh");
        String ngaySinh = request.getParameter("ngaySinh");
        String diaChi = request.getParameter("diaChi");
        String soDienThoai = request.getParameter("soDienThoai");
        String email = request.getParameter("email");

        // Giữ lại dữ liệu cũ để người dùng không phải nhập lại nếu lỗi
        request.setAttribute("tenDangNhap", tenDangNhap);
        request.setAttribute("hoVaTen", hoVaTen);
        request.setAttribute("email", email);
        UserDAO userDAO = new UserDAO();
        String baoLoi = "";
        String url = "/dangKy.jsp";

        // 2. Kiểm tra logic
        if (userDAO.kiemTraTenDangNhap(tenDangNhap)) {
            baoLoi += "Tên đăng nhập đã tồn tại! ";
        }
        if (!matKhau.equals(matKhauNhapLai)) {
            baoLoi += "Mật khẩu nhập lại không khớp! ";
        }

        // 3. Xử lý kết quả
        if (baoLoi.length() > 0) {
            request.setAttribute("baoLoi", baoLoi);
        } else {
            User u = new User(0, tenDangNhap, matKhau, hoVaTen, gioiTinh, diaChi, 
                              Date.valueOf(ngaySinh), soDienThoai, email, "user", 1);
            
            if (userDAO.insert(u) > 0) {
                url = "/dangNhap.jsp?success=1";
            } else {
                request.setAttribute("baoLoi", "Đã xảy ra lỗi khi đăng ký, vui lòng thử lại!");
            }
        }

        request.getRequestDispatcher(url).forward(request, response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doPost(request, response);
    }
}