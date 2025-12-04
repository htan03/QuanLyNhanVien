package Model;

import java.util.Date;

public class ChamCong {
    private String maChamCong;
    private String maNhanVien;
    private Date date;

    public String getMaNhanVien() {
        return maNhanVien;
    }

    public void setMaNhanVien(String maNhanVien) {
        this.maNhanVien = maNhanVien;
    }
    private int trangThai;

    public String getMaChamCong() {
        return maChamCong;
    }

    public void setMaChamCong(String maChamCong) {
        this.maChamCong = maChamCong;
    }


    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public int getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(int trangThai) {
        this.trangThai = trangThai;
    }

     public ChamCong(String maChamCong, String maNhanvien, Date date, int trangThai) {
        this.maChamCong = maChamCong;
        this.maNhanVien = maNhanvien;
        this.date = date;
        this.trangThai = trangThai;
    }

    public ChamCong() {
    }
        public ChamCong(String maNhanvien, Date date, int trangThai) {
        this.maNhanVien = maNhanvien;
        this.date = date;
        this.trangThai = trangThai;
    }
    
}
