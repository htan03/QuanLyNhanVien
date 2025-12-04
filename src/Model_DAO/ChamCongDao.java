package Model_DAO;

import Model.ChamCong;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class ChamCongDao {

    public static List<ChamCong> ListChamCong() {
        List<ChamCong> listcc = new ArrayList<>();
        try {
            Connection conn = DBConnect.getConnection();
            String sql = "SELECT * FROM ChamCong";
            Statement stm = conn.createStatement();
            ResultSet rs = stm.executeQuery(sql);
            while (rs.next()) {
                String maChamCong = rs.getString("MaChamCong");
                String maNhanVien = rs.getString("MaNhanVien");
                Date date = rs.getDate("Ngay");
                int trangThai = rs.getInt("TrangThai");
                listcc.add(new ChamCong(maChamCong, maNhanVien, date, trangThai));
            }
            rs.close();
            stm.close();
            conn.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return listcc;
    }

    public static int ThemChamCong(ChamCong cc) {
        int rows;
        //Return 0: chấm công thất bại
        //Return 1: chấm công thành công 
        //Return 2: đã chấm công rồi, không chấm công được nữa
        Connection conn = DBConnect.getConnection();
        String checkSql = "SELECT 1 FROM ChamCong WHERE MaNhanVien = ? AND Ngay = ?";
        String insertSql = "INSERT INTO ChamCong (MaNhanVien, Ngay, TrangThai) VALUES (?, ?, ?)";
        try (PreparedStatement stm = conn.prepareStatement(checkSql)) {
            stm.setString(1, cc.getMaNhanVien());
            stm.setDate(2, new java.sql.Date(cc.getDate().getTime()));
            ResultSet rs = stm.executeQuery();
            if (rs.next()) {

                return 2;
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        try (PreparedStatement stm = conn.prepareStatement(insertSql)) {
            stm.setString(1, cc.getMaNhanVien());
            stm.setDate(2, new java.sql.Date(cc.getDate().getTime()));
            stm.setInt(3, cc.getTrangThai());
            rows = stm.executeUpdate();
            if (rows > 0) {
                return 1;
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return 0;
    }

    public static List<Object[]> loadChamCongHomNay() {
        List<Object[]> list = new ArrayList<>();
        try {
            Connection conn = DBConnect.getConnection();
            String sql = "SELECT nv.MaNhanVien, nv.HoTen, cc.Ngay, "
                    + "CASE cc.TrangThai WHEN 1 THEN N'Đúng giờ' ELSE N'Đi trễ' END AS TrangThai "
                    + "FROM ChamCong cc "
                    + "JOIN NhanVien nv ON cc.MaNhanVien = nv.MaNhanVien "
                    + "WHERE CONVERT(DATE, cc.Ngay) = CONVERT(DATE, GETDATE())";
            Statement stm = conn.createStatement();
            ResultSet rs = stm.executeQuery(sql);
            while (rs.next()) {
                String maNV = rs.getString("MaNhanVien");
                String hoTen = rs.getString("HoTen");
                String ngay = rs.getString("Ngay");
                String trangThai = rs.getString("TrangThai");

                list.add(new Object[]{maNV, hoTen, ngay, trangThai});
            }
            rs.close();
            stm.close();
            conn.close();
        } catch (SQLException e) {
            System.out.println("Lỗi loadChamCongHomNay: " + e.getMessage());
        }
        return list;
    }

    public static int soLuongChamCongHomNay() {
        int count = 0;
        try {
            Connection conn = DBConnect.getConnection();
            String sql = "SELECT COUNT(*) FROM ChamCong WHERE CONVERT(DATE, Ngay) = CONVERT(DATE, GETDATE())";
            Statement stm = conn.createStatement();
            ResultSet rs = stm.executeQuery(sql);
            if (rs.next()) {
                count = rs.getInt(1);
            }
            rs.close();
            stm.close();
            conn.close();
        } catch (SQLException e) {
            System.out.println("Lỗi tongSoLuongChamCongHomNay: " + e.getMessage());
        }
        return count;
    }

    public static int soLuongDiTreHomNay() {
        int count = 0;
        try {
            Connection conn = DBConnect.getConnection();
            String sql = "SELECT COUNT(*) FROM ChamCong WHERE CONVERT(DATE, Ngay) = CONVERT(DATE, GETDATE()) AND TrangThai = 0";
            Statement stm = conn.createStatement();
            ResultSet rs = stm.executeQuery(sql);
            if (rs.next()) {
                count = rs.getInt(1);
            }
            rs.close();
            stm.close();
            conn.close();
        } catch (SQLException e) {
            System.out.println("Lỗi soLuongDiTreHomNay: " + e.getMessage());
        }
        return count;
    }
}
