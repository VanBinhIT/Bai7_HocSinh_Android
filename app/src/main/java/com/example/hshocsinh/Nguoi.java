package com.example.hshocsinh;

public class Nguoi {
    private String hoTen;
    private String ngaySinh;   // dd/MM/yyyy
    private String queQuan;

    public Nguoi(String hoTen, String ngaySinh, String queQuan) {
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.queQuan = queQuan;
    }

    public String getNgaySinh() { return ngaySinh; }
    public String getQueQuan() { return queQuan; }

    @Override
    public String toString() {
        return "Họ tên: " + hoTen + " | Ngày sinh: " + ngaySinh + " | Quê quán: " + queQuan;
    }
}
