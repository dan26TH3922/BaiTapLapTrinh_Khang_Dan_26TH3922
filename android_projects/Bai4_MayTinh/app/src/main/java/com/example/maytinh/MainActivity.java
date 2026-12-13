package com.example.maytinh;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

/*
 * BÀI 4: GIAO DIỆN MÁY TÍNH 4 PHÉP TOÁN
 *
 * Bài 4 chỉ thiết kế giao diện, nên Java chỉ cần nạp giao diện lên màn hình.
 * Bấm các nút + - * / lúc này chưa có tác dụng gì.
 * Sang Bài 5 mới viết code xử lý 4 phép tính.
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Nạp giao diện từ file res/layout/activity_main.xml lên màn hình
        setContentView(R.layout.activity_main);
    }
}
