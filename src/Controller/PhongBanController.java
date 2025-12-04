/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.PhongBan;
import Model_DAO.PhongBanDao;
import java.util.List;
import java.util.stream.Collectors;

/**
 *
 * @author m16
 */
public class PhongBanController {
    public static List<PhongBan> TimKiemPhongBan(String tuKhoa) {
        String key = tuKhoa.toLowerCase();
        List<PhongBan> list =  PhongBanDao.ListPhongBan();  
        return list.stream() 
                .filter(pb ->
                 pb.getMaPhongBan().toLowerCase().contains(key)||
                 pb.getTenPhongBan().toLowerCase().contains(key) ||
                 pb.getMoTa().toLowerCase().contains(key))
                .collect(Collectors.toList());
    }
}
