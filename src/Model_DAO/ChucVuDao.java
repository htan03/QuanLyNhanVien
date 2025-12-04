/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model_DAO;

import Model.ChucVu;
import java.util.List;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

/**
 *
 * @author ADMIN
 */
public class ChucVuDao {

    public static List<ChucVu> ListChucVu() {
        List<ChucVu> listcv = new ArrayList<>();
        try {
            Connection conn = DBConnect.getConnection();
            String sql = "SELECT * FROM ChucVu";
            Statement stm = conn.createStatement();
            ResultSet rs = stm.executeQuery(sql);
            while (rs.next()) {
                String maChucVu = rs.getString("MaChucVu");
                String tenChucVu = rs.getString("TenChucVu");
                float heSoLuong = rs.getFloat("HeSoLuong");
                listcv.add(new ChucVu(maChucVu, tenChucVu, heSoLuong));
            }
            rs.close();
            stm.close();
            conn.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return listcv;
    }
}
