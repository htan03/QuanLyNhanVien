/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.NhanVien;
import Model_DAO.NhanVienDao;
import java.util.List;
import java.util.stream.Collectors;

/**
 *
 * @author ADMIN
 */
public class NhanVienController {
    // dùng filter stream để tìm kiếm tất cả các thuộc tính
    public static List<NhanVien> TimKiemNhanVien(String tuKhoa) {
        String key = tuKhoa.toLowerCase();
        List<NhanVien> list =  NhanVienDao.ListNhanVien();  
        return list.stream() 
                .filter(nv ->
                 nv.getMaNV().toLowerCase().contains(key) ||
                 nv.getHoTen().toLowerCase().contains(key) ||
                 nv.getGioiTinh().toLowerCase().contains(key) ||
                 nv.getSdt().toLowerCase().contains(key) ||
                 nv.getSdt().toLowerCase().contains(key) ||
                 String.valueOf(nv.getLuongCoBan()).toLowerCase().contains(key) ||
                         
                 nv.getPhongBan().getMaPhongBan().toLowerCase().contains(key) ||
                 nv.getPhongBan().getTenPhongBan().toLowerCase().contains(key) ||
                 nv.getPhongBan().getMoTa().toLowerCase().contains(key) ||
                         
                 nv.getChucVu().getMaChucVu().toLowerCase().contains(key) ||
                 nv.getChucVu().getTenChucVu().toLowerCase().contains(key) ||
                 String.valueOf(nv.getChucVu().getHeSoLuong()).toLowerCase().contains(key))
                .collect(Collectors.toList());
    }
}
