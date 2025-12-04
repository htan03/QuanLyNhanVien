/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model_DAO;

import Model.PhongBan;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ADMIN
 */
public class PhongBanDao {

    public static List<PhongBan> ListPhongBan() {
        List<PhongBan> listpb = new ArrayList<>();
        try {
            Connection conn = DBConnect.getConnection();
            String sql = "SELECT * FROM PhongBan";
            Statement stm = conn.createStatement();
            ResultSet rs = stm.executeQuery(sql);
            while (rs.next()) {
                String maPhongBan = rs.getString("MaPhongBan");
                String tenPhongBan = rs.getString("TenPhongBan");
                String moTa = rs.getString("MoTa");
                listpb.add(new PhongBan(maPhongBan, tenPhongBan, moTa));
            }
            rs.close();
            stm.close();
            conn.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return listpb;
    }

    public static boolean ThemPhongBan(PhongBan pb) {
        String sql = "INSERT INTO PhongBan (MaPhongBan, TenPhongBan, MoTa) VALUES (?, ?, ?)";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, pb.getMaPhongBan());
            ps.setString(2, pb.getTenPhongBan());
            ps.setString(3, pb.getMoTa());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public static boolean XoaPhongBan(String maPhongBan) {
        String sql = "DELETE FROM PhongBan WHERE MaPhongBan = ?";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, maPhongBan);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public static boolean SuaPhongBan(PhongBan pb) {
        String sql = "UPDATE PhongBan SET TenPhongBan = ?, MoTa = ? WHERE MaPhongBan = ?";
        try (Connection conn = DBConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, pb.getTenPhongBan());
            ps.setString(2, pb.getMoTa());
            ps.setString(3, pb.getMaPhongBan());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
}
