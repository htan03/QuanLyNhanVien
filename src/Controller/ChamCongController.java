/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.ChamCong;
import Model.NhanVien;
import Model_DAO.ChamCongDao;
import Model_DAO.NhanVienDao;
import java.util.Calendar;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 *
 * @author ADMIN
 */
public class ChamCongController {

    public static List<ChamCong> locChamCong(
            int thang,
            int nam,
            String tenNV // có thể là "Tất cả"
    ) {
        List<ChamCong> listCC = ChamCongDao.ListChamCong();
        List<NhanVien> listNV = NhanVienDao.ListNhanVien();
        return listCC.stream()
                .filter(cc -> {
                    // Lấy tháng và năm từ ngày chấm cônng
                    Calendar cal = Calendar.getInstance();
                    cal.setTime(cc.getDate());
                    int ccThang = cal.get(Calendar.MONTH) + 1; // Calendar.MONTH là 0-based
                    int ccNam = cal.get(Calendar.YEAR);
                    boolean dungThangNam = ccThang == thang && ccNam == nam;

                    // Tìm nhân viên có mã trùng
                    Optional<NhanVien> nvOpt = listNV.stream()
                            .filter(nv -> nv.getMaNV().equalsIgnoreCase(cc.getMaNhanVien()))
                            .findFirst();

                    // Nếu không tìm thấy thì bỏ qua
                    if (!nvOpt.isPresent()) {
                        return false;
                    }

                    // Nếu chọn "Tất cả" thì không lọc theo tên
                    boolean dungTen = tenNV.equals("Tất cả")
                            || nvOpt.get().getHoTen().equalsIgnoreCase(tenNV);

                    return dungThangNam && dungTen;
                })
                .collect(Collectors.toList());
    }

    // Hàm đếm số ngày công của một nhân viên 
    public static int soNgayCong(String maNV) {
        List<ChamCong> listCC = ChamCongDao.ListChamCong();
        int soNgayCong = 0;
        for (ChamCong items : listCC) {
            if (items.getMaNhanVien().equals(maNV)) {
                soNgayCong++;
            }
        }
        return soNgayCong;
    }

    public static int soNgayDiTre(String maNV) {
        int soNgayDiTre = 0;
        List<ChamCong> listCC = ChamCongDao.ListChamCong();
        for (ChamCong items : listCC) {
            if (items.getMaNhanVien().equals(maNV)) {
                if (items.getTrangThai() == 0) {
                    soNgayDiTre++;
                }
            }
        }
        return soNgayDiTre;
    }

}
