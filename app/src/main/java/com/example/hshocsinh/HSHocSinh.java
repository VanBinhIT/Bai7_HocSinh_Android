package com.example.hshocsinh;

public class HSHocSinh {
    private Nguoi thongTin;
    private String lop;
    private String khoaHoc;
    private String kyHoc;

    public HSHocSinh(Nguoi thongTin, String lop, String khoaHoc, String kyHoc) {
        this.thongTin = thongTin;
        this.lop = lop;
        this.khoaHoc = khoaHoc;
        this.kyHoc = kyHoc;
    }

    public Nguoi getThongTin() { return thongTin; }
    public String getLop() { return lop; }

    @Override
    public String toString() {
        return thongTin.toString() + " | Lớp: " + lop + " | Khóa: " + khoaHoc + " | Kỳ: " + kyHoc;
    }
}
