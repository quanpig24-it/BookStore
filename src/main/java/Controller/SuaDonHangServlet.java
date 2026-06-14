package Controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import dao.*;
import model.*;

@WebServlet("/suaDonHang")
public class SuaDonHangServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            int maDH = Integer.parseInt(request.getParameter("maDH"));
            User user = new User(); user.setMaUser(Integer.parseInt(request.getParameter("maKH")));
            String trangThai = request.getParameter("trangThai"), diaChi = request.getParameter("diaChiGiaoHang"), sdt = request.getParameter("soDienThoai");
            String[] maSPs = request.getParameterValues("maSP"), soLuongs = request.getParameterValues("soLuong");

            DonHangDAO dhDAO = new DonHangDAO(); ChiTietDonHangDAO ctDAO = new ChiTietDonHangDAO(); SanPhamDAO spDAO = new SanPhamDAO();
            DonHang dh = new DonHang(maDH, user, java.sql.Date.valueOf(request.getParameter("ngayLap")), 0, trangThai, diaChi, sdt);

            // 1️ Xóa chi tiết cũ (Dùng hàm xóa theo mã đơn hàng đã viết trong DAO)
            ctDAO.selectByMaDH(maDH).forEach(ct -> ctDAO.delete(ct));

            // 2️ Thêm mới và tính tiền
            double tongTien = 0;
            if (maSPs != null) {
                for (int i = 0; i < maSPs.length; i++) {
                    SanPham sp = spDAO.selectById(new SanPham(Integer.parseInt(maSPs[i]), "", 0, "", "", 0, 0, "", null, null));
                    int sl = Integer.parseInt(soLuongs[i]);
                    ctDAO.insert(new ChiTietDonHang(0, dh, sp, sl, sp.getGia()));
                    tongTien += sp.getGia() * sl;
                }
            }

            // 3️ Cập nhật tổng tiền và đẩy lên DB
            dh.setTongTien(tongTien); dhDAO.update(dh);
            response.sendRedirect("quanLyDonHang.jsp");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("suaDonHang.jsp?error=1");
        }
    }
}