package Controller;

import java.io.IOException;
import java.sql.Date;
import java.util.ArrayList;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.*;
import model.*;

@WebServlet("/themDonHang")
public class ThemDonHangServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher rd = request.getRequestDispatcher("themDonHang.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        try {
            // 1. Lấy thông tin khách hàng và thông tin giao hàng
            int maUser = Integer.parseInt(request.getParameter("maKH")); // maKH trong form tương ứng maUser
            String diaChiGiaoHang = request.getParameter("diaChiGiaoHang");
            String soDienThoai = request.getParameter("soDienThoai");
            
            User userMua = new User();
            userMua.setMaUser(maUser);

            // 2. Tạo đơn hàng với tổng tiền tạm thời là 0
            DonHang dh = new DonHang(0, userMua, new Date(System.currentTimeMillis()), 0, "Mới đặt", diaChiGiaoHang, soDienThoai);
            
            DonHangDAO dhDAO = new DonHangDAO();
            int maDH = dhDAO.insertAndReturnId(dh); 
            dh.setMaDH(maDH);

            // 3. Xử lý các món hàng
            String[] maSPs = request.getParameterValues("maSP");
            String[] soLuongs = request.getParameterValues("soLuong");

            ChiTietDonHangDAO ctdhDAO = new ChiTietDonHangDAO();
            SanPhamDAO spDAO = new SanPhamDAO();
            double tongTien = 0;

            if (maSPs != null) {
                for (int i = 0; i < maSPs.length; i++) {
                    int maSP = Integer.parseInt(maSPs[i]);
                    int soLuong = Integer.parseInt(soLuongs[i]);
                    
                    // Lấy thông tin sản phẩm để có đơn giá chính xác
                    SanPham sp = spDAO.selectById(new SanPham(maSP, "", 0, "", "", 0, 0, "", null, null));
                    double donGia = sp.getGia();

                    // Thêm chi tiết đơn hàng 
                    ChiTietDonHang ctdh = new ChiTietDonHang(0, dh, sp, soLuong, donGia);
                    ctdhDAO.insert(ctdh);

                    tongTien += donGia * soLuong;
                }
            }

            // 4. Cập nhật lại tổng tiền thực tế cho đơn hàng
            dh.setTongTien(tongTien);
            dhDAO.update(dh);

            // 5. Chuyển hướng
            response.sendRedirect("quanLyDonHang.jsp?success=true");

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Lỗi hệ thống: " + e.getMessage());
            request.getRequestDispatcher("themDonHang.jsp").forward(request, response);
        }
    }
}