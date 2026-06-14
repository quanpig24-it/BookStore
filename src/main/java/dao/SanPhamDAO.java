package dao;

import java.sql.*;
import java.util.ArrayList;
import model.SanPham;
import model.TacGia;
import model.TheLoai;

public class SanPhamDAO implements DAOInterface<SanPham> {

    @Override
    public ArrayList<SanPham> selectAll() {
        ArrayList<SanPham> ds = new ArrayList<>();
        String sql = "SELECT * FROM SanPham";

        try (Connection con = JDBCUtil.getConnection();
             PreparedStatement st = con.prepareStatement(sql);
             ResultSet rs = st.executeQuery()) {

            while (rs.next()) {
                TheLoai theLoai = new TheLoaiDAO().selectById(new TheLoai(rs.getInt("maTL"), ""));
                TacGia tacGia = new TacGiaDAO().selectById(new TacGia(rs.getInt("maTG"), "", null, "", ""));

                SanPham sp = new SanPham(
                    rs.getInt("maSP"),
                    rs.getString("tenSP"),
                    rs.getDouble("gia"),
                    rs.getString("anh"),
                    rs.getString("moTa"),
                    rs.getInt("soLuong"),      // Cập nhật mới
                    rs.getInt("namXuatBan"),   // Cập nhật mới
                    rs.getString("nhaXuatBan"),// Cập nhật mới
                    theLoai,
                    tacGia
                );
                ds.add(sp);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ds;
    }

    @Override
    public SanPham selectById(SanPham t) {
        SanPham sp = null;
        String sql = "SELECT * FROM SanPham WHERE maSP = ?";

        try (Connection con = JDBCUtil.getConnection();
             PreparedStatement st = con.prepareStatement(sql)) {

            st.setInt(1, t.getMaSP());
            ResultSet rs = st.executeQuery();

            if (rs.next()) {
                TheLoai theLoai = new TheLoaiDAO().selectById(new TheLoai(rs.getInt("maTL"), ""));
                TacGia tacGia = new TacGiaDAO().selectById(new TacGia(rs.getInt("maTG"), "", null, "", ""));

                sp = new SanPham(
                    rs.getInt("maSP"),
                    rs.getString("tenSP"),
                    rs.getDouble("gia"),
                    rs.getString("anh"),
                    rs.getString("moTa"),
                    rs.getInt("soLuong"),
                    rs.getInt("namXuatBan"),
                    rs.getString("nhaXuatBan"),
                    theLoai,
                    tacGia
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return sp;
    }

    @Override
    public int insert(SanPham t) {
        int kq = 0;
        String sql = "INSERT INTO SanPham (tenSP, gia, anh, moTa, soLuong, namXuatBan, nhaXuatBan, maTL, maTG) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = JDBCUtil.getConnection();
             PreparedStatement st = con.prepareStatement(sql)) {

            st.setString(1, t.getTenSP());
            st.setDouble(2, t.getGia());
            st.setString(3, t.getAnh());
            st.setString(4, t.getMoTa());
            st.setInt(5, t.getSoLuong());
            st.setInt(6, t.getNamXuatBan());
            st.setString(7, t.getNhaXuatBan());
            st.setInt(8, t.getTheLoai().getMaTL());
            st.setInt(9, t.getTacGia().getMaTG());

            kq = st.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return kq;
    }

    @Override
    public int update(SanPham t) {
        int kq = 0;
        String sql = "UPDATE SanPham SET tenSP=?, gia=?, anh=?, moTa=?, soLuong=?, namXuatBan=?, nhaXuatBan=?, maTL=?, maTG=? WHERE maSP=?";

        try (Connection con = JDBCUtil.getConnection();
             PreparedStatement st = con.prepareStatement(sql)) {

            st.setString(1, t.getTenSP());
            st.setDouble(2, t.getGia());
            st.setString(3, t.getAnh());
            st.setString(4, t.getMoTa());
            st.setInt(5, t.getSoLuong());
            st.setInt(6, t.getNamXuatBan());
            st.setString(7, t.getNhaXuatBan());
            st.setInt(8, t.getTheLoai().getMaTL());
            st.setInt(9, t.getTacGia().getMaTG());
            st.setInt(10, t.getMaSP());

            kq = st.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return kq;
    }

    @Override
    public int delete(SanPham t) {
        int kq = 0;
        String sql = "DELETE FROM SanPham WHERE maSP = ?";

        try (Connection con = JDBCUtil.getConnection();
             PreparedStatement st = con.prepareStatement(sql)) {

            st.setInt(1, t.getMaSP());
            kq = st.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return kq;
    }

    public ArrayList<SanPham> selectByTheLoai(int maTL) {
        ArrayList<SanPham> ds = new ArrayList<>();
        String sql = "SELECT * FROM SanPham WHERE maTL = ?";

        try (Connection con = JDBCUtil.getConnection();
             PreparedStatement st = con.prepareStatement(sql)) {

            st.setInt(1, maTL);
            ResultSet rs = st.executeQuery();

            while (rs.next()) {
                TheLoai theLoai = new TheLoai(rs.getInt("maTL"), "");
                TacGia tacGia = new TacGia(rs.getInt("maTG"), "", null, "", "");

                SanPham sp = new SanPham(
                    rs.getInt("maSP"),
                    rs.getString("tenSP"),
                    rs.getDouble("gia"),
                    rs.getString("anh"),
                    rs.getString("moTa"),
                    rs.getInt("soLuong"),
                    rs.getInt("namXuatBan"),
                    rs.getString("nhaXuatBan"),
                    theLoai,
                    tacGia
                );
                ds.add(sp);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ds;
    }

    @Override
    public int insertAll(ArrayList<SanPham> arr) {
        int dem = 0;
        for (SanPham sp : arr) dem += insert(sp);
        return dem;
    }

    @Override
    public int deleteAll(ArrayList<SanPham> arr) {
        int dem = 0;
        for (SanPham sp : arr) dem += delete(sp);
        return dem;
    }
}