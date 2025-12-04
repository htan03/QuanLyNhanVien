/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model_DAO.TaiKhoanDao;
import Model.TaiKhoan;
import java.util.List;
import java.util.stream.Collectors;

/**
 *
 * @author ADMIN
 */
public class TaiKhoanController {

    public static List<TaiKhoan> TimKiemTaiKhoan(String tuKhoa) {
        String key = tuKhoa.toLowerCase();
        List<TaiKhoan> list =  TaiKhoanDao.ListTaiKhoan();  
        return list.stream() 
                .filter(tk ->
                 tk.getMaNhanVien().toLowerCase().contains(key)||
                 tk.getMaTaiKhoan().toLowerCase().contains(key) ||
                 tk.getTenDangNhap().toLowerCase().contains(key) ||
                 tk.getVaiTro().toLowerCase().contains(key))
                .collect(Collectors.toList());
    }
    //Hàm kiểm tra đăng nhập, trả về đối tượng tài khoản
//    public static TaiKhoan KiemTraDangNhap(String tenDN, String mk) {
//        for (TaiKhoan tk : TaiKhoanDao.ListTaiKhoan()) {
//            if (tenDN.equals(tk.getTenDangNhap()) && mk.equals(tk.getMatKhau())) {
//                System.out.println("Dung ten roi");
//                return tk;
//            }
//        }
//        return null;
//    }
}
