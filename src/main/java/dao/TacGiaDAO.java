package dao;

import java.sql.*;
import java.util.ArrayList;
import model.TacGia;

public class TacGiaDAO implements DAOInterface<TacGia> {

    @Override
    public ArrayList<TacGia> selectAll() {
        ArrayList<TacGia> ketQua = new ArrayList<>();
        String sql = "SELECT * FROM TacGia";

        try (Connection con = JDBCUtil.getConnection();
             PreparedStatement st = con.prepareStatement(sql);
             ResultSet rs = st.executeQuery()) {

            while (rs.next()) {
                int maTG = rs.getInt("maTG");
                String tenTG = rs.getString("tenTG");
                Date ngaySinh = rs.getDate("ngaySinh");
                String tieuSu = rs.getString("tieuSu");
                String anhTacGia = rs.getString("anhTacGia");

                TacGia tg = new TacGia(maTG, tenTG, ngaySinh, tieuSu, anhTacGia);
                ketQua.add(tg);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ketQua;
    }

    @Override
    public TacGia selectById(TacGia t) {
        TacGia ketQua = null;
        String sql = "SELECT * FROM TacGia WHERE maTG = ?";

        try (Connection con = JDBCUtil.getConnection();
             PreparedStatement st = con.prepareStatement(sql)) {

            st.setInt(1, t.getMaTG());
            ResultSet rs = st.executeQuery();

            if (rs.next()) {
                int maTG = rs.getInt("maTG");
                String tenTG = rs.getString("tenTG");
                Date ngaySinh = rs.getDate("ngaySinh");
                String tieuSu = rs.getString("tieuSu");
                String anhTacGia = rs.getString("anhTacGia");

                ketQua = new TacGia(maTG, tenTG, ngaySinh, tieuSu, anhTacGia);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ketQua;
    }

    @Override
    public int insert(TacGia t) {
        int ketQua = 0;
        // maTG tự tăng nên không cần chèn vào
        String sql = "INSERT INTO TacGia (tenTG, ngaySinh, tieuSu, anhTacGia) VALUES (?, ?, ?, ?)";

        try (Connection con = JDBCUtil.getConnection();
             PreparedStatement st = con.prepareStatement(sql)) {

            st.setString(1, t.getTenTG());
            st.setDate(2, t.getNgaySinh());
            st.setString(3, t.getTieuSu());
            st.setString(4, t.getAnhTacGia());

            ketQua = st.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ketQua;
    }

    @Override
    public int update(TacGia t) {
        int ketQua = 0;
        String sql = "UPDATE TacGia SET tenTG = ?, ngaySinh = ?, tieuSu = ?, anhTacGia = ? WHERE maTG = ?";

        try (Connection con = JDBCUtil.getConnection();
             PreparedStatement st = con.prepareStatement(sql)) {

            st.setString(1, t.getTenTG());
            st.setDate(2, t.getNgaySinh());
            st.setString(3, t.getTieuSu());
            st.setString(4, t.getAnhTacGia());
            st.setInt(5, t.getMaTG());

            ketQua = st.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ketQua;
    }

    @Override
    public int delete(TacGia t) {
        int ketQua = 0;
        String sql = "DELETE FROM TacGia WHERE maTG = ?";

        try (Connection con = JDBCUtil.getConnection();
             PreparedStatement st = con.prepareStatement(sql)) {

            st.setInt(1, t.getMaTG());
            ketQua = st.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ketQua;
    }

    @Override
    public int insertAll(ArrayList<TacGia> arr) {
        int dem = 0;
        for (TacGia tg : arr) dem += insert(tg);
        return dem;
    }

    @Override
    public int deleteAll(ArrayList<TacGia> arr) {
        int dem = 0;
        for (TacGia tg : arr) dem += delete(tg);
        return dem;
    }
}