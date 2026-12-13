package com.example.maytinh;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/*
 * BÀI 5: LẬP TRÌNH 4 PHÉP TOÁN BẰNG BỘ LẮNG NGHE SỰ KIỆN ẨN DANH
 *
 * Bài 5 làm tiếp trên giao diện của Bài 4. Có 2 cách bắt sự kiện bấm nút:
 *
 *   Cách 1 (Bài 2): ghi android:onClick="xulyCong" trong XML
 *                    + viết hàm public void xulyCong(View v) trong Java.
 *   Cách 2 (Bài 5): KHÔNG ghi gì trong XML. Trong Java, lấy nút bằng findViewById()
 *                    rồi gắn "bộ lắng nghe" bằng setOnClickListener().
 *
 * Các bước làm:
 *   1. Tham chiếu 7 điều khiển: edtSo1, edtSo2, edtKetQua và 4 nút.
 *   2. Gắn bộ lắng nghe ẩn danh cho từng nút.
 *   3. Viết 4 hàm xử lý riêng: xulyCong(), xulyTru(), xulyNhan(), xulyChia().
 *   4. Xử lý an toàn: kiểm tra ô trống, số nhập sai và phép chia cho 0.
 */
public class MainActivity extends AppCompatActivity {

    // Các biến đại diện cho các điều khiển trên giao diện
    EditText edtSo1;      // ô nhập số thứ nhất
    EditText edtSo2;      // ô nhập số thứ hai
    EditText edtKetQua;   // ô hiện kết quả (đã khóa, không cho gõ)
    Button btnCong;       // nút +
    Button btnTru;        // nút -
    Button btnNhan;       // nút *
    Button btnChia;       // nút /

    // Hai biến cất 2 con số sau khi đọc từ ô nhập
    double so1;
    double so2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ===== BƯỚC 1: THAM CHIẾU ĐIỀU KHIỂN =====
        // Khác Bài 2: lần này phải lấy cả 4 NÚT, vì ta gắn sự kiện cho nút ngay trong Java.
        edtSo1 = findViewById(R.id.edtSo1);
        edtSo2 = findViewById(R.id.edtSo2);
        edtKetQua = findViewById(R.id.edtKetQua);
        btnCong = findViewById(R.id.btnCong);
        btnTru = findViewById(R.id.btnTru);
        btnNhan = findViewById(R.id.btnNhan);
        btnChia = findViewById(R.id.btnChia);

