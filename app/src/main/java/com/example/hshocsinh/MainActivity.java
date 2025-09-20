package com.example.hshocsinh;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;
import java.util.*;

public class MainActivity extends AppCompatActivity {
    private QuanLyHS ql103;
    private EditText edtHoTen103, edtNgaySinh103, edtQueQuan103, edtLop103, edtKhoaHoc103, edtKyHoc103;
    private EditText edtLopLoc103;
    private Button btnThem103, btnLoc1985TN103, btnLocLop103, btnAll103;
    private TextView tvTieuDe103;
    private ListView lvHS103;
    private ArrayAdapter<String> adapter103;
    private final List<String> dsStr103 = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ql103 = new QuanLyHS();

        edtHoTen103 = findViewById(R.id.edtHoTen103);
        edtNgaySinh103 = findViewById(R.id.edtNgaySinh103);
        edtQueQuan103 = findViewById(R.id.edtQueQuan103);
        edtLop103 = findViewById(R.id.edtLop103);
        edtKhoaHoc103 = findViewById(R.id.edtKhoaHoc103);
        edtKyHoc103 = findViewById(R.id.edtKyHoc103);

        edtLopLoc103 = findViewById(R.id.edtLopLoc103);
        btnThem103 = findViewById(R.id.btnThem103);
        btnLoc1985TN103 = findViewById(R.id.btnLoc1985TN103);
        btnLocLop103 = findViewById(R.id.btnLocLop103);
        btnAll103 = findViewById(R.id.btnAll103);
        tvTieuDe103 = findViewById(R.id.tvTieuDe103);
        lvHS103 = findViewById(R.id.lvHS103);

        adapter103 = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, dsStr103);
        lvHS103.setAdapter(adapter103);

        btnThem103.setOnClickListener(v -> {
            String ten = edtHoTen103.getText().toString().trim();
            String ns = edtNgaySinh103.getText().toString().trim();
            String qq = edtQueQuan103.getText().toString().trim();
            String lop = edtLop103.getText().toString().trim();
            String khoa = edtKhoaHoc103.getText().toString().trim();
            String ky = edtKyHoc103.getText().toString().trim();
            if (ten.isEmpty() || ns.isEmpty() || qq.isEmpty() || lop.isEmpty() || khoa.isEmpty() || ky.isEmpty()) {
                Toast.makeText(this, "Nhập đủ thông tin", Toast.LENGTH_SHORT).show();
                return;
            }
            ql103.them(new HSHocSinh(new Nguoi(ten, ns, qq), lop, khoa, ky));
            capNhatDanhSach103(ql103.tatCa());
            edtHoTen103.setText(""); edtNgaySinh103.setText(""); edtQueQuan103.setText("");
            edtLop103.setText(""); edtKhoaHoc103.setText(""); edtKyHoc103.setText("");
        });

        btnAll103.setOnClickListener(v -> {
            tvTieuDe103.setText("Danh sách tất cả học sinh");
            capNhatDanhSach103(ql103.tatCa());
        });

        btnLoc1985TN103.setOnClickListener(v -> {
            tvTieuDe103.setText("Sinh năm 1985 và quê Thái Nguyên");
            capNhatDanhSach103(ql103.loc1985ThaiNguyen());
        });

        btnLocLop103.setOnClickListener(v -> {
            String lop = edtLopLoc103.getText().toString().trim();
            tvTieuDe103.setText("Học sinh lớp " + lop);
            capNhatDanhSach103(ql103.locTheoLop(lop));
        });
    }

    private void capNhatDanhSach103(List<HSHocSinh> ds) {
        dsStr103.clear();
        for (HSHocSinh hs : ds) dsStr103.add(hs.toString());
        adapter103.notifyDataSetChanged();
    }
}
