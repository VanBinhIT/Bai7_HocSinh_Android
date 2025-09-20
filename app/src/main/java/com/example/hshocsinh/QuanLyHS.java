package com.example.hshocsinh;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class QuanLyHS {
    private final List<HSHocSinh> ds = new ArrayList<>();

    public void them(HSHocSinh hs) { ds.add(hs); }

    public List<HSHocSinh> tatCa() { return new ArrayList<>(ds); }

    public List<HSHocSinh> loc1985ThaiNguyen() {
        List<HSHocSinh> kq = new ArrayList<>();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        for (HSHocSinh hs : ds) {
            try {
                Date d = sdf.parse(hs.getThongTin().getNgaySinh());
                Calendar c = Calendar.getInstance();
                c.setTime(d);
                int year = c.get(Calendar.YEAR);
                String qq = hs.getThongTin().getQueQuan().trim().toLowerCase();
                if (year == 1985 && qq.contains("thái nguyên")) kq.add(hs);
            } catch (ParseException ignored) {}
        }
        return kq;
    }

    public List<HSHocSinh> locTheoLop(String lop) {
        String key = lop.trim().toLowerCase();
        List<HSHocSinh> kq = new ArrayList<>();
        for (HSHocSinh hs : ds) if (hs.getLop().trim().toLowerCase().equals(key)) kq.add(hs);
        return kq;
    }
}
