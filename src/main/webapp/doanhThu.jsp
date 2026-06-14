<%@ page import="model.*, java.util.*" %>
<%@ page import="java.text.DecimalFormat" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="utf-8"/>
  <title>Báo cáo doanh thu</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <style>
    .stat-card { transition: 0.3s; border-radius: 15px; }
    .stat-card:hover { transform: translateY(-5px); box-shadow: 0 4px 15px rgba(0,0,0,0.1); }
    .nav-pills .nav-link.active { background-color: #198754; }
  </style>
</head>
<body class="bg-light p-4">
  <div class="container bg-white p-4 rounded shadow-sm" style="max-width: 900px;">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h3 class="text-primary fw-bold">📊 Thống kê doanh thu</h3>
        <a href="quanLyDonHang.jsp" class="btn btn-outline-secondary btn-sm">⬅ Quay lại quản lý</a>
    </div>

    <%
        String view = (String) request.getAttribute("view");
        if (view == null) view = "all";

        String title = (String) request.getAttribute("title");
        if (title == null) title = "Toàn bộ doanh thu";

        Double doanhThuObj = (Double) request.getAttribute("doanhThu");
        double doanhThu = (doanhThuObj != null) ? doanhThuObj : 0;

        String startDate = (String) request.getAttribute("startDate");
        String endDate = (String) request.getAttribute("endDate");

        ArrayList<DonHang> ds = (ArrayList<DonHang>) request.getAttribute("danhSachDonHang");
        if (ds == null) ds = new ArrayList<>();

        DecimalFormat df = new DecimalFormat("#,###");
    %>

    <ul class="nav nav-pills mb-4 justify-content-center">
      <li class="nav-item"><a class="nav-link <%= view.equals("all") ? "active" : "" %>" href="thongKeDoanhThu?view=all">Tất cả</a></li>
      <li class="nav-item"><a class="nav-link <%= view.equals("day") ? "active" : "" %>" href="thongKeDoanhThu?view=day">Hôm nay</a></li>
      <li class="nav-item"><a class="nav-link <%= view.equals("week") ? "active" : "" %>" href="thongKeDoanhThu?view=week">Tuần này</a></li>
      <li class="nav-item"><a class="nav-link <%= view.equals("month") ? "active" : "" %>" href="thongKeDoanhThu?view=month">Tháng này</a></li>
      <li class="nav-item"><a class="nav-link <%= view.equals("year") ? "active" : "" %>" href="thongKeDoanhThu?view=year">Năm nay</a></li>
    </ul>

    <div class="card p-3 mb-4 border-0 bg-light">
      <form action="thongKeDoanhThu" method="GET" class="row g-3 align-items-end justify-content-center">
          <div class="col-md-4">
              <label class="form-label small fw-bold text-muted">Từ ngày:</label>
              <input type="date" name="startDate" class="form-control" value="<%= startDate != null ? startDate : "" %>" required>
          </div>
          <div class="col-md-4">
              <label class="form-label small fw-bold text-muted">Đến ngày:</label>
              <input type="date" name="endDate" class="form-control" value="<%= endDate != null ? endDate : "" %>" required>
          </div>
          <div class="col-md-2">
              <button type="submit" class="btn btn-success w-100">Áp dụng</button>
          </div>
      </form>
    </div>

    <div class="card stat-card border-0 bg-success text-white p-4 mb-5 text-center">
      <h5 class="opacity-75"><%= title %></h5>
      <h1 class="display-4 fw-bold"><%= df.format(doanhThu) %> ₫</h1>
    </div>

    <h5 class="mb-3">📜 Danh sách đơn hàng</h5>
    <div class="table-responsive">
        <table class="table table-hover align-middle">
          <thead class="table-dark">
            <tr>
              <th>Mã đơn</th>
              <th>Khách hàng</th>
              <th>Ngày lập</th>
              <th>Trạng thái</th>
              <th class="text-end">Tổng tiền</th>
            </tr>
          </thead>
          <tbody>
            <%
              if(ds.isEmpty()) {
            %>
              <tr><td colspan="5" class="text-center text-muted py-4">Không có dữ liệu trong thời gian này.</td></tr>
            <% } else {
                for (DonHang dh : ds) {
            %>
              <tr>
                <td><strong>#<%= dh.getMaDH() %></strong></td>
                <td><%= (dh.getUser() != null && dh.getUser().getHoVaTen() != null) ? dh.getUser().getHoVaTen() : "Không rõ" %></td>
                <td><%= dh.getNgayLap() %></td>
                <td><span class="badge bg-secondary"><%= dh.getTrangThai() %></span></td>
                <td class="text-end fw-bold text-success"><%= df.format(dh.getTongTien()) %> ₫</td>
              </tr>
            <% } } %>
          </tbody>
        </table>
    </div>
  </div>
</body>
</html>