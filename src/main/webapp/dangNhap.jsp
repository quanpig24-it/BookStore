<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">
<title>Đăng nhập - BookStore</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.2.1/dist/css/bootstrap.min.css" rel="stylesheet">
<link href="https://fonts.googleapis.com/css2?family=Roboto&display=swap" rel="stylesheet">

<%
    // Lấy context path đ
    String url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort()
            + request.getContextPath();
    
    // Đọc tham số 'from' xem người dùng đến từ đâu 
    String fromPage = request.getParameter("from");
    if(fromPage == null) fromPage = "";
%>
<link href="<%=url%>/css/style.css" rel="stylesheet">
<link href="<%=url%>/css/sign_in.css" rel="stylesheet">

<style>
    .error-msg { color: #dc3545; font-size: 0.9rem; margin-bottom: 15px; display: block; }
    body { font-family: 'Roboto', sans-serif; }
</style>
</head>
<body class="bg-light">

    <a href="<%= "gioHang".equals(fromPage) ? "gioHang.jsp" : url + "/index.jsp" %>" class="btn btn-outline-secondary position-fixed" style="top: 20px; left: 20px; z-index: 1000;">
       ← <%= "gioHang".equals(fromPage) ? "Quay lại giỏ hàng" : "Trang chủ" %>
    </a>

    <main class="form-signin w-100 m-auto" style="max-width: 330px; padding: 15px; margin-top: 100px !important;">
		<%-- Hiển thị thông báo khi nhấn thanh toán mà chưa đăng nhập --%>
		<% if ("login_required".equals(request.getParameter("error"))) { %>
		    <div class="alert alert-warning text-center shadow-sm mb-3" role="alert">
		        🔒 Vui lòng đăng nhập tài khoản của bạn để tiến hành thanh toán đơn hàng!
		    </div>
		<% } %>
        
        <form class="text-center" action="dang-nhap" method="POST">
            
            <input type="hidden" name="from" value="<%= fromPage %>">

            <img class="mb-4" src="<%=url %>/img/product/BookStore (1).png" alt="Logo" width="100">
            
            <h1 class="h3 mb-3 fw-normal">ĐĂNG NHẬP</h1>

            <%
                String baoLoi = (String) request.getAttribute("baoLoi");
                if (baoLoi != null) {
            %>
                <div class="error-msg">⚠️ <%= baoLoi %></div>
            <% } %>
            
            <%-- Thông báo khi đăng ký thành công chuyển hướng sang --%>
            <% if ("1".equals(request.getParameter("success"))) { %>
                <div class="alert alert-success py-2" style="font-size: 0.85rem;">
                    Đăng ký thành công! Mời bạn đăng nhập.
                </div>
            <% } %>

            <div class="form-floating mb-2">
                <input type="text" class="form-control" id="tenDangNhap"
                    placeholder="Tên đăng nhập" name="tenDangNhap" required> 
                <label for="tenDangNhap">Tên đăng nhập</label>
            </div>
            
            <div class="form-floating mb-3">
                <input type="password" class="form-control" id="matKhau"
                    placeholder="Mật khẩu" name="matKhau" required> 
                <label for="matKhau">Mật khẩu</label>
            </div>

            <div class="checkbox mb-3 text-start">
                <label> 
                    <input type="checkbox" value="remember-me"> Ghi nhớ tài khoản
                </label>
            </div>

            <button class="w-100 btn btn-lg btn-primary shadow-sm" type="submit">Đăng nhập</button>
            
            <div class="mt-3">
                <span class="text-muted">Chưa có tài khoản?</span> 
                <a href="dangKy.jsp" class="text-decoration-none">Đăng ký ngay</a>
            </div>

            <p class="mt-5 mb-3 text-muted">&copy; 2026 BookStore</p>
        </form>
    </main>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.2.1/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>