        // ===== BƯỚC 2: GẮN BỘ LẮNG NGHE ẨN DANH CHO TỪNG NÚT =====
        // Đọc câu dưới đây như sau:
        //   "Nút Cộng ơi, khi bị bấm (onClick) thì hãy gọi hàm xulyCong()."
        //
        // new View.OnClickListener() { ... } tạo ra một "bộ lắng nghe" ngay tại chỗ.
        // Gọi là "ẩn danh" vì bộ lắng nghe này không được đặt tên riêng.
        // Bên trong phải có đúng hàm onClick(View v): Android tự gọi hàm này khi nút bị bấm.
        btnCong.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                xulyCong();
            }
        });

        btnTru.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                xulyTru();
            }
        });

        btnNhan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                xulyNhan();
            }
        });

        btnChia.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                xulyChia();
            }
        });
    }


    // ================= BƯỚC 3: 4 HÀM XỬ LÝ 4 PHÉP TÍNH =================
    // Khác Bài 2: các hàm này KHÔNG cần public, KHÔNG cần tham số (View v),
    // vì chính ta gọi chúng từ bộ lắng nghe ở trên, chứ không phải Android gọi.
    //
    // Mỗi hàm làm 2 việc:
    //   1. Gọi docHaiSo() để đọc 2 số. Nếu đọc không được thì dừng (return).
    //   2. Tính rồi gọi hienKetQua() để hiện kết quả.
    // Dấu ! nghĩa là "không": if (!docHaiSo()) đọc là "nếu KHÔNG đọc được 2 số".

    private void xulyCong() {
        if (!docHaiSo()) {
            return;
        }
        hienKetQua(so1 + so2);
    }

    private void xulyTru() {
        if (!docHaiSo()) {
            return;
        }
        hienKetQua(so1 - so2);
    }

    private void xulyNhan() {
        if (!docHaiSo()) {
            return;
        }
        hienKetQua(so1 * so2);
    }

    private void xulyChia() {
        if (!docHaiSo()) {
            return;
        }

        // ===== BƯỚC 4: XỬ LÝ AN TOÀN – không được chia cho 0 =====
        if (so2 == 0) {
            thongBao("Không thể chia cho 0");
            return;
        }

        hienKetQua(so1 / so2);
    }


    // ============================ CÁC HÀM PHỤ ============================

    // Đọc 2 số từ 2 ô nhập rồi cất vào biến so1 và so2.
    // Trả về true nếu đọc được, false nếu người dùng nhập thiếu hoặc nhập sai.
    private boolean docHaiSo() {
        // Xóa kết quả cũ trước, để khi nhập sai không còn hiện kết quả của lần trước
        edtKetQua.setText("");

        String chuoi1 = edtSo1.getText().toString();
        String chuoi2 = edtSo2.getText().toString();

        // Còn ô nào trống thì báo và trả về false
        if (chuoi1.isEmpty() || chuoi2.isEmpty()) {
            thongBao("Bạn hãy nhập đủ 2 số");
            return false;
        }

        // Tài liệu gợi ý dùng Float.parseFloat(). Ở đây dùng Double.parseDouble() vì kiểu
        // float chỉ chính xác khoảng 7 chữ số, nên máy tính sẽ ra kết quả SAI, ví dụ:
        //   float : 12345 * 6789 = 83810208      (sai)
        //   double: 12345 * 6789 = 83810205      (đúng)
        // Cách dùng 2 hàm giống hệt nhau, chỉ khác tên kiểu.
        //
        // try ... catch: "thử" chạy các lệnh trong try.
        // Nếu có lỗi (ví dụ người dùng chỉ gõ mỗi dấu "-" hoặc dấu ".")
        // thì app KHÔNG bị tắt mà nhảy xuống catch để báo cho người dùng.
        try {
            so1 = Double.parseDouble(chuoi1);   // đổi chuỗi "3.5" thành số 3.5
            so2 = Double.parseDouble(chuoi2);
        } catch (NumberFormatException e) {
            thongBao("Số bạn nhập không hợp lệ");
            return false;
        }

        return true;
    }

    // Hiện kết quả ra ô edtKetQua
    private void hienKetQua(double ketQua) {
        // Kiểu double luôn có phần thập phân: 3 + 4 cho ra 7.0
        // Nếu kết quả là số tròn (7.0) thì bỏ ".0" đi cho dễ nhìn, chỉ hiện "7".
        // Cách kiểm tra: (long) ketQua là bỏ phần lẻ đi. Nếu bỏ rồi mà vẫn bằng
        // số cũ, tức là số đó không có phần lẻ.
        //
        // Lưu ý: máy tính lưu số thực ở dạng gần đúng, nên 10 / 3 sẽ hiện
        // 3.3333333333333335 (số 5 ở cuối là sai số rất nhỏ, không phải lỗi code).
        if (ketQua == (long) ketQua) {
            edtKetQua.setText(String.valueOf((long) ketQua));
        } else {
            edtKetQua.setText(String.valueOf(ketQua));
        }
    }

    // Hiện một dòng thông báo nhỏ ở cuối màn hình, vài giây sau tự biến mất.
    //
    // LỖI HAY GẶP: hàm này nằm trong MainActivity nên viết "this" là đúng.
    // Nhưng nếu viết Toast.makeText(this, ...) TRỰC TIẾP bên trong onClick(...) của
    // bộ lắng nghe ẩn danh thì sẽ báo lỗi đỏ, vì ở chỗ đó "this" là bộ lắng nghe,
    // không phải màn hình. Khi đó phải viết: Toast.makeText(MainActivity.this, ...)
    private void thongBao(String noiDung) {
        Toast.makeText(this, noiDung, Toast.LENGTH_SHORT).show();
    }
}
