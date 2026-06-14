<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.*, model.SanPham, model.User, model.TacGia, model.TheLoai, dao.SanPhamDAO, dao.TacGiaDAO, dao.TheLoaiDAO" %>
<%@ page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<%
    // KHỞI TẠO VÀ LẤY DỮ LIỆU TỪ URL 
    String sort = request.getParameter("sort");
    String keyword = request.getParameter("keyword");
    String maTGParam = request.getParameter("maTG");
    String maTLParam = request.getParameter("maTL"); 

    SanPhamDAO spDAO = new SanPhamDAO();
    ArrayList<SanPham> dsSP = spDAO.selectAll();

    TacGiaDAO tgDAO = new TacGiaDAO();
    ArrayList<TacGia> dsTacGia = tgDAO.selectAll();

    TheLoaiDAO tlDAO = new TheLoaiDAO();
    ArrayList<TheLoai> dsTheLoai = tlDAO.selectAll(); 

    //  LỌC SẢN PHẨM TỔNG HỢP
    ArrayList<SanPham> ketQuaLoc = new ArrayList<>();
    if (dsSP != null) {
        for (SanPham sp : dsSP) {
            boolean phuHop = true;

            // 1. Lọc theo từ khóa tìm kiếm (Tên sách)
            if (keyword != null && !keyword.trim().isEmpty()) {
                if (!sp.getTenSP().toLowerCase().contains(keyword.toLowerCase())) {
                    phuHop = false;
                }
            }

            // 2. Lọc theo Tác giả
            if (maTGParam != null && !maTGParam.trim().isEmpty()) {
                int maTG = Integer.parseInt(maTGParam);
                if (sp.getTacGia() == null || sp.getTacGia().getMaTG() != maTG) {
                    phuHop = false;
                }
            }

            // 3. Lọc theo Thể loại (🌟 ĐÃ ĐỔI: So sánh mã thể loại của sản phẩm)
            if (maTLParam != null && !maTLParam.trim().isEmpty()) {
                int maTL = Integer.parseInt(maTLParam);
                if (sp.getTheLoai() == null || sp.getTheLoai().getMaTL() != maTL) {
                    phuHop = false;
                }
            }

            if (phuHop) {
                ketQuaLoc.add(sp);
            }
        }
        dsSP = ketQuaLoc;
    }

    // SẮP XẾP SẢN PHẨM 
    if (sort != null && !sort.isEmpty()) {
        switch (sort) {
            case "nameAsc":
                Collections.sort(dsSP, new Comparator<SanPham>() {
                    @Override
                    public int compare(SanPham a, SanPham b) {
                        return a.getTenSP().compareToIgnoreCase(b.getTenSP());
                    }
                });
                break;
            case "nameDesc":
                Collections.sort(dsSP, new Comparator<SanPham>() {
                    @Override
                    public int compare(SanPham a, SanPham b) {
                        return b.getTenSP().compareToIgnoreCase(a.getTenSP());
                    }
                });
                break;
            case "priceAsc":
                Collections.sort(dsSP, new Comparator<SanPham>() {
                    @Override
                    public int compare(SanPham a, SanPham b) {
                        return Double.compare(a.getGia(), b.getGia());
                    }
                });
                break;
            case "priceDesc":
                Collections.sort(dsSP, new Comparator<SanPham>() {
                    @Override
                    public int compare(SanPham a, SanPham b) {
                        return Double.compare(b.getGia(), a.getGia());
                    }
                });
                break;
        }
    }

    request.setAttribute("dsSP", dsSP);
 //PHÂN TRANG
    int productsPerPage = 9; 
    int currentPage = 1;
    String pageParam = request.getParameter("page");
    if (pageParam != null) currentPage = Integer.parseInt(pageParam);

    int totalProducts = dsSP.size();
    int totalPages = (int) Math.ceil((double) totalProducts / productsPerPage);
    
    int start = (currentPage - 1) * productsPerPage;
    int end = Math.min(start + productsPerPage, totalProducts);
    List<SanPham> pagedList = new ArrayList<>();
    if (totalProducts > 0) {
        pagedList = dsSP.subList(start, end);
    }
    request.setAttribute("pagedList", pagedList);
    request.setAttribute("totalPages", totalPages);
    request.setAttribute("currentPage", currentPage);
