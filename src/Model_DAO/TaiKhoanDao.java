/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model_DAO;

import Model.TaiKhoan;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ADMIN
 */
public class TaiKhoanDao {

    public static List<TaiKhoan> ListTaiKhoan() {
        List<TaiKhoan> listtk = new ArrayList<>();
        try {
            Connection conn = DBConnect.getConnection();
            String sql = "SELECT * FROM TaiKhoan";
            Statement stm = conn.createStatement();
            ResultSet rs = stm.executeQuery(sql);
            while (rs.next()) {
                String maTk = rs.getString("MaTaiKhoan");
                String maNV = rs.getString("MaNhanVien");
                String tenDN = rs.getString("TenDangNhap");
                String matKhau = rs.getString("MatKhau");
                String vaiTro = rs.getString("VaiTro");
                listtk.add(new TaiKhoan(maTk, maNV, tenDN, matKhau, vaiTro));
            }
            rs.close();
            stm.close();
            conn.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return listtk;
    }

    public static void ThemTaiKhoan(TaiKhoan tk) {
        try {
            Connection conn = DBConnect.getConnection();
            String sql = "INSERT INTO TaiKhoan (MaTaiKhoan, MaNhanVien, TenDangNhap, MatKhau, VaiTro) "
                    + "VALUES ('" + tk.getMaTaiKhoan() + "', '" + tk.getMaNhanVien() + "', '" + tk.getTenDangNhap() + "', '" + tk.getMatKhau() + "', 'NhanVien')";
            Statement stm = conn.createStatement();
            stm.executeUpdate(sql);
            stm.close();
            conn.close();
        } catch (SQLException e) {
            System.out.println("Lỗi thêm tài khoản: " + e.getMessage());
        }
    }

    public static void XoaTaiKhoanTheoMaNV(String maNV) {
        try {
            Connection conn = DBConnect.getConnection();
            String sql = "DELETE FROM TaiKhoan WHERE MaNhanVien = '" + maNV + "'";
            Statement stm = conn.createStatement();
            stm.executeUpdate(sql);
            stm.close();
            conn.close();
        } catch (SQLException e) {
            System.out.println("Lỗi khi xóa tài khoản: " + e.getMessage());
        }
    }

    public static TaiKhoan getTaiKhoanTheoMaNV(String maNV) {
        TaiKhoan tk = null;
        try {
            Connection conn = DBConnect.getConnection();
            String sql = "SELECT * FROM TaiKhoan WHERE MaNhanVien = '" + maNV + "'";
            Statement stm = conn.createStatement();
            ResultSet rs = stm.executeQuery(sql);
            if (rs.next()) {
                String maTk = rs.getString("MaTaiKhoan");
                String tenDN = rs.getString("TenDangNhap");
                String matKhau = rs.getString("MatKhau");
                String vaiTro = rs.getString("VaiTro");
                tk = new TaiKhoan(maTk, maNV, tenDN, matKhau, vaiTro);
            }
            rs.close();
            stm.close();
            conn.close();
        } catch (SQLException e) {
            System.out.println("Lỗi lấy tài khoản: " + e.getMessage());
        }
        return tk;
    }

    public static boolean SuaTaiKhoan(TaiKhoan tk) {
        try {
            Connection conn = DBConnect.getConnection();

            // Escape dấu nháy đơn (') trong dữ liệu
            String tenDN = tk.getTenDangNhap().replace("'", "''");
            String matKhau = tk.getMatKhau().replace("'", "''");
            String maNV = tk.getMaNhanVien().replace("'", "''");

            String sql = "UPDATE TaiKhoan SET TenDangNhap = '" + tenDN + "', MatKhau = '" + matKhau + "' "
                    + "WHERE MaNhanVien = '" + maNV + "'";

            Statement stm = conn.createStatement();
            int rows = stm.executeUpdate(sql);

            stm.close();
            conn.close();

            return rows > 0;

        } catch (SQLException e) {
            System.out.println("Lỗi cập nhật tài khoản: " + e.getMessage());
            return false;
        }
    }

    public static TaiKhoan dangNhap(String tenDangNhap, String matKhau) {
        TaiKhoan tk = null;
        try {
            Connection conn = DBConnect.getConnection();
            String sql = "SELECT * FROM TaiKhoan WHERE TenDangNhap = '" + tenDangNhap + "' AND MatKhau = '" + matKhau + "'";
            Statement stm = conn.createStatement();
            ResultSet rs = stm.executeQuery(sql);
            if (rs.next()) {
                String maTK = rs.getString("MaTaiKhoan");
                String maNV = rs.getString("MaNhanVien");
                String vaiTro = rs.getString("VaiTro");
                tk = new TaiKhoan(maTK, maNV, tenDangNhap, matKhau, vaiTro);
            }
            rs.close();
            stm.close();
            conn.close();
        } catch (SQLException e) {
            System.out.println("Lỗi đăng nhập: " + e.getMessage());
        }
        return tk;
    }
}
