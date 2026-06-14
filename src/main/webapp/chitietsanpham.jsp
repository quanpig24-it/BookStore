<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.SanPham"%>
<%
    // Lấy đối tượng sản phẩm từ Request Attribute
    SanPham sp = (SanPham) request.getAttribute("sp");
    if (sp == null) {
        response.sendRedirect("index.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title><%= sp.getTenSP() %> | BookStore</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.0/font/bootstrap-icons.css">
    
    <style>
        body { background-color: #f8f9fa; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; }
        .main-card { background: #fff; border-radius: 12px; padding: 25px; margin-bottom: 20px; border: none; }
        .product-image { width: 100%; border-radius: 8px; object-fit: contain; max-height: 450px; transition: 0.3s; }
        .product-image:hover { transform: scale(1.02); }
        .price-large { font-size: 32px; color: #C92127; font-weight: bold; }
        .info-row { display: flex; margin-bottom: 10px; font-size: 15px; }
        .info-label { width: 140px; color: #666; flex-shrink: 0; }
        .section-title { font-size: 20px; font-weight: bold; margin-bottom: 20px; border-left: 4px solid #C92127; padding-left: 15px; }
        .btn-custom-cart { padding: 15px; font-weight: bold; border-radius: 8px; }
        .btn-buy-now { background-color: #C92127; color: white; border: none; }
        .btn-buy-now:hover { background-color: #a71b20; color: white; }
        .stock-status { font-size: 14px; font-weight: bold; }
    </style>
</head>
<body>

    <jsp:include page="includes/navbar.jsp" />

    <div class="container mt-5 mb-5">
        <div class="row">
            <div class="col-lg-5">
                <div class="main-card text-center shadow-sm">
                    <img src="<%=sp.getAnh()%>" class="product-image mb-3" alt="<%=sp.getTenSP()%>">
                    
                    <div class="mt-3">
                        <% if (sp.getSoLuong() > 0) { %>
                            <span class="stock-status text-success">
                                <i class="bi bi-check-circle-fill"></i> Còn hàng (<%= sp.getSoLuong() %> cuốn)
                            </span>
                        <% } else { %>
                            <span class="stock-status text-danger">
                                <i class="bi bi-x-circle-fill"></i> Tạm hết hàng
                            </span>
                        <% } %>
                    </div>

                    <div class="d-grid gap-2 mt-4">
                        <% if (sp.getSoLuong() > 0) { %>
                            <form action="add-to-cart" method="post" class="d-grid">
                                <input type="hidden" name="maSP" value="<%= sp.getMaSP() %>">
                                <input type="hidden" name="action" value="add"> 
                                <button type="submit" class="btn btn-outline-danger btn-custom-cart mb-2">
                                    <i class="bi bi-cart-plus"></i> THÊM VÀO GIỎ HÀNG
                                </button>
                            </form>
                           <form action="add-to-cart" method="post" class="d-grid">
							    <input type="hidden" name="maSP" value="<%= sp.getMaSP() %>">
							    <input type="hidden" name="action" value="buy-now"> <button type="submit" class="btn btn-buy-now btn-custom-cart shadow-sm">
							        <i class="bi bi-bag-check"></i> MUA NGAY
							    </button>
							</form>
                        <% } else { %>
                            <button class="btn btn-secondary btn-custom-cart" disabled>LIÊN HỆ KHI CÓ HÀNG</button>
                        <% } %>
                    </div>
                </div>
            </div>

            <div class="col-lg-7">
                <div class="main-card shadow-sm">
                    <h1 class="fw-bold h2 mb-3"><%=sp.getTenSP()%></h1>
                    <div class="row mt-4">
                        <div class="col-md-6">
                            <div class="info-row">
                                <span class="info-label">Tác giả:</span> 
                                <span class="fw-bold text-primary"><%= sp.getTacGia() != null ? sp.getTacGia().getTenTG() : "Chưa cập nhật" %></span>
                            </div>
                            <div class="info-row">
                                <span class="info-label">Thể loại:</span> 
                                <span class="fw-bold"><%= sp.getTheLoai() != null ? sp.getTheLoai().getTenTL() : "Chưa cập nhật" %></span>
                            </div>
                        </div>
                        <div class="col-md-6">
                            <div class="info-row">
                                <span class="info-label">Nhà xuất bản:</span> 
                                <span class="fw-bold"><%= (sp.getNhaXuatBan() != null && !sp.getNhaXuatBan().isEmpty()) ? sp.getNhaXuatBan() : "NXB Trẻ" %></span>
                            </div>
                            <div class="info-row">
                                <span class="info-label">Năm XB:</span> 
                                <span class="fw-bold"><%= sp.getNamXuatBan() > 0 ? sp.getNamXuatBan() : "2024" %></span>
                            </div>
                        </div>
                    </div>
                    <div class="price-large mt-4 bg-light p-3 rounded text-center text-md-start">
                        <%= String.format("%,.0f", sp.getGia()) %> đ
                    </div>
                </div>

                <div class="main-card shadow-sm">
                    <div class="section-title">Giới thiệu nội dung</div>
                    <div class="product-description" style="text-align: justify; color: #444; font-size: 15px; line-height: 1.8;">
                        <%= (sp.getMoTa() != null && !sp.getMoTa().isEmpty()) ? sp.getMoTa().replace("\n", "<br>") : "Thông tin về cuốn sách này đang được ban quản trị cập nhật. Vui lòng quay lại sau." %>
                    </div>
                </div>

                <div class="main-card shadow-sm border-top border-danger border-4">
                    <div class="row text-center small fw-bold">
                        <div class="col-4 border-end">
                            <i class="bi bi-arrow-counterclockwise fs-4 text-danger d-block mb-1"></i> 7 ngày đổi trả
                        </div>
                        <div class="col-4 border-end">
                            <i class="bi bi-shield-check fs-4 text-danger d-block mb-1"></i> Bảo hành chính hãng
                        </div>
                        <div class="col-4">
                            <i class="bi bi-truck fs-4 text-danger d-block mb-1"></i> Giao hàng toàn quốc
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <jsp:include page="includes/footer.jsp" />
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>