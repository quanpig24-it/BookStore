<%@ page import="java.sql.*" %>
<%@ page import="dao.JDBCUtil" %>
<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="utf-8"/>
  <title>Sửa đơn hàng</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <script>
    function addRow() {
      const tbody = document.getElementById('itemsBody');
      const tr = document.createElement('tr');
      tr.innerHTML = `
        <td><input name="maSP" class="form-control form-control-sm" required /></td>
        <td><input name="soLuong" type="number" min="1" value="1" class="form-control form-control-sm" required /></td>
      `;
      tbody.appendChild(tr);
    }
    function removeRow() {
      const tbody = document.getElementById('itemsBody');
      if (tbody.rows.length > 1) tbody.deleteRow(-1);
    }
  </script>
</head>
<body class="p-4">
<%
    int maDH = Integer.parseInt(request.getParameter("maDH"));
    Connection conn = JDBCUtil.getConnection();

    // 1. Lấy thông tin đơn hàng 
    PreparedStatement ps = conn.prepareStatement("SELECT * FROM DonHang WHERE maDH = ?");
    ps.setInt(1, maDH);
    ResultSet rs = ps.executeQuery();

    int maUser = 0;
    java.sql.Date ngayLap = null;
    String trangThai = "", diaChi = "", sdt = "";

    if (rs.next()) {
        maUser = rs.getInt("maUser"); 
        ngayLap = rs.getDate("ngayLap");
        trangThai = rs.getString("trangThai");
        diaChi = rs.getString("diaChiGiaoHang");
        sdt = rs.getString("soDienThoai");
    }
    rs.close();
    ps.close();

    // 2. Lấy chi tiết đơn hàng
    PreparedStatement psCT = conn.prepareStatement("SELECT * FROM ChiTietDonHang WHERE maDH = ?");
    psCT.setInt(1, maDH);
    ResultSet rsCT = psCT.executeQuery();

    String ngayLapStr = (ngayLap != null) ? ngayLap.toString() : "";
%>

<div class="container">
    <h3 class="mb-3">✏️ Sửa đơn hàng #<%= maDH %></h3>

    <form action="suaDonHang" method="post">
      <input type="hidden" name="maDH" value="<%= maDH %>">

      <div class="row mb-3">
        <div class="col-md-3">
          <label class="form-label">Mã khách hàng</label>
          <input type="number" name="maKH" class="form-control" value="<%= maUser %>" required>
        </div>
        <div class="col-md-3">
          <label class="form-label">Ngày lập</label>
          <input type="date" name="ngayLap" class="form-control" value="<%= ngayLapStr %>" required>
        </div>
        <div class="col-md-3">
          <label class="form-label">Trạng thái</label>
          <select name="trangThai" class="form-select">
            <option value="Mới đặt" <%= "Mới đặt".equals(trangThai)?"selected":"" %>>Mới đặt</option>
            <option value="Đang giao" <%= "Đang giao".equals(trangThai)?"selected":"" %>>Đang giao</option>
            <option value="Đã giao" <%= "Đã giao".equals(trangThai)?"selected":"" %>>Đã giao</option>
            <option value="Hủy" <%= "Hủy".equals(trangThai)?"selected":"" %>>Hủy</option>
          </select>
        </div>
        <div class="col-md-3">
          <label class="form-label">Số điện thoại</label>
          <input type="text" name="soDienThoai" class="form-control" value="<%= (sdt != null) ? sdt : "" %>" required>
        </div>
      </div>

      <div class="row mb-3">
        <div class="col-md-12">
          <label class="form-label">Địa chỉ giao hàng</label>
          <input type="text" name="diaChiGiaoHang" class="form-control" value="<%= (diaChi != null) ? diaChi : "" %>" required>
        </div>
      </div>

      <h5>Sản phẩm trong đơn</h5>
      <table class="table table-sm table-bordered">
        <thead>
          <tr>
            <th>Mã sản phẩm</th>
            <th>Số lượng</th>
          </tr>
        </thead>
        <tbody id="itemsBody">
          <% while (rsCT.next()) { %>
            <tr>
              <td><input name="maSP" class="form-control form-control-sm" value="<%= rsCT.getInt("maSP") %>" required /></td>
              <td><input name="soLuong" type="number" min="1" value="<%= rsCT.getInt("soLuong") %>" class="form-control form-control-sm" required /></td>
            </tr>
          <% } %>
        </tbody>
      </table>

      <div class="mb-3">
        <button type="button" class="btn btn-outline-primary btn-sm" onclick="addRow()">+ Thêm dòng</button>
        <button type="button" class="btn btn-outline-secondary btn-sm" onclick="removeRow()">- Xóa dòng</button>
      </div>

      <div>
        <button type="submit" class="btn btn-success">💾 Cập nhật đơn hàng</button>
        <a href="quanLyDonHang.jsp" class="btn btn-secondary">⬅ Quay lại</a>
      </div>
    </form>
</div>

<%
    rsCT.close();
    psCT.close();
    conn.close();
%>
</body>
</html>