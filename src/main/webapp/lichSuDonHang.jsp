<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList, model.DonHang, model.User" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Lịch sử mua hàng - BookStore</title>
    
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
    <style>
        body { background-color: #f8f9fa; }
        .table-container { background: #fff; border-radius: 10px; box-shadow: 0 4px 15px rgba(0,0,0,0.05); }
    </style>
</head>
<body>

    <jsp:include page="includes/navbar.jsp" />

    <div class="container py-5">
        <div class="d-flex align-items-center gap-2 mb-4">
            <a href="index.jsp" class="btn btn-sm btn-outline-secondary"><i class="bi bi-arrow-left"></i> Quay lại</a>
            <h3 class="mb-0 fw-bold text-dark"><i class="bi bi-clock-history text-primary me-2"></i> LỊCH SỬ ĐƠN HÀNG CỦA BẠN</h3>
        </div>

        <div class="table-container p-4">
            <%
                ArrayList<DonHang> dsDonHang = (ArrayList<DonHang>) request.getAttribute("dsDonHang");
                
                if (dsDonHang != null && !dsDonHang.isEmpty()) {
            %>
                <table class="table table-hover align-middle text-center mb-0">
                    <thead class="table-light border-bottom text-uppercase fs-7 font-monospace text-muted">
                        <tr>
                            <th style="width: 10%;">Mã đơn</th>
                            <th style="width: 15%;">Ngày lập đơn</th>
                            <th style="width: 15%;">Số điện thoại</th>
                            <th class="text-start" style="width: 30%;">Địa chỉ giao hàng</th>
                            <th style="width: 15%;">Tổng số tiền</th>
                            <th style="width: 15%;">Trạng thái</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% 
                            for (DonHang dh : dsDonHang) {
                                String status = dh.getTrangThai() != null ? dh.getTrangThai() : "Đang chờ xử lý";
                                String badgeClass = "bg-secondary";
                                
                                if (status.contains("Đang chờ") || status.contains("Mới")) {
                                    badgeClass = "bg-warning text-dark";
                                } else if (status.contains("Đã thanh toán") || status.contains("Đang giao")) {
                                    badgeClass = "bg-info text-white";
                                } else if (status.contains("Thành công") || status.contains("Hoàn thành")) {
                                    badgeClass = "bg-success text-white";
                                } else if (status.contains("Hủy")) {
                                    badgeClass = "bg-danger text-white";
                                }
                        %>
                            <tr>
                                <td class="fw-bold text-primary">#<%= dh.getMaDH() %></td>
                                <td><%= dh.getNgayLap() != null ? dh.getNgayLap().toString() : "---" %></td>
                                <td><%= dh.getSoDienThoai() != null ? dh.getSoDienThoai() : "Chưa cập nhật" %></td>
                                <td class="text-start text-truncate" style="max-width: 250px;">
                                    <%= dh.getDiaChiGiaoHang() != null ? dh.getDiaChiGiaoHang() : "Nhận tại cửa hàng" %>
                                </td>
                                <td class="fw-bold text-danger"><%= String.format("%,.0f", dh.getTongTien()) %> đ</td>
                                Pis
                                <td>
                                    <span class="badge <%= badgeClass %> px-2.5 py-1.5 fs-7 rounded-2"><%= status %></span>
                                </td>
                            </tr>
                        <% } %>
                    </tbody>
                </table>
            <% } else { %>
                <div class="text-center py-5">
                    <i class="bi bi-bag-x text-muted" style="font-size: 4rem;"></i>
                    <p class="text-muted mt-3 fs-5">Bạn chưa thực hiện giao dịch hoặc đặt mua đơn hàng nào.</p>
                    <a href="index.jsp" class="btn btn-primary mt-2 fw-semibold px-4">🛒 Mua sắm ngay bây giờ</a>
                </div>
            <% } %>
        </div>
    </div>

</body>
</html>