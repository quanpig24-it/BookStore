package Controller;

import java.io.IOException;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import model.*;
import dao.SanPhamDAO;

@WebServlet("/add-to-cart")
public class GioHangServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        HttpSession session = request.getSession();
        List<GioHangItem> gioHang = (List<GioHangItem>) session.getAttribute("gioHang");
        if (gioHang == null) gioHang = new ArrayList<>();
        String action = request.getParameter("action");    
        int maSP = request.getParameter("maSP") != null ? Integer.parseInt(request.getParameter("maSP")) : -1;
        // --- 1. XỬ LÝ HÀNH ĐỘNG: XÁC NHẬN THANH TOÁN ---
        if ("checkout".equals(action)) {
            User userObj = (User) session.getAttribute("user");
            
            if (userObj == null) {
                response.sendRedirect("dangNhap.jsp?error=login_required");
                return; 
            }       
            if (gioHang == null || gioHang.isEmpty()) {
                response.sendRedirect("gioHang.jsp?error=empty");
                return;
            }     
            try {
                // 1. Tính tổng tiền
                double tongTienDonHang = gioHang.stream().mapToDouble(GioHangItem::getThanhTien).sum();     
                // 2. Tạo đối tượng đơn hàng
                DonHang dhNew = new DonHang();
                dhNew.setUser(userObj);
                dhNew.setNgayLap(new java.sql.Date(System.currentTimeMillis()));
                dhNew.setTongTien(tongTienDonHang);
                dhNew.setTrangThai("Đang chờ xử lý");
                dhNew.setDiaChiGiaoHang(userObj.getDiaChi() != null ? userObj.getDiaChi() : "Chưa cập nhật");
                dhNew.setSoDienThoai(userObj.getSoDienThoai() != null ? userObj.getSoDienThoai() : "Chưa cập nhật");
                
                // 3. Insert đơn hàng và lấy lại mã ID tự sinh
                dao.DonHangDAO donHangDAO = new dao.DonHangDAO();
                int realMaDH = donHangDAO.insertAndReturnId(dhNew); 
                
                if (realMaDH > 0) {
                    dhNew.setMaDH(realMaDH);
                    
                    // 4. LƯU CHI TIẾT ĐƠN HÀNG 
                    dao.ChiTietDonHangDAO ctDAO = new dao.ChiTietDonHangDAO();
                    for (GioHangItem item : gioHang) {
                        ChiTietDonHang ct = new ChiTietDonHang();
                        ct.setDonHang(dhNew); 
                        ct.setSanPham(item.getSanPham());
                        ct.setSoLuong(item.getSoLuong());
                        ct.setDonGia(item.getSanPham().getGia()); 
                        
                        ctDAO.insert(ct); 
                    }
                    
                    // 5. Xử lý sau khi lưu thành công
                    session.setAttribute("thongTinDonHangVuaMua", dhNew); 
                    session.setAttribute("danhSachSanPhamVuaMua", new ArrayList<>(gioHang));
                    
                    gioHang.clear();
                    session.setAttribute("gioHang", gioHang);
                    session.setAttribute("cartCount", 0);
                    
                    response.sendRedirect("thanhToanThanhCong.jsp");
                    return;
                } else {
                    response.sendRedirect("gioHang.jsp?error=failed_to_save");
                    return;
                }
            } catch (Exception e) {
                e.printStackTrace();
                response.sendRedirect("gioHang.jsp?error=system_error");
                return;
            }
        }

        // --- 2. CÁC BIẾN LOGIC THAO TÁC GIỎ HÀNG (DÙNG ELSE IF ĐỂ BẮT CHẶT LUỒNG) ---
        boolean isGoToCartPage = true;

        if ("add".equals(action) || "buy-now".equals(action)) {
            SanPham sp = new SanPhamDAO().selectById(new SanPham(maSP, "", 0, "", "", 0, 0, "", null, null));
            if (sp != null) {
                GioHangItem temp = new GioHangItem(sp, 1);
                int idx = gioHang.indexOf(temp); 
                if (idx >= 0) gioHang.get(idx).setSoLuong(gioHang.get(idx).getSoLuong() + 1);
                else gioHang.add(temp);
            }
            isGoToCartPage = false; // Thêm từ trang chủ thì ở lại trang chủ
        } else if ("update".equals(action)) {
            int sl = Integer.parseInt(request.getParameter("soLuong"));
            gioHang.stream().filter(i -> i.getSanPham().getMaSP() == maSP).forEach(i -> i.setSoLuong(sl));
        } else if ("remove".equals(action)) {
            gioHang.removeIf(i -> i.getSanPham().getMaSP() == maSP);
        } else if ("clear".equals(action)) {
            gioHang.clear();
        }
        if ("buy-now".equals(action)) {
            isGoToCartPage = true; 
        } else {
            isGoToCartPage = false;
        }
        // Cập nhật session và badge số lượng
        session.setAttribute("gioHang", gioHang);
        session.setAttribute("cartCount", gioHang.stream().mapToInt(GioHangItem::getSoLuong).sum());

        // Điều hướng cho các thao tác thêm/sửa/xóa thông thường
        if (isGoToCartPage) {
            response.sendRedirect("gioHang.jsp");
        } else {
            response.sendRedirect("index.jsp?added=true");
        }
    }
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }
}