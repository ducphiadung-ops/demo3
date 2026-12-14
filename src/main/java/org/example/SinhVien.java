package org.example;

public class SinhVien {
    private String maSV;
    private String tenSv;

    public String getMaSV() {
        return maSV;
    }

    public void setMaSV(String maSV) {
        this.maSV = maSV;
    }

    public String getTenSv() {
        return tenSv;
    }

    public void setTenSv(String tenSv) {
        this.tenSv = tenSv;
    }

    public int getTuoi() {
        return tuoi;
    }

    public void setTuoi(int tuoi) {
        this.tuoi = tuoi;
    }

    public float getDiemTrungBinh() {
        return diemTrungBinh;
    }

    public void setDiemTrungBinh(float diemTrungBinh) {
        this.diemTrungBinh = diemTrungBinh;
    }

    public int getHocKy() {
        return hocKy;
    }

    public void setHocKy(int hocKy) {
        this.hocKy = hocKy;
    }

    public String getChuyenNganh() {
        return chuyenNganh;
    }

    public void setChuyenNganh(String chuyenNganh) {
        this.chuyenNganh = chuyenNganh;
    }

    public SinhVien(String maSV, String tenSv, int tuoi, float diemTrungBinh, int hocKy, String chuyenNganh) {
        this.maSV = maSV;
        this.tenSv = tenSv;
        this.tuoi = tuoi;
        this.diemTrungBinh = diemTrungBinh;
        this.hocKy = hocKy;
        this.chuyenNganh = chuyenNganh;
    }

    private int tuoi;
    private float diemTrungBinh;
    private int hocKy;
    private String chuyenNganh;
}
