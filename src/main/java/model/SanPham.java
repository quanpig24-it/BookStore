package model;

import java.util.Objects;

public class SanPham {
    private int maSP; 
    private String tenSP;
    private double gia;
    private String anh;
    private String moTa;
    private int soLuong; 
    private int namXuatBan; 
    private String nhaXuatBan; 
    private TheLoai theLoai;
    private TacGia tacGia;

    // Constructor mặc định
    public SanPham() {}

    // Constructor đầy đủ
    public SanPham(int maSP, String tenSP, double gia, String anh, String moTa, 
                   int soLuong, int namXuatBan, String nhaXuatBan, 
                   TheLoai theLoai, TacGia tacGia) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.gia = gia;
        this.anh = anh;
        this.moTa = moTa;
        this.soLuong = soLuong;
        this.namXuatBan = namXuatBan;
        this.nhaXuatBan = nhaXuatBan;
        this.theLoai = theLoai;
        this.tacGia = tacGia;
    }


    public int getMaSP() {
		return maSP;
	}

	public void setMaSP(int maSP) {
		this.maSP = maSP;
	}

	public String getTenSP() {
		return tenSP;
	}

	public void setTenSP(String tenSP) {
		this.tenSP = tenSP;
	}

	public double getGia() {
		return gia;
	}

	public void setGia(double gia) {
		this.gia = gia;
	}

	public String getAnh() {
		return anh;
	}

	public void setAnh(String anh) {
		this.anh = anh;
	}

	public String getMoTa() {
		return moTa;
	}

	public void setMoTa(String moTa) {
		this.moTa = moTa;
	}

	public int getNamXuatBan() {
		return namXuatBan;
	}

	public void setNamXuatBan(int namXuatBan) {
		this.namXuatBan = namXuatBan;
	}

	public String getNhaXuatBan() {
		return nhaXuatBan;
	}

	public void setNhaXuatBan(String nhaXuatBan) {
		this.nhaXuatBan = nhaXuatBan;
	}

	public TheLoai getTheLoai() {
		return theLoai;
	}

	public void setTheLoai(TheLoai theLoai) {
		this.theLoai = theLoai;
	}

	public TacGia getTacGia() {
		return tacGia;
	}

	public void setTacGia(TacGia tacGia) {
		this.tacGia = tacGia;
	}

	public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) { this.soLuong = soLuong; }

    // So sánh dựa trên mã sản phẩm
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SanPham sanPham = (SanPham) o;
        return maSP == sanPham.maSP; 
    }

    @Override
    public int hashCode() {
        return Objects.hash(maSP);
    }

    @Override
    public String toString() {
        return "SanPham [maSP=" + maSP + ", tenSP=" + tenSP + ", gia=" + gia + "]";
    }
}