%>
    
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>BookStore - Hệ thống mua bán sách trực tuyến</title>
    
    <link rel="stylesheet" href="css/style.css">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.2.1/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Roboto&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
    
    <script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.11.6/dist/umd/popper.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.2.1/dist/js/bootstrap.min.js"></script>
</head>

<body>

    <% if ("true".equals(request.getParameter("added"))) { %>
    <div id="cart-alert" class="alert alert-success text-center fixed-top" role="alert" style="z-index: 1050; margin-top: 10px;">
        🛒 Sản phẩm đã được thêm vào giỏ hàng thành công!
    </div>
    <script>
        setTimeout(function() {
            var alertElement = document.getElementById('cart-alert');
            if (alertElement) {
                alertElement.style.opacity = '0';
                setTimeout(function() { alertElement.style.display = 'none'; }, 500);
            }
        }, 3000);
    </script>
    <% } %>

    <jsp:include page="includes/navbar.jsp" />
	
    <div class="container-fluid mt-4 px-4">
        <div class="row">
            
            <div class="col-lg-2">
                <div class="list-group shadow-sm mb-4">
                    
                    <div class="list-group-item bg-primary text-white fw-bold text-center">
                        <i class="bi bi-funnel-fill me-1"></i> BỘ LỌC TÌM KIẾM
                    </div>
                    
                    <div class="list-group-item p-3">
                        <form action="index.jsp" method="get" class="d-flex flex-column gap-3">
                            
                            <div>
                                <label class="fw-bold small mb-1">🔍 TÊN SÁCH:</label>
                                <input type="text" name="keyword" class="form-control form-control-sm" 
                                       placeholder="Nhập từ khóa..." 
                                       value="<%= keyword != null ? keyword : "" %>">
                            </div>

                            <div>
                                <label class="fw-bold small mb-1">✍️ TÁC GIẢ:</label>
                                <select name="maTG" class="form-select form-select-sm">
                                    <option value="">-- Tất cả tác giả --</option>
                                    <% 
                                        if (dsTacGia != null) {
                                            for (TacGia tg : dsTacGia) {
                                                String selected = String.valueOf(tg.getMaTG()).equals(maTGParam) ? "selected" : "";
                                    %>
                                                <option value="<%= tg.getMaTG() %>" <%= selected %>><%= tg.getTenTG() %></option>
                                    <% 
                                            }
                                        } 
                                    %>
                                </select>
                            </div>

                            <div>
                                <label class="fw-bold small mb-1">📚 THỂ LOẠI:</label>
                                <select name="maTL" class="form-select form-select-sm">
                                    <option value="">-- Tất cả thể loại --</option>
                                    <% 
                                        if (dsTheLoai != null) {
                                            for (TheLoai tl : dsTheLoai) {
                                                String selected = String.valueOf(tl.getMaTL()).equals(maTLParam) ? "selected" : "";
                                    %>
                                                <option value="<%= tl.getMaTL() %>" <%= selected %>><%= tl.getTenTL() %></option>
                                    <% 
                                            }
                                        } 
                                    %>
                                </select>
                            </div>

                            <div>
                                <label class="fw-bold small mb-1">⚖️ SẮP XẾP THEO:</label>
                                <select name="sort" class="form-select form-select-sm">
                                    <option value="">-- Mặc định --</option>
                                    <option value="nameAsc" <%= "nameAsc".equals(sort) ? "selected" : "" %>>Tên (A → Z)</option>
                                    <option value="nameDesc" <%= "nameDesc".equals(sort) ? "selected" : "" %>>Tên (Z → A)</option>
                                    <option value="priceAsc" <%= "priceAsc".equals(sort) ? "selected" : "" %>>Giá tăng dần</option>
                                    <option value="priceDesc" <%= "priceDesc".equals(sort) ? "selected" : "" %>>Giá giảm dần</option>
                                </select>
                            </div>

                            <button type="submit" class="btn btn-primary btn-sm mt-1 fw-bold w-100">
                                <i class="bi bi-search"></i> ÁP DỤNG LỌC
                            </button>
                            
                            <% if(keyword!=null || maTGParam!=null || maTLParam!=null || sort!=null) { %>
                                <a href="index.jsp" class="btn btn-outline-secondary btn-sm text-center fw-semibold">
                                    Xóa bộ lọc
                                </a>
                            <% } %>
                        </form>
                    </div>
                </div>
            </div>
            
            <div class="col-lg-10">
			    <div class="row" id="product-grid">
			        <% 
			             pagedList = (List<SanPham>) request.getAttribute("pagedList");
			            
			            if (pagedList != null && !pagedList.isEmpty()) {
			                for (SanPham sp : pagedList) { 
			        %>
			            <div class="col-lg-4 col-md-6 mb-4">
			                <div class="card h-100 shadow-sm border-0 product-card">
			                    <div class="product-img-box text-center p-3" style="height: 250px;">
			                        <a href="chi-tiet?maSP=<%= sp.getMaSP() %>">
			                            <img src="<%= sp.getAnh() %>" class="img-fluid" 
			                                 alt="<%= sp.getTenSP() %>" 
			                                 style="max-height: 100%; object-fit: contain;">
			                        </a>
			                    </div>
			                    <div class="card-body d-flex flex-column text-center">
			                        <h6 class="card-title fw-bold">
			                            <a href="chi-tiet?maSP=<%= sp.getMaSP() %>" class="text-decoration-none text-dark">
			                                <%= sp.getTenSP() %>
			                            </a>
			                        </h6>
			                        <p class="fw-bold text-danger mb-3 mt-auto">
			                            <%= String.format("%,.0f", sp.getGia()) %> VNĐ
			                        </p>
			                        <div class="d-flex justify-content-center gap-2">
			                            <form action="add-to-cart" method="post" class="w-100">
			                                <input type="hidden" name="action" value="add">
			                                <input type="hidden" name="maSP" value="<%= sp.getMaSP() %>">
			                                <button type="submit" class="btn btn-success btn-sm w-100">🛒 Thêm vào giỏ hàng</button>
			                            </form>
			                            <a href="chi-tiet?maSP=<%= sp.getMaSP() %>" class="btn btn-outline-primary btn-sm w-100">Chi tiết</a>
			                        </div>
			                    </div>
			                </div>
			            </div>
			        <% 
			                } 
			            } else { 
			        %>
			            <div class="col-12 text-center mt-5">
			                <div class="alert alert-info py-4 shadow-sm">
			                    <h5>Rất tiếc!</h5>
			                    <p>Không tìm thấy sản phẩm nào khớp với bộ lọc hiện tại.</p>
			                </div>
			            </div>
			        <% } %>
			    </div>

			    <nav class="mt-4">
			        <ul class="pagination justify-content-center">
			            <% 
			                 totalPages = (Integer) request.getAttribute("totalPages");
			                 currentPage = (Integer) request.getAttribute("currentPage");
			                
			                if (totalPages > 1) {
			                    String query = request.getQueryString() != null ? request.getQueryString().replaceAll("&page=\\d+", "") : "";
			                    for (int i = 1; i <= totalPages; i++) { 
			            %>
			                <li class="page-item <%= i == currentPage ? "active" : "" %>">
			                    <a class="page-link" href="index.jsp?<%= query %>&page=<%= i %>"><%= i %></a>
			                </li>
			            <% } } %>
			        </ul>
			    </nav>
</div>
        </div>
    </div>
    
    <jsp:include page="includes/footer.jsp" />
    
</body>
</html>