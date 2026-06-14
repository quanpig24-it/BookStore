package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.User;


public class UserDAO implements DAOInterface<User> {

    @Override
    public ArrayList<User> selectAll() {
        ArrayList<User> list = new ArrayList<>();
        String sql = "SELECT * FROM NguoiDung";

        try (Connection con = JDBCUtil.getConnection();
             PreparedStatement st = con.prepareStatement(sql);
             ResultSet rs = st.executeQuery()) {

            while (rs.next()) {
                User user = new User(
                        rs.getInt("maUser"),
                        rs.getString("tenDangNhap"),
                        rs.getString("matKhau"),
                        rs.getString("hoVaTen"),
                        rs.getString("gioiTinh"),
                        rs.getString("diaChi"),
                        rs.getDate("ngaySinh"),
                        rs.getString("soDienThoai"),
                        rs.getString("email"),
                        rs.getString("vaiTro"),
                        rs.getInt("trangThai")
                );
                list.add(user);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public User selectById(User t) {
        User user = null;
        String sql = "SELECT * FROM NguoiDung WHERE maUser = ?";

        try (Connection con = JDBCUtil.getConnection();
             PreparedStatement st = con.prepareStatement(sql)) {

            st.setInt(1, t.getMaUser());
            ResultSet rs = st.executeQuery();

            if (rs.next()) {
                user = new User(
                        rs.getInt("maUser"),
                        rs.getString("tenDangNhap"),
                        rs.getString("matKhau"),
                        rs.getString("hoVaTen"),
                        rs.getString("gioiTinh"),
                        rs.getString("diaChi"),
                        rs.getDate("ngaySinh"),
                        rs.getString("soDienThoai"),
                        rs.getString("email"),
                        rs.getString("vaiTro"),
                        rs.getInt("trangThai")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return user;
    }

    // Kiểm tra cả mật khẩu và Trạng thái tài khoản
    public User selectByUsernameAndPassword(String tenDangNhap, String matKhau) {
        User user = null;
        String sql = "SELECT * FROM NguoiDung WHERE tenDangNhap = ? AND matKhau = ? AND trangThai = 1";

        try (Connection con = JDBCUtil.getConnection();
             PreparedStatement st = con.prepareStatement(sql)) {

            st.setString(1, tenDangNhap);
            st.setString(2, matKhau);
            ResultSet rs = st.executeQuery();

            if (rs.next()) {
                user = new User(
                        rs.getInt("maUser"),
                        rs.getString("tenDangNhap"),
                        rs.getString("matKhau"),
                        rs.getString("hoVaTen"),
                        rs.getString("gioiTinh"),
                        rs.getString("diaChi"),
                        rs.getDate("ngaySinh"),
                        rs.getString("soDienThoai"),
                        rs.getString("email"),
                        rs.getString("vaiTro"),
                        rs.getInt("trangThai")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return user;
    }

    public boolean kiemTraTenDangNhap(String tenDangNhap) {
        boolean tonTai = false;
        String sql = "SELECT 1 FROM NguoiDung WHERE tenDangNhap = ?";

        try (Connection con = JDBCUtil.getConnection();
             PreparedStatement st = con.prepareStatement(sql)) {

            st.setString(1, tenDangNhap);
            ResultSet rs = st.executeQuery();
            tonTai = rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return tonTai;
    }

    @Override
    public int insert(User t) {
        int rows = 0;
        String sql = "INSERT INTO NguoiDung (tenDangNhap, matKhau, hoVaTen, gioiTinh, diaChi, ngaySinh, soDienThoai, email, vaiTro, trangThai) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = JDBCUtil.getConnection();
             PreparedStatement st = con.prepareStatement(sql)) {

            st.setString(1, t.getTenDangNhap());
            st.setString(2, t.getMatKhau());
            st.setString(3, t.getHoVaTen());
            st.setString(4, t.getGioiTinh());
            st.setString(5, t.getDiaChi());
            st.setDate(6, t.getNgaySinh());
            st.setString(7, t.getSoDienThoai());
            st.setString(8, t.getEmail());
            st.setString(9, t.getVaiTro());
            st.setInt(10, t.getTrangThai());

            rows = st.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rows;
    }

    @Override
    public int update(User t) {
        int rows = 0;
        String sql = "UPDATE NguoiDung SET tenDangNhap=?, matKhau=?, hoVaTen=?, gioiTinh=?, diaChi=?, ngaySinh=?, soDienThoai=?, email=?, vaiTro=?, trangThai=? WHERE maUser=?";

        try (Connection con = JDBCUtil.getConnection();
             PreparedStatement st = con.prepareStatement(sql)) {

            st.setString(1, t.getTenDangNhap());
            st.setString(2, t.getMatKhau());
            st.setString(3, t.getHoVaTen());
            st.setString(4, t.getGioiTinh());
            st.setString(5, t.getDiaChi());
            st.setDate(6, t.getNgaySinh());
            st.setString(7, t.getSoDienThoai());
            st.setString(8, t.getEmail());
            st.setString(9, t.getVaiTro());
            st.setInt(10, t.getTrangThai());
            st.setInt(11, t.getMaUser());

            rows = st.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rows;
    }

    @Override
    public int delete(User t) {
        int rows = 0;
        String sql = "DELETE FROM NguoiDung WHERE maUser=?";

        try (Connection con = JDBCUtil.getConnection();
             PreparedStatement st = con.prepareStatement(sql)) {

            st.setInt(1, t.getMaUser());
            rows = st.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rows;
    }

    @Override
    public int insertAll(ArrayList<User> arr) {
        int count = 0;
        for (User u : arr) count += insert(u);
        return count;
    }

    @Override
    public int deleteAll(ArrayList<User> arr) {
        int count = 0;
        for (User u : arr) count += delete(u);
        return count;
    }
}