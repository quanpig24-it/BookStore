<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*, dao.SanPhamDAO, model.SanPham" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Quản lý sản phẩm - Admin</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <style>
        .table img { object-fit: cover; border-radius: 5px; }
        .mo-ta-column { max-width: 200px; overflow: hidden; text-overflow: ellipsis; white-space: nowrap; }
    </style>
</head>
<body class="p-4">
    <div class="container-fluid">
        <h2 class="mb-4 text-center">📦 Hệ thống quản lý sản phẩm</h2>
        
        <div class="d-flex justify-content-between mb-3">
            <a href="admin.jsp" class="btn btn-secondary">⬅ Quay lại Admin</a>
            <a href="themSanPham.jsp" class="btn btn-success">+ Thêm sản phẩm mới</a>
        </div>

        <table class="table table-bordered table-hover text-center align-middle">
            <thead class="table-dark">
                <tr>
                    <th>Mã</th>
                    <th>Ảnh</th>
                    <th>Tên sản phẩm</th>
                    <th>Giá (VNĐ)</th>
                    <th>Kho</th> <th>Thông tin XB</th> <th>Thể loại</th>
                    <th>Tác giả</th>
                    <th style="width: 150px;">Hành động</th>
                </tr>
            </thead>
            <tbody>
            <%
                SanPhamDAO dao = new SanPhamDAO();
                ArrayList<SanPham> ds = dao.selectAll();
                for (SanPham sp : ds) {
            %>
                <tr>
                    <td><strong><%= sp.getMaSP() %></strong></td>
                    <td><img src="<%= sp.getAnh() %>" width="60" height="80"></td>
                    <td class="text-start"><%= sp.getTenSP() %></td>
                    <td class="text-danger fw-bold"><%= String.format("%,.0f", sp.getGia()) %></td>
                    <td>
                        <span class="badge <%= sp.getSoLuong() > 5 ? "bg-info" : "bg-danger" %>">
                            <%= sp.getSoLuong() %>
                        </span>
                    </td>
                    <td>
                        <small>
                            <%= sp.getNamXuatBan() %><br>
                            <span class="text-muted"><%= sp.getNhaXuatBan() %></span>
                        </small>
                    </td>
                    <td><%= sp.getTheLoai().getTenTL() %></td>
                    <td><%= sp.getTacGia().getTenTG() %></td>
                    <td>
                        <div class="d-flex gap-1 justify-content-center">
                            <a href="suaSanPham.jsp?maSP=<%= sp.getMaSP() %>" class="btn btn-primary btn-sm">Sửa</a>
                            
                            <form action="xoaSanPham" method="post" onsubmit="return confirm('Xóa sản phẩm này?')">
                                <input type="hidden" name="maSP" value="<%= sp.getMaSP() %>">
                                <button type="submit" class="btn btn-danger btn-sm">Xóa</button>
                            </form>
                        </div>
                    </td>
                </tr>
            <%
                }
            %>
            </tbody>
        </table>
    </div>
</body>
</html>