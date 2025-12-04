package Model_DAO;

import Model.ChucVu;
import Model.NhanVien;
import Model.PhongBan;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class NhanVienDao {

    // Hàm đọc danh sách nhân viên
    public static List<NhanVien> ListNhanVien() {
        List<NhanVien> listNV = new ArrayList();
        try {
            Connection conn = DBConnect.getConnection();
            String sql = "SELECT \n"
                    + "    nv.MaNhanVien,\n"
                    + "    nv.HoTen,\n"
                    + "    nv.GioiTinh,\n"
                    + "    nv.SoDienThoai,\n"
                    + "    nv.LuongCoBan,\n"
                    + "    \n"
                    + "    pb.MaPhongBan,\n"
                    + "    pb.TenPhongBan,\n"
                    + "    pb.MoTa,\n"
                    + "\n"
                    + "    cv.MaChucVu,\n"
                    + "    cv.TenChucVu,\n"
                    + "    cv.HeSoLuong\n"
                    + "\n"
                    + "FROM NhanVien nv\n"
                    + "JOIN PhongBan pb ON nv.MaPhongBan = pb.MaPhongBan\n"
                    + "JOIN ChucVu cv ON nv.MaChucVu = cv.MaChucVu;";
            Statement stm = conn.createStatement();
            ResultSet rs = stm.executeQuery(sql);
            while (rs.next()) {
                // lấy data nhân viên
                String maNV = rs.getString("MaNhanVien");
                String tenNV = rs.getString("HoTen");
                String gioiTinh = rs.getString("GioiTinh");
                String sdt = rs.getString("SoDienThoai");
                double luongCB = rs.getDouble("LuongCoBan");
                // lấy data phòng ban 
                String maPB = rs.getString("MaPhongBan");
                String tenPB = rs.getString("TenPhongBan");
                String moTa = rs.getString("MoTa");
                PhongBan pb = new PhongBan(maPB, tenPB, moTa);
                // lấy data chức vụ 
                String maCV = rs.getString("MaChucVu");
                String tenCV = rs.getString("TenChucVu");
                float hsl = rs.getFloat("HeSoLuong");
                ChucVu cv = new ChucVu(maCV, tenCV, hsl);
                //add data vào list 
                listNV.add(new NhanVien(maNV, tenNV, gioiTinh, sdt, pb, cv, luongCB));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return listNV;
    }

    // Hàm thêm nhân viên 
    public static boolean ThemNhanVien(NhanVien nv) {
        try {
            Connection conn = DBConnect.getConnection();
            String sql = "INSERT INTO NhanVien (MaNhanVien, HoTen, GioiTinh, SoDienThoai, MaPhongBan, MaChucVu, LuongCoBan) "
                    + "VALUES(?,?,?,?,?,?,?)";
            PreparedStatement stm = conn.prepareStatement(sql);
            stm.setString(1, nv.getMaNV());
            stm.setString(2, nv.getHoTen());
            stm.setString(3, nv.getGioiTinh());
            stm.setString(4, nv.getSdt());
            stm.setString(5, nv.getPhongBan().getMaPhongBan());
            stm.setString(6, nv.getChucVu().getMaChucVu());
            stm.setDouble(7, nv.getLuongCoBan());
            int rows = stm.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return false;
    }

    //Hàm xóa nhân viên 
    public static boolean XoaNhanVien(String maNhanVien) {
        try {
            Connection conn = DBConnect.getConnection();

            // Xóa dữ liệu liên quan ở các bảng phụ trước (ChamCong, DonNghiPhep, ...)
            String deleteChamCong = "DELETE FROM ChamCong WHERE MaNhanVien = ?";

            PreparedStatement stmtChamCong = conn.prepareStatement(deleteChamCong);
            stmtChamCong.setString(1, maNhanVien);
            stmtChamCong.executeUpdate();

            // Bây giờ mới xóa nhân viên
            String sql = "DELETE FROM NhanVien WHERE MaNhanVien = ?";
            PreparedStatement stm = conn.prepareStatement(sql);
            stm.setString(1, maNhanVien);
            int rows = stm.executeUpdate();

            // Đóng statement
            stmtChamCong.close();
            stm.close();
            conn.close();

            return rows > 0;

        } catch (SQLException e) {
            System.out.println("Lỗi khi xóa nhân viên: " + e.getMessage());
            return false;
        }
    }

    //Hàm sửa nhân viên 
    public static boolean SuaNhanVien(NhanVien nv) {
        String sql;
        boolean hasGender = nv.getGioiTinh() != null && !nv.getGioiTinh().isEmpty();

        if (hasGender) {
            sql = "UPDATE NhanVien SET "
                    + "HoTen = ?, "
                    + "GioiTinh = ?, "
                    + "SoDienThoai = ?, "
                    + "MaPhongBan = ?, "
                    + "MaChucVu = ?, "
                    + "LuongCoBan = ? "
                    + "WHERE MaNhanVien = ?";
        } else {
            sql = "UPDATE NhanVien SET "
                    + "HoTen = ?, "
                    + "SoDienThoai = ?, "
                    + "MaPhongBan = ?, "
                    + "MaChucVu = ?, "
                    + "LuongCoBan = ? "
                    + "WHERE MaNhanVien = ?";
        }

        try {
            Connection conn = DBConnect.getConnection();
            PreparedStatement stm = conn.prepareStatement(sql);

            int index = 1;
            stm.setString(index++, nv.getHoTen());

            if (hasGender) {
                stm.setString(index++, nv.getGioiTinh());
            }

            stm.setString(index++, nv.getSdt());
            stm.setString(index++, nv.getPhongBan().getMaPhongBan());
            stm.setString(index++, nv.getChucVu().getMaChucVu());
            stm.setDouble(index++, nv.getLuongCoBan());
            stm.setString(index, nv.getMaNV());

            int rows = stm.executeUpdate();

            stm.close();
            conn.close();

            return rows > 0;

        } catch (SQLException e) {
            System.out.println("Lỗi cập nhật nhân viên: " + e.getMessage());
            return false;
        }
    }

    public static NhanVien getNhanVienTheoMa(String maNV) {
        NhanVien nv = null;
        try {
            Connection conn = DBConnect.getConnection();
            String sql = "SELECT nv.*, pb.TenPhongBan, pb.MoTa, cv.TenChucVu, cv.HeSoLuong "
                    + "FROM NhanVien nv "
                    + "JOIN PhongBan pb ON nv.MaPhongBan = pb.MaPhongBan "
                    + "JOIN ChucVu cv ON nv.MaChucVu = cv.MaChucVu "
                    + "WHERE nv.MaNhanVien = ?";
            PreparedStatement stm = conn.prepareStatement(sql);
            stm.setString(1, maNV);
            ResultSet rs = stm.executeQuery();
            if (rs.next()) {
                String tenNV = rs.getString("HoTen");
                String gioiTinh = rs.getString("GioiTinh");
                String sdt = rs.getString("SoDienThoai");
                double luongCB = rs.getDouble("LuongCoBan");

                PhongBan pb = new PhongBan(
                        rs.getString("MaPhongBan"),
                        rs.getString("TenPhongBan"),
                        rs.getString("MoTa")
                );

                ChucVu cv = new ChucVu(
                        rs.getString("MaChucVu"),
                        rs.getString("TenChucVu"),
                        rs.getFloat("HeSoLuong")
                );

                nv = new NhanVien(maNV, tenNV, gioiTinh, sdt, pb, cv, luongCB);
            }
            rs.close();
            stm.close();
            conn.close();
        } catch (SQLException e) {
            System.out.println("Lỗi lấy thông tin nhân viên: " + e.getMessage());
        }
        return nv;
    }
}
