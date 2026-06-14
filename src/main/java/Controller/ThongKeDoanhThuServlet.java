package Controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.DonHangDAO;
import model.DonHang;

/**
 * Servlet implementation class ThongKeDoanhThu
 */
@WebServlet("/thongKeDoanhThu")
public class ThongKeDoanhThuServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        // 1. Đọc dữ liệu từ request gửi lên
        String view = request.getParameter("view");
        String startDate = request.getParameter("startDate");
        String endDate = request.getParameter("endDate");

        if (view == null) view = "all"; 
        String title = "Toàn bộ doanh thu";

        // 2. Phân loại logic xử lý tiêu đề và loại tìm kiếm
        if (startDate != null && endDate != null && !startDate.trim().isEmpty() && !endDate.trim().isEmpty()) {
            view = "custom"; // Kích hoạt trạng thái tìm kiếm khoảng thời gian tự chọn
            title = "Doanh thu từ " + startDate + " đến " + endDate;
        } else {
            if(view.equals("day")) title = "Doanh thu hôm nay";
            else if(view.equals("week")) title = "Doanh thu tuần này";
            else if(view.equals("month")) title = "Doanh thu tháng này";
            else if(view.equals("year")) title = "Doanh thu năm " + Calendar.getInstance().get(Calendar.YEAR);
        }

        // 3. Gọi DAO xử lý dữ liệu
        DonHangDAO dao = new DonHangDAO();
        double doanhThu = dao.getDoanhThuTheoKy(view, startDate, endDate);
        ArrayList<DonHang> danhSachDonHang = dao.selectTheoKy(view, startDate, endDate);
        System.out.println("Servlet Debug: So luong don hang = " + (danhSachDonHang != null ? danhSachDonHang.size() : "NULL"));
        // 4. Đóng gói dữ liệu (Set Attribute) để chuyển tiếp sang trang hiển thị JSP
        request.setAttribute("view", view);
        request.setAttribute("title", title);
        request.setAttribute("doanhThu", doanhThu);
        request.setAttribute("danhSachDonHang", danhSachDonHang);
        request.setAttribute("startDate", startDate);
        request.setAttribute("endDate", endDate);

        // 5. Chuyển hướng nội bộ (Forward) sang file thongKe.jsp
        request.getRequestDispatcher("doanhThu.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
}
