<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, model.User" %>

<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

<nav class="navbar navbar-expand-lg navbar-light bg-light px-4 border-bottom shadow-sm">
    <div class="container-fluid">
        <a class="navbar-brand d-flex align-items-center" href="index.jsp" style="text-decoration: none;">
            <div class="d-flex align-items-center border border-primary border-2 rounded-2 px-2 py-1" 
                 style="background-color: #f8fbff;">
                <i class="bi bi-book-half text-primary me-2 fs-4"></i>
                <span class="fw-bold fs-4" style="letter-spacing: -0.5px;">
                    <span class="text-primary">Cya</span><span class="text-dark">Book</span>
                </span>
            </div>
        </a>

        <div class="ms-auto d-flex align-items-center gap-3">
            
            <a href="gioHang.jsp" class="btn btn-outline-secondary position-relative">
                🛒 Giỏ hàng
                <span class="position-absolute top-0 start-100 translate-middle badge rounded-pill bg-danger">
                    <% 
                        Integer cartCount = (Integer) session.getAttribute("cartCount");
                        out.print((cartCount == null) ? 0 : cartCount);
                    %>
                </span>
            </a>

            <% 
                // Đồng bộ biến session "user" của bạn
                Object obj = session.getAttribute("user");
                if (obj == null) { 
            %>
                <a href="dangNhap.jsp" class="btn btn-primary">Đăng nhập</a>
            <% } else { 
                User khachHang = (User) obj;
            %>
                <div class="dropdown">
                    <button class="btn btn-outline-primary dropdown-toggle d-flex align-items-center gap-2 shadow-sm" 
                            type="button" 
                            id="userActionDropdown" 
                            data-bs-toggle="dropdown" 
                            aria-expanded="false">
                        <i class="bi bi-person-circle fs-5"></i>
                        <span>Chào, <strong><%= khachHang.getHoVaTen() %></strong></span>
                    </button>
                    
                    <ul class="dropdown-menu dropdown-menu-end shadow border-0 mt-2" aria-labelledby="userActionDropdown">
                        
                        <li>
                            <a class="dropdown-item py-2 d-flex align-items-center gap-2" href="thongTinTaiKhoan.jsp">
                                <i class="bi bi-person-vcard text-secondary"></i>
                                <span>Sửa thông tin tài khoản</span>
                            </a>
                        </li>
                        
                        <li>
                            <a class="dropdown-item py-2 d-flex align-items-center gap-2" href="lichSuDonHang">
                                <i class="bi bi-clock-history text-secondary"></i>
                                <span>Lịch sử đơn hàng</span>
                            </a>
                        </li>
                        
                        <li><hr class="dropdown-divider"></li>
                        
                        <li>
                            <a class="dropdown-item py-2 d-flex align-items-center gap-2 text-danger" href="dang_xuat">
                                <i class="bi bi-box-arrow-right"></i>
                                <span class="fw-semibold">Đăng xuất</span>
                            </a>
                        </li>
                    </ul>
                </div>
            <% } %>
            
        </div>
    </div>
</nav>