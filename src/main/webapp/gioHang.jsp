<%@ page import="java.util.*, model.*" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Giỏ hàng - BookStore</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

    <%-- Thông báo thành công/lỗi --%>
    <% if ("empty".equals(request.getParameter("error"))) { %>
        <div class="alert alert-warning text-center shadow-sm" role="alert">🛒 Giỏ hàng trống, không thể thanh toán.</div>
    <% } %>
    <% if ("failed_to_save".equals(request.getParameter("error"))) { %>
        <div class="alert alert-danger text-center shadow-sm" role="alert">❌ Lỗi hệ thống: Không thể lưu đơn hàng vào database!</div>
    <% } %>

<nav class="navbar navbar-dark bg-dark shadow-sm">
    <div class="container">
        <a class="navbar-brand" href="index.jsp">📚 BookStore - Quay lại cửa hàng</a>
        </div>
</nav>

<div class="container mt-4">
    <div class="card shadow-sm p-4">
        <h3 class="mb-4">🛒 Giỏ hàng của bạn</h3>

        <%
            List<GioHangItem> gioHang = (List<GioHangItem>) session.getAttribute("gioHang");
            double tong = 0;
            if (gioHang != null && !gioHang.isEmpty()) {
        %>

        <table class="table table-hover text-center align-middle">
            <thead class="table-light">
                <tr>
                    <th>Ảnh</th>
                    <th>Tên sản phẩm</th>
                    <th>Giá</th>
                    <th>Số lượng</th>
                    <th>Thành tiền</th>
                    <th>Thao tác</th>
                </tr>
            </thead>
            <tbody>
                <% for (GioHangItem item : gioHang) {
                    SanPham sp = item.getSanPham();
                    double thanhTien = item.getThanhTien();
                    tong += thanhTien;
                %>
                <tr>
                    <td><img src="<%=sp.getAnh()%>" width="60" class="rounded border"></td>
                    <td class="text-start"><%=sp.getTenSP()%></td>
                    <td><%=String.format("%,.0f", sp.getGia())%> đ</td>
                    <td>
                        <form action="add-to-cart" method="post" class="d-flex justify-content-center align-items-center gap-1">
                            <input type="hidden" name="action" value="update">
                            <input type="hidden" name="maSP" value="<%=sp.getMaSP()%>">
                            <input type="number" name="soLuong" value="<%=item.getSoLuong()%>" min="1" class="form-control form-control-sm text-center" style="width:60px;">
                            <button type="submit" class="btn btn-sm btn-outline-primary border-0">🔄</button>
                        </form>
                    </td>
                    <td class="fw-bold"><%=String.format("%,.0f", thanhTien)%> đ</td>
                    <td>
                        <form action="add-to-cart" method="post">
                            <input type="hidden" name="action" value="remove">
                            <input type="hidden" name="maSP" value="<%=sp.getMaSP()%>">
                            <button type="submit" class="btn btn-sm text-danger border-0">Xóa</button>
                        </form>
                    </td>
                </tr>
                <% } %>
            </tbody>
        </table>

        <hr>

        <div class="row mt-4">
            <div class="col-md-6">
                <form action="add-to-cart" method="post">
                    <input type="hidden" name="action" value="clear">
                    <button type="submit" class="btn btn-outline-secondary btn-sm">🧹 Làm trống giỏ hàng</button>
                </form>
            </div>
            
            <div class="col-md-6">
                <div class="card p-3 border-success text-end">
				    <h5 class="d-flex justify-content-between mb-3">
				        <span>Tổng tiền:</span>
				        <span class="text-danger fw-bold"><%=String.format("%,.0f", tong)%> VNĐ</span>
				    </h5>
				    
				    <form action="add-to-cart" method="post">
				        <input type="hidden" name="action" value="checkout">
				        <button type="submit" class="btn btn-success w-100 fw-bold py-2 fs-5 shadow-sm">
				            💰 XÁC NHẬN THANH TOÁN
				        </button>
				    </form>
				</div>
            </div>
        </div>

        <% } else { %>
            <div class="text-center py-5">
                <p class="text-muted fs-4">🛍️ Giỏ hàng đang trống.</p>
                <a href="index.jsp" class="btn btn-primary">Tiếp tục mua sắm</a>
            </div>
        <% } %>
    </div>
</div>
</body>
</html>