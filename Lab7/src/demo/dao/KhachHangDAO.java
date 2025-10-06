package demo.dao;

import demo.Db;
import demo.model.KhachHang;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class KhachHangDAO {

    // Lấy tất cả khách hàng
    public List<KhachHang> findAll() {
        String sql = "SELECT MaKH, TenKH, NamSinh, MaNhom FROM KhachHang ORDER BY MaKH";
        List<KhachHang> list = new ArrayList<>();
        try (Connection con = Db.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new KhachHang(
                        rs.getString("MaKH").trim(),
                        rs.getNString("TenKH"),
                        (Integer) rs.getObject("NamSinh"),
                        rs.getString("MaNhom")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi truy vấn KhachHang", e);
        }
        return list;
    }

    // Thêm khách hàng
    public int insert(KhachHang kh) {
        String sql = "INSERT INTO KhachHang(MaKH, TenKH, NamSinh, MaNhom) VALUES (?,?,?,?)";
        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, kh.getMaKH());
            ps.setNString(2, kh.getTenKH());
            if (kh.getNamSinh() == null)
                ps.setNull(3, Types.INTEGER);
            else
                ps.setInt(3, kh.getNamSinh());
            ps.setString(4, kh.getMaNhom());
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi thêm KhachHang", e);
        }
    }

    // Sửa thông tin khách hàng
    public int update(KhachHang kh) {
        String sql = "UPDATE KhachHang SET TenKH=?, NamSinh=?, MaNhom=? WHERE MaKH=?";
        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setNString(1, kh.getTenKH());
            if (kh.getNamSinh() == null)
                ps.setNull(2, Types.INTEGER);
            else
                ps.setInt(2, kh.getNamSinh());
            ps.setString(3, kh.getMaNhom());
            ps.setString(4, kh.getMaKH());
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi cập nhật KhachHang", e);
        }
    }

    // Xóa khách hàng theo MaKH
    public int delete(String maKH) {
        String sql = "DELETE FROM KhachHang WHERE MaKH=?";
        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, maKH);
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi xóa KhachHang", e);
        }
    }
}
