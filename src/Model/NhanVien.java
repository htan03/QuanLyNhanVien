/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Model;


/**
 *
 * @author ADMIN
 */
public class NhanVien {
    private String maNhanVien;
    private String hoTen;
    private String gioiTinh;
    private String sdt;
    private PhongBan phongBan; 
    private ChucVu chucVu;
    private double luongCoBan;

    public String getMaNV() {
        return maNhanVien;
    }

    public void setMaNV(String maNV) {
        this.maNhanVien = maNV;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getGioiTinh() {
        return gioiTinh;
    }

    public void setGioiTinh(String gioiTinh) {
        this.gioiTinh = gioiTinh;
    }


    public String getSdt() {
        return sdt;
    }

    public void setSdt(String sdt) {
        this.sdt = sdt;
    }


    public PhongBan getPhongBan() {
        return phongBan;
    }

    public void setPhongBan(PhongBan phongBan) {
        this.phongBan = phongBan;
    }

    public ChucVu getChucVu() {
        return chucVu;
    }

    public void setChucVu(ChucVu chucVu) {
        this.chucVu = chucVu;
    }

    public double getLuongCoBan() {
        return luongCoBan;
    }

    public void setLuongCoBan(double luongCoBan) {
        this.luongCoBan = luongCoBan;
    }

    public NhanVien() {
    }

    public NhanVien(String maNV, String hoTen, String gioiTinh, String sdt, PhongBan phongBan, ChucVu chucVu, double luong) {
        this.maNhanVien = maNV;
        this.hoTen = hoTen;
        this.gioiTinh = gioiTinh;
        this.sdt = sdt;
        this.phongBan = phongBan;
        this.chucVu = chucVu;
        this.luongCoBan = luong;
    }

    public NhanVien(String maNhanVien) {
        this.maNhanVien = maNhanVien;
    }
}
