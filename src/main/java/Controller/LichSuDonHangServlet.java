package Controller;

import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import dao.DonHangDAO;
import model.DonHang;
import model.User;

@WebServlet("/lichSuDonHang")
public class LichSuDonHangServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User userLogged = (User) session.getAttribute("user");

        // 1. Kiểm tra an toàn bảo mật: Nếu chưa đăng nhập, đá về trang đăng nhập ngay
        if (userLogged == null) {
            response.sendRedirect("dangNhap.jsp");
            return;
        }

        // 2. Gọi DonHangDAO sử dụng hàm selectByUser 
        DonHangDAO donHangDAO = new DonHangDAO();
        ArrayList<DonHang> dsDonHang = donHangDAO.selectByUser(userLogged.getMaUser());

        // 3. Đẩy danh sách đơn hàng vào request attribute 
        request.setAttribute("dsDonHang", dsDonHang);

        // 4. Chuyển tiếp luồng xử lý sang file giao diện hiển thị
        request.getRequestDispatcher("/lichSuDonHang.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}