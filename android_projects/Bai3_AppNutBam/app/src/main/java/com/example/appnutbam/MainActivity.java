package com.example.appnutbam;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

/*
 * BÀI 3: XẾP NÚT BẤM THEO CHIỀU DỌC VỚI LINEARLAYOUT
 *
 * Bài 3 chỉ luyện bố cục giao diện, nên Java chỉ cần nạp giao diện lên màn hình.
 * Các nút chưa làm gì khi bấm.
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Nạp giao diện từ file res/layout/activity_main.xml lên màn hình
        setContentView(R.layout.activity_main);
    }
}
