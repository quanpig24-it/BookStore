<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="dao.SanPhamDAO, model.SanPham" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Sửa sản phẩm</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="p-4">
<%
    int maSP = Integer.parseInt(request.getParameter("maSP"));
    SanPham sp = new SanPhamDAO().selectById(new SanPham(maSP, "", 0, "", "", 0, 0, "", null, null));
%>
    <div class="container" style="max-width: 700px;">
        <h3 class="text-center mb-3">Chỉnh sửa sản phẩm</h3>
        <form action="suaSanPham" method="post">
            <input type="hidden" name="maSP" value="<%= sp.getMaSP() %>">
            
            <div class="mb-3">
                <label class="form-label">Tên sản phẩm:</label>
                <input type="text" name="tenSP" class="form-control" value="<%= sp.getTenSP() %>" required>
            </div>

            <div class="row">
                <div class="col-md-6 mb-3">
                    <label class="form-label">Giá:</label>
                    <input type="number" step="1000" name="gia" class="form-control" value="<%= (long)sp.getGia() %>" required>
                </div>
                <div class="col-md-6 mb-3">
                    <label class="form-label">Số lượng kho:</label>
                    <input type="number" name="soLuong" class="form-control" value="<%= sp.getSoLuong() %>" required>
                </div>
            </div>

            <div class="mb-3">
                <label class="form-label">Ảnh (URL):</label>
                <input type="text" name="anh" class="form-control" value="<%= sp.getAnh() %>" required>
            </div>

            <div class="row">
                <div class="col-md-6 mb-3">
                    <label class="form-label">Năm xuất bản:</label>
                    <input type="number" name="namXuatBan" class="form-control" value="<%= sp.getNamXuatBan() %>">
                </div>
                <div class="col-md-6 mb-3">
                    <label class="form-label">Nhà xuất bản:</label>
                    <input type="text" name="nhaXuatBan" class="form-control" value="<%= (sp.getNhaXuatBan() != null) ? sp.getNhaXuatBan() : "" %>">
                </div>
            </div>

            <div class="mb-3">
                <label class="form-label">Mô tả:</label>
                <textarea name="moTa" class="form-control" rows="4"><%= sp.getMoTa() %></textarea>
            </div>

            <div class="row">
                <div class="col-md-6 mb-3">
                    <label class="form-label">Mã thể loại:</label>
                    <input type="number" name="maTL" class="form-control" value="<%= sp.getTheLoai().getMaTL() %>" required>
                </div>
                <div class="col-md-6 mb-3">
                    <label class="form-label">Mã tác giả:</label>
                    <input type="number" name="maTG" class="form-control" value="<%= sp.getTacGia().getMaTG() %>" required>
                </div>
            </div>

            <div class="text-center mt-3">
                <button type="submit" class="btn btn-primary px-4">Cập nhật</button>
                <a href="quanLySanPham.jsp" class="btn btn-secondary px-4">Quay lại</a>
            </div>
        </form>
    </div>
</body>
</html>