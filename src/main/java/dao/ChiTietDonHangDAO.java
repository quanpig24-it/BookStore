package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.ChiTietDonHang;
import model.DonHang;
import model.SanPham;

public class ChiTietDonHangDAO implements DAOInterface<ChiTietDonHang> {

    @Override
    public int insert(ChiTietDonHang t) {
        // maCT tự tăng, maDH và maSP lấy từ đối tượng
        String sql = "INSERT INTO ChiTietDonHang(maDH, maSP, soLuong, donGia) VALUES (?, ?, ?, ?)";
        try (Connection con = JDBCUtil.getConnection();
             PreparedStatement st = con.prepareStatement(sql)) {

            st.setInt(1, t.getDonHang().getMaDH());
            st.setInt(2, t.getSanPham().getMaSP());
            st.setInt(3, t.getSoLuong());
            st.setDouble(4, t.getDonGia());
            
            return st.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }

    @Override
    public ArrayList<ChiTietDonHang> selectAll() {
        ArrayList<ChiTietDonHang> ds = new ArrayList<>();
        String sql = "SELECT * FROM ChiTietDonHang";
        try (Connection con = JDBCUtil.getConnection();
             PreparedStatement st = con.prepareStatement(sql);
             ResultSet rs = st.executeQuery()) {

            while (rs.next()) {
                // Sử dụng các DAO khác để lấy đối tượng đầy đủ
                DonHang dh = new DonHangDAO().selectById(new DonHang(rs.getInt("maDH"), null, null, 0, "", "", ""));
                SanPham sp = new SanPhamDAO().selectById(new SanPham(rs.getInt("maSP"), "", 0, "", "", 0, 0, "", null, null));

                ds.add(new ChiTietDonHang(
                    rs.getInt("maCT"),
                    dh,
                    sp,
                    rs.getInt("soLuong"),
                    rs.getDouble("donGia")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ds;
    }

    public List<ChiTietDonHang> selectByMaDH(int maDH) {
        List<ChiTietDonHang> ds = new ArrayList<>();
        String sql = "SELECT * FROM ChiTietDonHang WHERE maDH = ?";
        try (Connection con = JDBCUtil.getConnection();
             PreparedStatement st = con.prepareStatement(sql)) {

            st.setInt(1, maDH);
            try (ResultSet rs = st.executeQuery()) {
                while (rs.next()) {
                    SanPham sp = new SanPhamDAO().selectById(new SanPham(rs.getInt("maSP"), "", 0, "", "", 0, 0, "", null, null));
                    ChiTietDonHang ct = new ChiTietDonHang(
                        rs.getInt("maCT"),
                        null, 
                        sp,
                        rs.getInt("soLuong"),
                        rs.getDouble("donGia")
                    );
                    ds.add(ct);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ds;
    }

    @Override
    public ChiTietDonHang selectById(ChiTietDonHang t) {
        String sql = "SELECT * FROM ChiTietDonHang WHERE maCT=?";
        try (Connection con = JDBCUtil.getConnection();
             PreparedStatement st = con.prepareStatement(sql)) {

            st.setInt(1, t.getMaCT());
            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    SanPham sp = new SanPhamDAO().selectById(new SanPham(rs.getInt("maSP"), "", 0, "", "", 0, 0, "", null, null));
                    return new ChiTietDonHang(
                        rs.getInt("maCT"),
                        null,
                        sp,
                        rs.getInt("soLuong"),
                        rs.getDouble("donGia")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public int update(ChiTietDonHang t) {
        String sql = "UPDATE ChiTietDonHang SET soLuong=?, donGia=? WHERE maCT=?";
        try (Connection con = JDBCUtil.getConnection();
             PreparedStatement st = con.prepareStatement(sql)) {

            st.setInt(1, t.getSoLuong());
            st.setDouble(2, t.getDonGia());
            st.setInt(3, t.getMaCT());
            return st.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }

    @Override
    public int delete(ChiTietDonHang t) {
        String sql = "DELETE FROM ChiTietDonHang WHERE maCT=?";
        try (Connection con = JDBCUtil.getConnection();
             PreparedStatement st = con.prepareStatement(sql)) {

            st.setInt(1, t.getMaCT());
            return st.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }

    @Override public int insertAll(ArrayList<ChiTietDonHang> arr) { return 0; }
    @Override public int deleteAll(ArrayList<ChiTietDonHang> arr) { return 0; }
}