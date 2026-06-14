package model;

import java.sql.Date;
import java.util.List;
import java.util.Objects;

public class DonHang {
    private int maDH;        
    private User user;            
    private Date ngayLap;    
    private double tongTien; 
    private String trangThai;     
    private String diaChiGiaoHang;
    private String soDienThoai;
    private List<GioHangItem> danhSachSanPham; 

    public DonHang() {}


    public DonHang(int maDH, User user, Date ngayLap, double tongTien, String trangThai, 
                   String diaChiGiaoHang, String soDienThoai) {
        this.maDH = maDH;
        this.user = user;
        this.ngayLap = ngayLap;
        this.tongTien = tongTien;
        this.trangThai = trangThai;
        this.diaChiGiaoHang = diaChiGiaoHang;
        this.soDienThoai = soDienThoai;
    }

    // ===== Getter & Setter =====

    public int getMaDH() { return maDH; }
    public void setMaDH(int maDH) { this.maDH = maDH; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public Date getNgayLap() { return ngayLap; }
    public void setNgayLap(Date ngayLap) { this.ngayLap = ngayLap; }

    public double getTongTien() { return tongTien; }
    public void setTongTien(double tongTien) { this.tongTien = tongTien; }

    public String getTrangThai() { return trangThai; }
    public void setTrangThai(String trangThai) { this.trangThai = trangThai; }

    public String getDiaChiGiaoHang() { return diaChiGiaoHang; }
    public void setDiaChiGiaoHang(String diaChiGiaoHang) { this.diaChiGiaoHang = diaChiGiaoHang; }

    public String getSoDienThoai() { return soDienThoai; }
    public void setSoDienThoai(String soDienThoai) { this.soDienThoai = soDienThoai; }

    public List<GioHangItem> getDanhSachSanPham() { return danhSachSanPham; }
    public void setDanhSachSanPham(List<GioHangItem> danhSachSanPham) { this.danhSachSanPham = danhSachSanPham; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DonHang donHang = (DonHang) o;
        return maDH == donHang.maDH;
    }

    @Override
    public int hashCode() {
        return Objects.hash(maDH);
    }
}