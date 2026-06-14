package dao;

import java.sql.*;
import java.util.ArrayList;
import model.DonHang;
import model.User;

public class DonHangDAO implements DAOInterface<DonHang> {

    public int insertAndReturnId(DonHang t) {
        int maDH = 0;
        String sql = "INSERT INTO DonHang (maUser, ngayLap, tongTien, trangThai, diaChiGiaoHang, soDienThoai) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";
        try (
            Connection con = JDBCUtil.getConnection();
            PreparedStatement st = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)
        ) {
            st.setInt(1, t.getUser().getMaUser());
            st.setTimestamp(2, new java.sql.Timestamp(System.currentTimeMillis()));
            st.setDouble(3, t.getTongTien());
            st.setString(4, t.getTrangThai());
            st.setString(5, t.getDiaChiGiaoHang());
            st.setString(6, t.getSoDienThoai());

            st.executeUpdate();

            try (ResultSet rs = st.getGeneratedKeys()) {
                if (rs.next()) {
                    maDH = rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return maDH;
    }

    @Override
    public ArrayList<DonHang> selectAll() {
        ArrayList<DonHang> ds = new ArrayList<>();
        String sql = "SELECT * FROM DonHang ORDER BY ngayLap DESC";
        try (
            Connection con = JDBCUtil.getConnection();
            PreparedStatement st = con.prepareStatement(sql);
            ResultSet rs = st.executeQuery()
        ) {
            while (rs.next()) {
                // Lấy thông tin User
                User user = new UserDAO().selectById(new User(rs.getInt("maUser"), "", "", "", ""));

                DonHang dh = new DonHang(
                    rs.getInt("maDH"),
                    user,
                    rs.getDate("ngayLap"),
                    rs.getDouble("tongTien"),
                    rs.getString("trangThai"),
                    rs.getString("diaChiGiaoHang"),
                    rs.getString("soDienThoai")
                );
                ds.add(dh);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ds;
    }

    @Override
    public DonHang selectById(DonHang t) {
        DonHang dh = null;
        String sql = "SELECT * FROM DonHang WHERE maDH=?";
        try (
            Connection con = JDBCUtil.getConnection();
            PreparedStatement st = con.prepareStatement(sql)
        ) {
            st.setInt(1, t.getMaDH());
            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    User user = new UserDAO().selectById(new User(rs.getInt("maUser"), "", "", "", ""));
                    dh = new DonHang(
                        rs.getInt("maDH"),
                        user,
                        rs.getDate("ngayLap"),
                        rs.getDouble("tongTien"),
                        rs.getString("trangThai"),
                        rs.getString("diaChiGiaoHang"),
                        rs.getString("soDienThoai")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return dh;
    }

    //  Lấy danh sách đơn hàng của một người dùng cụ thể (Để làm trang Lịch sử mua hàng)
    public ArrayList<DonHang> selectByUser(int maUser) {
        ArrayList<DonHang> ds = new ArrayList<>();
        String sql = "SELECT * FROM DonHang WHERE maUser = ? ORDER BY ngayLap DESC";
        try (
            Connection con = JDBCUtil.getConnection();
            PreparedStatement st = con.prepareStatement(sql)
        ) {
            st.setInt(1, maUser);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                User user = new UserDAO().selectById(new User(rs.getInt("maUser"), "", "", "", ""));
                DonHang dh = new DonHang(
                    rs.getInt("maDH"),
                    user,
                    rs.getDate("ngayLap"),
                    rs.getDouble("tongTien"),
                    rs.getString("trangThai"),
                    rs.getString("diaChiGiaoHang"),
                    rs.getString("soDienThoai")
                );
                ds.add(dh);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ds;
    }

    @Override
    public int insert(DonHang t) {
        return insertAndReturnId(t) > 0 ? 1 : 0;
    }

    @Override
    public int update(DonHang t) {
        int ketQua = 0;
        String sql = "UPDATE DonHang SET trangThai=?, tongTien=?, diaChiGiaoHang=?, soDienThoai=? WHERE maDH=?";
        try (
            Connection con = JDBCUtil.getConnection();
            PreparedStatement st = con.prepareStatement(sql)
        ) {
            st.setString(1, t.getTrangThai());
            st.setDouble(2, t.getTongTien());
            st.setString(3, t.getDiaChiGiaoHang());
            st.setString(4, t.getSoDienThoai());
            st.setInt(5, t.getMaDH());

            ketQua = st.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ketQua;
    }

    @Override
    public int delete(DonHang t) {
        int rows = 0;
        // Bước 1: Xóa tất cả Chi tiết đơn hàng trước
        String sqlCT = "DELETE FROM ChiTietDonHang WHERE maDH = ?";
        // Bước 2: Xóa Đơn hàng
        String sqlDH = "DELETE FROM DonHang WHERE maDH = ?";

        try (Connection con = JDBCUtil.getConnection()) {
            con.setAutoCommit(false);

            try (PreparedStatement stCT = con.prepareStatement(sqlCT);
                 PreparedStatement stDH = con.prepareStatement(sqlDH)) {
                
                // Thực thi xóa chi tiết
                stCT.setInt(1, t.getMaDH());
                stCT.executeUpdate();

                // Thực thi xóa đơn hàng
                stDH.setInt(1, t.getMaDH());
                rows = stDH.executeUpdate();

                con.commit(); // Hoàn tất giao dịch
            } catch (SQLException e) {
                con.rollback(); // Nếu lỗi thì khôi phục lại dữ liệu
                e.printStackTrace();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rows;
    }
 // 1. Lấy tổng doanh thu (Theo kỳ hoặc khoảng ngày tự chọn)
    public double getDoanhThuTheoKy(String type, String startDate, String endDate) {
        double sum = 0;
        String sql = "";

        if (type.equals("custom") && startDate != null && endDate != null && !startDate.isEmpty() && !endDate.isEmpty()) {
            sql = "SELECT SUM(tongTien) FROM DonHang WHERE DATE(ngayLap) BETWEEN ? AND ?";
        } 
        else {
            if (type.equals("day")) sql = "SELECT SUM(tongTien) FROM DonHang WHERE DATE(ngayLap) = CURDATE()";
            else if (type.equals("week")) sql = "SELECT SUM(tongTien) FROM DonHang WHERE YEARWEEK(ngayLap, 1) = YEARWEEK(CURDATE(), 1)";
            else if (type.equals("month")) sql = "SELECT SUM(tongTien) FROM DonHang WHERE MONTH(ngayLap) = MONTH(CURDATE()) AND YEAR(ngayLap) = YEAR(CURDATE())";
            else if (type.equals("year")) sql = "SELECT SUM(tongTien) FROM DonHang WHERE YEAR(ngayLap) = YEAR(CURDATE())";
            else sql = "SELECT SUM(tongTien) FROM DonHang"; 
        }

        try (Connection con = JDBCUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            if (type.equals("custom") && startDate != null && endDate != null && !startDate.isEmpty() && !endDate.isEmpty()) {
                ps.setString(1, startDate);
                ps.setString(2, endDate);
            }

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) sum = rs.getDouble(1);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return sum;
    }

    // 2. Lấy danh sách đơn hàng (Theo kỳ hoặc khoảng ngày tự chọn)
    public ArrayList<DonHang> selectTheoKy(String type, String startDate, String endDate) {
        ArrayList<DonHang> ds = new ArrayList<>();
        String sql = "SELECT * FROM DonHang WHERE ";

        if (type.equals("custom") && startDate != null && endDate != null && !startDate.isEmpty() && !endDate.isEmpty()) {
            sql += "DATE(ngayLap) BETWEEN ? AND ?";
        } else {
            if (type.equals("day")) sql += "DATE(ngayLap) = CURDATE()";
            else if (type.equals("week")) sql += "YEARWEEK(ngayLap, 1) = YEARWEEK(CURDATE(), 1)";
            else if (type.equals("month")) sql += "MONTH(ngayLap) = MONTH(CURDATE()) AND YEAR(ngayLap) = YEAR(CURDATE())";
            else if (type.equals("year")) sql += "YEAR(ngayLap) = YEAR(CURDATE())";
            else sql += "1=1";
        }
        sql += " ORDER BY ngayLap DESC";

        try (Connection con = JDBCUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            if (type.equals("custom") && startDate != null && endDate != null && !startDate.isEmpty() && !endDate.isEmpty()) {
                ps.setString(1, startDate);
                ps.setString(2, endDate);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int maUser = rs.getInt("maUser");
                    User u = new UserDAO().selectById(new User(maUser, "", "", "", ""));
                    
                    DonHang dh = new DonHang(
                        rs.getInt("maDH"), u, rs.getDate("ngayLap"), 
                        rs.getDouble("tongTien"), rs.getString("trangThai"), 
                        rs.getString("diaChiGiaoHang"), rs.getString("soDienThoai")
                    );
                    ds.add(dh);
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
        return ds;
    }
    
    @Override public int insertAll(ArrayList<DonHang> arr) { return 0; }
    @Override public int deleteAll(ArrayList<DonHang> arr) { return 0; }
}