package model;

public class ChiTietDonHang {
    private int maCT;
    private DonHang donHang; 
    private SanPham sanPham; 
    private int soLuong;
    private double donGia; 

    public ChiTietDonHang() {}

    public ChiTietDonHang(int maCT, DonHang donHang, SanPham sanPham, int soLuong, double donGia) {
        this.maCT = maCT;
        this.donHang = donHang;
        this.sanPham = sanPham;
        this.soLuong = soLuong;
        this.donGia = donGia;
    }


    public ChiTietDonHang(DonHang donHang, SanPham sanPham, int soLuong, double donGia) {
        this.donHang = donHang;
        this.sanPham = sanPham;
        this.soLuong = soLuong;
        this.donGia = donGia;
    }

    // ===== Getter & Setter =====

    public int getMaCT() { return maCT; }
    public void setMaCT(int maCT) { this.maCT = maCT; }

    public DonHang getDonHang() { return donHang; }
    public void setDonHang(DonHang donHang) { this.donHang = donHang; }

    public SanPham getSanPham() { return sanPham; }
    public void setSanPham(SanPham sanPham) { this.sanPham = sanPham; }

    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) { this.soLuong = soLuong; }

    public double getDonGia() { return donGia; }
    public void setDonGia(double donGia) { this.donGia = donGia; }

  
    public double getThanhTien() {
        return this.soLuong * this.donGia;
    }

    @Override
    public String toString() {
        return "ChiTietDonHang [maSP=" + (sanPham != null ? sanPham.getTenSP() : "N/A") + 
               ", soLuong=" + soLuong + ", thanhTien=" + getThanhTien() + "]";
    }
}