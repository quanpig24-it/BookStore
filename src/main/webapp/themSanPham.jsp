<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="dao.TheLoaiDAO" %>
<%@ page import="dao.TacGiaDAO" %>
<%@ page import="model.TheLoai" %>
<%@ page import="model.TacGia" %>
<%@ page import="java.util.ArrayList" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Thêm sản phẩm</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="p-4">
    <%
        TheLoaiDAO theLoaiDAO = new TheLoaiDAO();
        TacGiaDAO tacGiaDAO = new TacGiaDAO();
        
        ArrayList<TheLoai> danhSachTheLoai = theLoaiDAO.selectAll();
        ArrayList<TacGia> danhSachTacGia = tacGiaDAO.selectAll();
    %>

    <div class="container" style="max-width: 600px;">
        <h3 class="text-center mb-3">Thêm sản phẩm mới</h3>
        
        <form action="themSanPham" method="post" enctype="multipart/form-data">
            <div class="mb-3">
                <label class="form-label">Tên sản phẩm:</label>
                <input type="text" name="tenSP" class="form-control" required>
            </div>

            <div class="row">
                <div class="col-md-6 mb-3">
                    <label class="form-label">Giá:</label>
                    <input type="number" step="1000" name="gia" class="form-control" required>
                </div>
                <div class="col-md-6 mb-3">
                    <label class="form-label">Số lượng kho:</label>
                    <input type="number" name="soLuong" class="form-control" value="1" required>
                </div>
            </div>

            <div class="mb-3">
                <label class="form-label">Ảnh sản phẩm:</label>
                <input type="file" name="anh" class="form-control" accept="image/*" required>
            </div>

            <div class="row">
                <div class="col-md-6 mb-3">
                    <label class="form-label">Năm xuất bản:</label>
                    <input type="number" name="namXuatBan" class="form-control" value="2026">
                </div>
                <div class="col-md-6 mb-3">
                    <label class="form-label">Nhà xuất bản:</label>
                    <input type="text" name="nhaXuatBan" class="form-control">
                </div>
            </div>

            <div class="mb-3">
                <label class="form-label">Mô tả:</label>
                <textarea name="moTa" class="form-control" rows="3"></textarea>
            </div>

            <div class="row">
                <div class="col-md-6 mb-3">
                    <label class="form-label">Thể loại:</label>
                    <select name="maTL" class="form-select" required>
                        <option value="">-- Chọn thể loại --</option>
                        <% 
                            if (danhSachTheLoai != null) {
                                for (TheLoai tl : danhSachTheLoai) {
                        %>
                                    <option value="<%= tl.getMaTL() %>"><%= tl.getTenTL() %></option>
                        <% 
                                }
                            } 
                        %>
                    </select>
                </div>
                
                <div class="col-md-6 mb-3">
                    <label class="form-label">Tác giả:</label>
                    <select name="maTG" class="form-select" required>
                        <option value="">-- Chọn tác giả --</option>
                        <% 
                            if (danhSachTacGia != null) {
                                for (TacGia tg : danhSachTacGia) {
                        %>
                                    <option value="<%= tg.getMaTG() %>"><%= tg.getTenTG() %></option>
                        <% 
                                }
                            } 
                        %>
                    </select>
                </div>
            </div>

            <div class="text-center mt-3">
                <button type="submit" class="btn btn-success px-4">Thêm</button>
                <a href="quanLySanPham.jsp" class="btn btn-secondary px-4">Quay lại</a>
            </div>
        </form>
    </div>
</body>
</html>