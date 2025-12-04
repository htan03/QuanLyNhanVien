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
public class ChucVu {
      private String maChucVu;
      private String tenChucVu;
      private float heSoLuong;

    public String getMaChucVu() {
        return maChucVu;
    }

    public void setMaChucVu(String maChucVu) {
        this.maChucVu = maChucVu;
    }

    public String getTenChucVu() {
        return tenChucVu;
    }

    public void setTenChucVu(String tenChucVu) {
        this.tenChucVu = tenChucVu;
    }

    public float getHeSoLuong() {
        return heSoLuong;
    }

    public void setHeSoLuong(float heSoLuong) {
        this.heSoLuong = heSoLuong;
    }

    public ChucVu() {
    }

    public ChucVu(String maChucVu, String tenChucVu, float heSoLuong) {
        this.maChucVu = maChucVu;
        this.tenChucVu = tenChucVu;
        this.heSoLuong = heSoLuong;
    }
}
