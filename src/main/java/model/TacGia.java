package model;

import java.sql.Date;
import java.util.List;
import java.util.Objects;

public class TacGia {
    private int maTG;
    private String tenTG;
    private Date ngaySinh;
    private String tieuSu;
    private String anhTacGia; 
    private List<SanPham> danhSachSanPham; 

    // 1. Constructor mặc định 
    public TacGia() {
    }

    // 2. Constructor đầy đủ 
    public TacGia(int maTG, String tenTG, Date ngaySinh, String tieuSu, String anhTacGia) {
        this.maTG = maTG;
        this.tenTG = tenTG;
        this.ngaySinh = ngaySinh;
        this.tieuSu = tieuSu;
        this.anhTacGia = anhTacGia;
    }

    // 3. Getter và Setter 
    public int getMaTG() {
        return maTG;
    }

    public void setMaTG(int maTG) {
        this.maTG = maTG;
    }

    public String getTenTG() {
        return tenTG;
    }

    public void setTenTG(String tenTG) {
        this.tenTG = tenTG;
    }

    public Date getNgaySinh() {
        return ngaySinh;
    }

    public void setNgaySinh(Date ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public String getTieuSu() {
        return tieuSu;
    }

    public void setTieuSu(String tieuSu) {
        this.tieuSu = tieuSu;
    }

    public String getAnhTacGia() {
        return anhTacGia;
    }

    public void setAnhTacGia(String anhTacGia) {
        this.anhTacGia = anhTacGia;
    }

    public List<SanPham> getDanhSachSanPham() {
        return danhSachSanPham;
    }

    public void setDanhSachSanPham(List<SanPham> danhSachSanPham) {
        this.danhSachSanPham = danhSachSanPham;
    }

    // 4. equals và hashCode: so sánh qua ID (maTG)
    @Override
    public int hashCode() {
        return Objects.hash(maTG);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        TacGia other = (TacGia) obj;
        return maTG == other.maTG;
    }

    @Override
    public String toString() {
        return "TacGia [maTG=" + maTG + ", tenTG=" + tenTG + "]";
    }
}