<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, model.*" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Đặt hàng thành công - BookStore</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
</head>
<body class="bg-light">

    <%
        DonHang dh = (DonHang) session.getAttribute("thongTinDonHangVuaMua");
        List<GioHangItem> dsSanPham = (List<GioHangItem>) session.getAttribute("danhSachSanPhamVuaMua");
        User userLogged = (User) session.getAttribute("user");
    %>

    <div class="container py-5">
        <div class="row justify-content-center">
            <div class="col-md-8">
                <div class="card shadow-sm border-0 rounded-3 overflow-hidden mb-4">
                    <div class="card-body p-5 text-center bg-white">
                        <div class="mb-3">
                            <i class="bi bi-check-circle-fill text-success" style="font-size: 4rem;"></i>
                        </div>
                        <h2 class="fw-bold text-success mb-2">ĐẶT HÀNG THÀNH CÔNG!</h2>
                        <p class="text-muted fs-5">Cảm ơn bạn đã mua sắm tại CyaBook. Đơn hàng của bạn đang được xử lý.</p>
                        
                        <% if (dh != null) { %>
                            <div class="badge bg-primary fs-6 px-3 py-2 mt-2">Mã đơn hàng: #<%= dh.getMaDH() %></div>
                        <% } %>
                    </div>
                </div>

                <div class="card shadow-sm border-0 rounded-3 mb-4">
                    <div class="card-header bg-dark text-white py-3">
                        <h5 class="mb-0 fw-bold"><i class="bi bi-file-earmark-text me-2"></i>Chi tiết đơn hàng</h5>
                    </div>
                    <div class="card-body p-4 bg-white">
                        
                        <div class="row mb-4 bg-light p-3 rounded mx-0">
                            <div class="col-sm-6 mb-2 mb-sm-0">
                                <small class="text-muted d-block text-uppercase fw-bold">Khách hàng</small>
                                <strong><%= (userLogged != null) ? userLogged.getHoVaTen() : "Khách vãng lai" %></strong>
                            </div>
                            <div class="col-sm-6">
                                <small class="text-muted d-block text-uppercase fw-bold">Địa chỉ giao hàng</small>
                                <span><%= (dh != null) ? dh.getDiaChiGiaoHang() : "Chưa cập nhật" %></span>
                            </div>
                        </div>

                        <table class="table table-borderless align-middle mb-0">
                            <thead class="table-light">
                                <tr>
                                    <th>Sản phẩm</th>
                                    <th class="text-center" style="width: 15%;">Số lượng</th>
                                    <th class="text-end" style="width: 25%;">Thành tiền</th>
                                </tr>
                            </thead>
                            <tbody>
                                <% 
                                    if (dsSanPham != null && !dsSanPham.isEmpty()) { 
                                        for (GioHangItem item : dsSanPham) {
                                %>
                                    <tr class="border-bottom">
                                        <td>
                                            <span class="fw-semibold text-dark"><%= item.getSanPham().getTenSP() %></span>
                                        </td>
                                        <td class="text-center">x<%= item.getSoLuong() %></td>
                                        <td class="text-end fw-bold"><%= String.format("%,.0f", item.getThanhTien()) %> đ</td>
                                    </tr>
                                <% 
                                        } 
                                    } else { 
                                %>
                                    <tr>
                                        <td colspan="3" class="text-center text-muted py-3">Không có thông tin sản phẩm.</td>
                                    </tr>
                                <% } %>
                                
                                <tr>
                                    <td colspan="2" class="text-end fw-bold fs-5 pt-4">Tổng cộng:</td>
                                    <td class="text-end text-danger fw-bold fs-5 pt-4">
                                        <%= (dh != null) ? String.format("%,.0f", dh.getTongTien()) : "0" %> VNĐ
                                    </td>
                                </tr>
                            </tbody>
                        </table>
                    </div>
                </div>

                <div class="text-center">
                    <a href="index.jsp" class="btn btn-primary px-5 py-2 fw-bold shadow-sm">
                        <i class="bi bi-cart-plus me-2"></i>Tiếp tục mua sắm
                    </a>
                </div>

            </div>
        </div>
    </div>

</body>
</html>