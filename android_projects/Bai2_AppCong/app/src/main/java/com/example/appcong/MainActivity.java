package com.example.appcong;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/*
 * BÀI 2: LẬP TRÌNH XỬ LÝ PHÉP CỘNG
 *
 * Code làm đúng 4 bước trong tài liệu:
 *   Bước 1. Tham chiếu điều khiển  (findViewById)
 *   Bước 2. Lắng nghe sự kiện      (android:onClick="xulyCong" + hàm xulyCong)
 *   Bước 3. Đọc & chuyển kiểu      (getText().toString() + Integer.parseInt)
 *   Bước 4. Tính & hiển thị        (tong = soA + soB + setText)
 */
public class MainActivity extends AppCompatActivity {

    // Khai báo biến: mỗi biến sẽ "đại diện" cho một phần tử trên giao diện.
    // Khai báo ở đây (bên ngoài các hàm) để hàm nào trong class cũng dùng được.
    EditText edta;   // ô nhập số a
    EditText edtb;   // ô nhập số b
    TextView kq;     // chỗ hiện kết quả

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ===== BƯỚC 1: THAM CHIẾU ĐIỀU KHIỂN =====
        // findViewById(R.id.xxx) tìm phần tử có id "xxx" trong file XML
        // rồi gán vào biến Java, để từ giờ ta điều khiển nó qua biến này.
        edta = findViewById(R.id.edta);
        edtb = findViewById(R.id.edtb);
        kq = findViewById(R.id.kq);
    }

    // ===== BƯỚC 2: LẮNG NGHE SỰ KIỆN =====
    // Hàm này tự chạy khi bấm nút "Cộng",
    // vì trong XML nút có dòng: android:onClick="xulyCong"
    //
    // Hàm phải viết ĐÚNG mẫu sau, nếu sai app sẽ bị tắt khi bấm nút:
    //   - có chữ public
    //   - kiểu trả về là void
    //   - tên trùng với tên ghi trong XML
    //   - có đúng 1 tham số kiểu View
    public void xulyCong(View v) {

        // ===== BƯỚC 3: ĐỌC DỮ LIỆU & CHUYỂN KIỂU =====
        // getText().toString(): lấy chữ người dùng đã gõ trong ô, dạng chuỗi (String)
        String chuoiA = edta.getText().toString();
        String chuoiB = edtb.getText().toString();

        // Kiểm tra: nếu còn ô nào để trống thì báo cho người dùng và dừng lại.
        // (Nếu không kiểm tra, Integer.parseInt("") sẽ báo lỗi và app bị tắt.)
        if (chuoiA.isEmpty() || chuoiB.isEmpty()) {
            Toast.makeText(this, "Bạn hãy nhập đủ 2 số a và b", Toast.LENGTH_SHORT).show();
            return; // thoát khỏi hàm, không chạy các dòng phía dưới nữa
        }

        // Integer.parseInt(): đổi chuỗi "3" thành số 3 để tính toán được
        int soA = Integer.parseInt(chuoiA);
        int soB = Integer.parseInt(chuoiB);

        // ===== BƯỚC 4: TÍNH TOÁN & HIỂN THỊ =====
        int tong = soA + soB;

        // String.valueOf(tong): đổi số 7 trở lại thành chuỗi "7" rồi mới hiện ra.
        //
        // CHÚ Ý, KHÔNG viết: kq.setText(tong);
        // Nếu truyền vào một số int, setText() sẽ hiểu đó là "mã tài nguyên" (Resource ID)
        // chứ không phải con số cần hiện -> không tìm thấy tài nguyên -> app bị tắt.
        kq.setText(String.valueOf(tong));
    }
}
