/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author ADMIN
 */
public class BangLuong {

    private NhanVien nhanVien;
    private int thang;
    private int soNgayCong;
    private int soNgayDiTre;
    private double tongLuong;

    public BangLuong(NhanVien nhanVien, int thang, int soNgayCong, int soNgayDiTre, double tongLuong) {
        this.nhanVien = nhanVien;
        this.thang = thang;
        this.soNgayCong = soNgayCong;
        this.soNgayDiTre = soNgayDiTre;
        this.tongLuong = tongLuong;
    }

    public BangLuong() {
    }

    public NhanVien getNhanVien() {
        return nhanVien;
    }

    public void setNhanVien(NhanVien nhanVien) {
        this.nhanVien = nhanVien;
    }

    public int getSoNgayCong() {
        return soNgayCong;
    }

    public void setSoNgayCong(int soNgayCong) {
        this.soNgayCong = soNgayCong;
    }

    public int getSoNgayDiTre() {
        return soNgayDiTre;
    }

    public void setSoNgayDiTre(int soNgayDiTre) {
        this.soNgayDiTre = soNgayDiTre;
    }

    public double getTongLuong() {
        return tongLuong;
    }

    public void setTongLuong(double tongLuong) {
        this.tongLuong = tongLuong;
    }

    public int getThang() {
        return thang;
    }

    public void setThang(int thang) {
        this.thang = thang;
    }
}
