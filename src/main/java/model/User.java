package model;

import java.sql.Date;
import java.util.Objects;

public class User {
    private int maUser;           
    private String tenDangNhap;   
    private String matKhau;       
    private String hoVaTen;       
    private String gioiTinh;     
    private String diaChi;        
    private Date ngaySinh;        
    private String soDienThoai;   
    private String email;
    private String vaiTro = "user"; // user, admin
    private int trangThai = 1;      // 1: Hoạt động, 0: Bị khóa

    public User() {}

    public User(int maUser, String tenDangNhap, String matKhau, String hoVaTen, String gioiTinh, 
                String diaChi, Date ngaySinh, String soDienThoai, String email, String vaiTro, int trangThai) {
        this.maUser = maUser;
        this.tenDangNhap = tenDangNhap;
        this.matKhau = matKhau;
        this.hoVaTen = hoVaTen;
        this.gioiTinh = gioiTinh;
        this.diaChi = diaChi;
        this.ngaySinh = ngaySinh;
        this.soDienThoai = soDienThoai;
        this.email = email;
        this.vaiTro = vaiTro;
        this.trangThai = trangThai;
    }

    public User(String tenDangNhap, String matKhau, String hoVaTen, String email, String soDienThoai) {
        this.tenDangNhap = tenDangNhap;
        this.matKhau = matKhau;
        this.hoVaTen = hoVaTen;
        this.email = email;
        this.soDienThoai = soDienThoai;
    }
    public User(int maUser, String tenDangNhap, String matKhau, String hoVaTen, String vaiTro) {
        this.maUser = maUser;
        this.tenDangNhap = tenDangNhap;
        this.matKhau = matKhau;
        this.hoVaTen = hoVaTen;
        this.vaiTro = vaiTro;
    }
    // ===== Getter / Setter =====

    public int getMaUser() { return maUser; }
    public void setMaUser(int maUser) { this.maUser = maUser; }

    public String getTenDangNhap() { return tenDangNhap; }
    public void setTenDangNhap(String tenDangNhap) { this.tenDangNhap = tenDangNhap; }

    public String getMatKhau() { return matKhau; }
    public void setMatKhau(String matKhau) { this.matKhau = matKhau; }

    public String getHoVaTen() { return hoVaTen; }
    public void setHoVaTen(String hoVaTen) { this.hoVaTen = hoVaTen; }

    public String getGioiTinh() { return gioiTinh; }
    public void setGioiTinh(String gioiTinh) { this.gioiTinh = gioiTinh; }

    public String getDiaChi() { return diaChi; }
    public void setDiaChi(String diaChi) { this.diaChi = diaChi; }

    public Date getNgaySinh() { return ngaySinh; }
    public void setNgaySinh(Date ngaySinh) { this.ngaySinh = ngaySinh; }

    public String getSoDienThoai() { return soDienThoai; }
    public void setSoDienThoai(String soDienThoai) { this.soDienThoai = soDienThoai; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getVaiTro() { return vaiTro; }
    public void setVaiTro(String vaiTro) { this.vaiTro = vaiTro; }

    public int getTrangThai() { return trangThai; }
    public void setTrangThai(int trangThai) { this.trangThai = trangThai; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return maUser == user.maUser;
    }

    @Override
    public int hashCode() {
        return Objects.hash(maUser);
    }

    @Override
    public String toString() {
        return "User{" +
                "maUser=" + maUser +
                ", tenDangNhap='" + tenDangNhap + '\'' +
                ", hoVaTen='" + hoVaTen + '\'' +
                ", vaiTro='" + vaiTro + '\'' +
                '}';
    }
}