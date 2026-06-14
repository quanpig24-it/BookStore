<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">
<title>Đăng ký tài khoản - BookStore</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.2.1/dist/css/bootstrap.min.css" rel="stylesheet">
<link href="https://fonts.googleapis.com/css2?family=Roboto&display=swap" rel="stylesheet">
<link rel="stylesheet" href="css/style.css">

<style>
    body { font-family: 'Roboto', sans-serif; background-color: #f8f9fa; }
    .register-container { max-width: 600px; margin: 50px auto; padding: 30px; background: #fff; border-radius: 10px; box-shadow: 0 4px 15px rgba(0,0,0,0.1); }
    .red { color: red; font-size: 0.9rem; }
    .form-label { font-weight: bold; font-size: 0.9rem; margin-top: 10px; }
    h3 { border-bottom: 2px solid #0d6efd; display: inline-block; font-size: 1.2rem; margin-top: 20px; color: #0d6efd; }
</style>
</head>
<body>

    <%
        String baoLoi = (request.getAttribute("baoLoi")) + "";
        baoLoi = (baoLoi.equals("null")) ? "": baoLoi;
        
        String tenDangNhap = (request.getAttribute("tenDangNhap")) + "";
        tenDangNhap = (tenDangNhap.equals("null")) ? "": tenDangNhap;
        
        String hoVaTen = (request.getAttribute("hoVaTen"))+ "";
        hoVaTen = (hoVaTen.equals("null")) ? "": hoVaTen;

        String email = (request.getAttribute("email"))+ "";
        email = (email.equals("null")) ? "": email;
        
    %>

    <div class="container">
        <a href="index.jsp" class="btn btn-outline-secondary position-fixed" style="top: 20px; left: 20px; z-index: 1000;">
           ← Trang chủ
        </a>

        <div class="register-container">
            <div class="text-center">
                <img class="mb-3" src="img/product/BookStore (1).png" alt="Logo" width="80">
                <h1 class="h3 mb-4 fw-normal">ĐĂNG KÝ TÀI KHOẢN</h1>
                <% if(!baoLoi.isEmpty()) { %>
                    <div class="alert alert-danger py-2" role="alert"><%= baoLoi %></div>
                <% } %>
            </div>

            <form action="do_register" method="post" onsubmit="return validateForm()">
                
                <h3><i class="bi bi-person-badge"></i> Tài khoản</h3>
                <div class="mb-3">
                    <label for="tenDangNhap" class="form-label">Tên đăng nhập <span class="red">*</span></label>
                    <input type="text" class="form-control" id="tenDangNhap" name="tenDangNhap" required value="<%= tenDangNhap%>">
                </div>
                
                <div class="row">
                    <div class="col-md-6 mb-3">
                        <label for="matKhau" class="form-label">Mật khẩu <span class="red">*</span></label>
                        <input type="password" class="form-control" id="matKhau" name="matKhau" required onkeyup="kiemTraMatKhau()">
                    </div>
                    <div class="col-md-6 mb-3">
                        <label for="matKhauNhapLai" class="form-label">Nhập lại mật khẩu <span class="red">*</span></label>
                        <input type="password" class="form-control" id="matKhauNhapLai" name="matKhauNhapLai" required onkeyup="kiemTraMatKhau()">
                        <div id="msg" class="red mt-1"></div>
                    </div>
                </div>

                <h3><i class="bi bi-info-circle"></i> Thông tin cá nhân</h3>
                <div class="mb-3">
                    <label for="hoVaTen" class="form-label">Họ và tên</label>
                    <input type="text" class="form-control" id="hoVaTen" name="hoVaTen" value="<%= hoVaTen%>">
                </div>

                <div class="row">
                    <div class="col-md-6 mb-3">
                        <label for="gioiTinh" class="form-label">Giới tính</label>
                        <select class="form-select" id="gioiTinh" name="gioiTinh">
                            <option value="">Chọn...</option>
                            <option value="Nam">Nam</option>
                            <option value="Nữ">Nữ</option>
                            <option value="Khác">Khác</option>
                        </select>
                    </div>
                    <div class="col-md-6 mb-3">
                        <label for="ngaySinh" class="form-label">Ngày sinh</label>
                        <input type="date" class="form-control" id="ngaySinh" name="ngaySinh">
                    </div>
                </div>

                <h3><i class="bi bi-geo-alt"></i> Liên hệ</h3>
                <div class="mb-3">
                    <label for="diaChi" class="form-label">Địa chỉ nhận hàng</label>
                    <input type="text" class="form-control" id="diaChi" name="diaChi" placeholder="Số nhà, tên đường...">
                </div>

                <div class="row">
                    <div class="col-md-6 mb-3">
                        <label for="soDienThoai" class="form-label">Số điện thoại</label>
                        <input type="tel" class="form-control" id="soDienThoai" name="soDienThoai"> 
                    </div>
                    <div class="col-md-6 mb-3">
                        <label for="email" class="form-label">Email</label>
                        <input type="email" class="form-control" id="email" name="email" value="<%= email%>">
                    </div>
                </div>

                <div class="mb-4 mt-3">
                    <div class="form-check">
                        <input type="checkbox" class="form-check-input" id="dongYDieuKhoan" name="dongYDieuKhoan" required>
                        <label class="form-check-label small" for="dongYDieuKhoan">Tôi đồng ý với <a href="#">điều khoản sử dụng</a></label>
                    </div>
                </div>

                <button class="w-100 btn btn-lg btn-primary shadow-sm" type="submit">ĐĂNG KÝ NGAY</button>
                
                <div class="text-center mt-3">
                    <span class="text-muted">Đã có tài khoản?</span> 
                    <a href="dangNhap.jsp" class="text-decoration-none">Đăng nhập</a>
                </div>
            </form>
        </div>
    </div>

    <script>
        function kiemTraMatKhau(){
            let mk = document.getElementById("matKhau").value;
            let nlmk = document.getElementById("matKhauNhapLai").value;
            let msg = document.getElementById("msg");
            if(mk !== nlmk){
                 msg.innerHTML = "Mật khẩu không khớp!";
                 return false;
            } else {
                 msg.innerHTML = "";
                 return true;
            }
        }

        function validateForm() {
            return kiemTraMatKhau();
        }
    </script>
</body>
</html>