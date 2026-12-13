package com.example.appcong;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

/*
 * BÀI 1: THIẾT KẾ GIAO DIỆN ỨNG DỤNG TÍNH TỔNG 2 SỐ
 *
 * Bài 1 chỉ làm giao diện, nên file Java gần như để nguyên như lúc tạo project.
 * Việc duy nhất ở đây là nạp giao diện activity_main.xml lên màn hình.
 */
public class MainActivity extends AppCompatActivity {

    // onCreate() tự động chạy khi màn hình được mở ra
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Nạp giao diện từ file res/layout/activity_main.xml lên màn hình
        setContentView(R.layout.activity_main);
    }
}
