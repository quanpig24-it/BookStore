<%@ page import="java.util.*, model.*, dao.*" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Quản lý đơn hàng - Admin</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .status-badge { font-size: 0.85rem; padding: 0.5em 0.75em; }
    </style>
</head>
<body class="bg-light">
<nav class="navbar navbar-dark bg-dark shadow-sm">
    <div class="container">
        <a class="navbar-brand" href="#">🚀 Admin Dashboard</a>
        <a href="index.jsp" class="btn btn-outline-light btn-sm">Xem Website</a>
    </div>
</nav>

<div class="container mt-4">
    <div class="card shadow-sm">
        <div class="card-header bg-white d-flex justify-content-between align-items-center py-3">
            <h5 class="mb-0 text-primary">📋 Danh sách đơn hàng</h5>
            <a href="themDonHang.jsp" class="btn btn-success btn-sm">➕ Tạo đơn hàng mới</a>
        </div>
        <div class="card-body">
            <%
                DonHangDAO dao = new DonHangDAO();
                ArrayList<DonHang> ds = dao.selectAll();

                if (ds != null && !ds.isEmpty()) {
            %>
            <div class="table-responsive">
                <table class="table table-hover align-middle text-center">
                    <thead class="table-light">
                        <tr>
                            <th>Mã ĐH</th>
                            <th>Khách hàng</th>
                            <th>Ngày lập</th>
                            <th>Tổng tiền</th>
                            <th>Trạng thái</th>
                            <th>Thao tác</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% for (DonHang dh : ds) { 
                            // Lấy màu sắc dựa trên trạng thái
                            String badgeClass = "bg-secondary";
                            if ("Mới đặt".equals(dh.getTrangThai())) badgeClass = "bg-info";
                            else if ("Đang giao".equals(dh.getTrangThai())) badgeClass = "bg-warning text-dark";
                            else if ("Đã giao".equals(dh.getTrangThai())) badgeClass = "bg-success";
                            else if ("Hủy".equals(dh.getTrangThai())) badgeClass = "bg-danger";
                        %>
                        <tr>
                            <td><strong>#<%= dh.getMaDH() %></strong></td>
                            <td class="text-start">
                                <div><%= dh.getUser().getHoVaTen() %></div>
                                <small class="text-muted"><%= dh.getSoDienThoai() %></small>
                            </td>
                            <td><%= dh.getNgayLap() %></td>
                            <td class="fw-bold text-danger">
                                <%= String.format("%,.0f", dh.getTongTien()) %> đ
                            </td>
                            <td>
                                <span class="badge rounded-pill <%= badgeClass %> status-badge">
                                    <%= dh.getTrangThai() %>
                                </span>
                            </td>
                            <td>
                                <div class="btn-group">
                                    <a href="suaDonHang.jsp?maDH=<%=dh.getMaDH()%>" class="btn btn-outline-primary btn-sm">✏️ Sửa</a>
                                    <a href="xoaDonHang?maDH=<%=dh.getMaDH()%>" class="btn btn-outline-danger btn-sm"
                                       onclick="return confirm('Xóa đơn hàng này sẽ xóa toàn bộ chi tiết đơn hàng liên quan. Bạn chắc chắn chứ?');">🗑️</a>
                                </div>
                            </td>
                        </tr>
                        <% } %>
                    </tbody>
                </table>
            </div>
            <% } else { %>
                <div class="py-5 text-center">
                    <img src="https://cdn-icons-png.flaticon.com/512/11329/11329061.png" width="80" class="mb-3 opacity-50">
                    <p class="text-muted">Chưa có đơn hàng nào được ghi nhận.</p>
                </div>
            <% } %>
        </div>
    </div>
</div>
</body>
</html>