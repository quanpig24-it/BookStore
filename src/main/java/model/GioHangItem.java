package model;

import java.util.Objects;

public class GioHangItem {
    private SanPham sanPham;
    private int soLuong;

    public GioHangItem() {
    }

    public GioHangItem(SanPham sanPham, int soLuong) {
        this.sanPham = sanPham;
        this.soLuong = soLuong;
    }

    public SanPham getSanPham() {
        return sanPham;
    }

    public void setSanPham(SanPham sanPham) {
        this.sanPham = sanPham;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public double getThanhTien() {
        return sanPham.getGia() * soLuong;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        GioHangItem that = (GioHangItem) o;
        return Objects.equals(sanPham.getMaSP(), that.sanPham.getMaSP());
    }

    @Override
    public int hashCode() {
        return Objects.hash(sanPham.getMaSP());
    }

    @Override
    public String toString() {
        return "GioHangItem{" +
                "sp=" + sanPham.getTenSP() +
                ", sl=" + soLuong +
                ", thanhTien=" + getThanhTien() +
                '}';
    }
}