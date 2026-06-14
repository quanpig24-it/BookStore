package Controller;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import dao.UserDAO;
import model.User;

@WebServlet("/dang-nhap")
public class DangNhapServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/dangNhap.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String tenDangNhap = request.getParameter("tenDangNhap");
        String matKhau = request.getParameter("matKhau");
        
        // Đọc tham số 'from' để biết người dùng có phải đến từ luồng thanh toán giỏ hàng không
        String from = request.getParameter("from");

        // Gọi UserDAO
        UserDAO userDAO = new UserDAO();
        User user = userDAO.selectByUsernameAndPassword(tenDangNhap, matKhau);

        if (user != null) {
            if (user.getTrangThai() == 0) {
                request.setAttribute("baoLoi", "Tài khoản của bạn đã bị khóa!");
                request.getRequestDispatcher("/dangNhap.jsp").forward(request, response);
                return;
            }
            HttpSession session = request.getSession();
            session.setAttribute("user", user); 

            // PHÂN QUYỀN VÀ ĐIỀU HƯỚNG
            if ("admin".equalsIgnoreCase(user.getVaiTro())) {
                response.sendRedirect("admin.jsp");
            } else if ("gioHang".equals(from)) {
                // Đăng nhập xong, đẩy thẳng về trang giao diện giỏ hàng
                response.sendRedirect("gioHang.jsp");
            } else {
                response.sendRedirect("index.jsp");
            }
        } else {
            request.setAttribute("baoLoi", "Tên đăng nhập hoặc mật khẩu không đúng");
            request.getRequestDispatcher("/dangNhap.jsp").forward(request, response);
        }
    }
}