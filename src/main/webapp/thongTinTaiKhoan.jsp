<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="model.User" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">
<title>Thay đổi thông tin tài khoản - BookStore</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.2.1/dist/css/bootstrap.min.css" rel="stylesheet">
<link href="https://fonts.googleapis.com/css2?family=Roboto&display=swap" rel="stylesheet">
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

<style>
    body { font-family: 'Roboto', sans-serif; background-color: #f8f9fa; }
    .profile-container { max-width: 600px; margin: 50px auto; padding: 30px; background: #fff; border-radius: 10px; box-shadow: 0 4px 15px rgba(0,0,0,0.1); }
    .red { color: red; font-size: 0.9rem; }
    .form-label { font-weight: bold; font-size: 0.9rem; margin-top: 10px; }
    h3 { border-bottom: 2px solid #198754; display: inline-block; font-size: 1.2rem; margin-top: 20px; color: #198754; }
</style>
</head>
<body>

    <%
        // 1. Kiểm tra quyền truy cập
        User u = (User) session.getAttribute("user");
        if (u == null) {
            response.sendRedirect("dangNhap.jsp");
            return;
        }

        // 2. Nhận các thông báo phản hồi 
        String baoLoi = (request.getAttribute("baoLoi")) + "";
        baoLoi = (baoLoi.equals("null")) ? "" : baoLoi;
        
        String baoThanhCong = (request.getAttribute("baoThanhCong")) + "";
        baoThanhCong = (baoThanhCong.equals("null")) ? "" : baoThanhCong;
        
        // 3. Chuẩn bị dữ liệu để đổ lên Form
        String gioiTinh = u.getGioiTinh() != null ? u.getGioiTinh() : "";
        String ngaySinh = u.getNgaySinh() != null ? u.getNgaySinh().toString() : "";
        
        String diaChi = "";
        try { diaChi = u.getDiaChi(); } catch(Exception e) { }
        if(diaChi == null || diaChi.isEmpty()) {
            try { diaChi = u.getDiaChi(); } catch(Exception e) { }
        }
        if(diaChi == null) diaChi = "";
    %>

    <div class="container">
        <a href="index.jsp" class="btn btn-outline-secondary position-fixed" style="top: 20px; left: 20px; z-index: 1000;">
           ← Trang chủ
        </a>

        <div class="profile-container">
            <div class="text-center">
                <h1 class="h3 mb-2 fw-bold text-success text-uppercase">CẬP NHẬT THÔNG TIN TÀI KHOẢN</h1>
                <p class="text-muted small">Thay đổi thông tin liên hệ và cá nhân của bạn</p>
                
                <% if(!baoLoi.isEmpty()) { %>
                    <div class="alert alert-danger py-2" role="alert">❌ <%= baoLoi %></div>
                <% } %>
                <% if(!baoThanhCong.isEmpty()) { %>
                    <div class="alert alert-success py-2" role="alert">✅ <%= baoThanhCong %></div>
                <% } %>
            </div>

            <form action="suaThongTin" method="post">
                
                <h3><i class="bi bi-person-lock"></i> Tài khoản hệ thống</h3>
                <div class="mb-3">
                    <label class="form-label text-muted">Tên đăng nhập (Không thể thay đổi)</label>
                    <input type="text" class="form-control bg-light" value="<%= u.getTenDangNhap() %>" readonly disabled>
                </div>

                <h3><i class="bi bi-info-circle"></i> Thông tin cá nhân</h3>
                <div class="mb-3">
                    <label for="hoVaTen" class="form-label">Họ và tên <span class="red">*</span></label>
                    <input type="text" class="form-control" id="hoVaTen" name="hoVaTen" required value="<%= u.getHoVaTen() != null ? u.getHoVaTen() : "" %>">
                </div>

                <div class="row">
                    <div class="col-md-6 mb-3">
                        <label for="gioiTinh" class="form-label">Giới tính</label>
                        <select class="form-select" id="gioiTinh" name="gioiTinh">
                            <option value="" <%= gioiTinh.isEmpty() ? "selected" : "" %>>Chọn...</option>
                            <option value="Nam" <%= "Nam".equalsIgnoreCase(gioiTinh) ? "selected" : "" %>>Nam</option>
                            <option value="Nữ" <%= "Nữ".equalsIgnoreCase(gioiTinh) ? "selected" : "" %>>Nữ</option>
                            <option value="Khác" <%= "Khác".equalsIgnoreCase(gioiTinh) ? "selected" : "" %>>Khác</option>
                        </select>
                    </div>
                    <div class="col-md-6 mb-3">
                        <label for="ngaySinh" class="form-label">Ngày sinh</label>
                        <input type="date" class="form-control" id="ngaySinh" name="ngaySinh" value="<%= ngaySinh %>">
                    </div>
                </div>

                <h3><i class="bi bi-geo-alt"></i> Thông tin liên hệ</h3>
                <div class="mb-3">
                    <label for="diaChi" class="form-label">Địa chỉ nhận hàng</label>
                    <input type="text" class="form-control" id="diaChi" name="diaChi" placeholder="Số nhà, tên đường..." value="<%= diaChi %>">
                </div>

                <div class="row">
                    <div class="col-md-6 mb-3">
                        <label for="soDienThoai" class="form-label">Số điện thoại</label>
                        <input type="tel" class="form-control" id="soDienThoai" name="soDienThoai" value="<%= u.getSoDienThoai() != null ? u.getSoDienThoai() : "" %>"> 
                    </div>
                    <div class="col-md-6 mb-3">
                        <label for="email" class="form-label">Email <span class="red">*</span></label>
                        <input type="email" class="form-control" id="email" name="email" required value="<%= u.getEmail() != null ? u.getEmail() : "" %>">
                    </div>
                </div>

                <button class="w-100 btn btn-lg btn-success shadow-sm mt-4 fw-bold" type="submit">💾 LƯU THAY ĐỔI</button>
            </form>
        </div>
    </div>

</body>
</html>