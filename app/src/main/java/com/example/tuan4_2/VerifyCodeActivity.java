package com.example.tuan4_2; // Hãy đảm bảo đây là tên package của bạn

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button; // Dùng Button hoặc MaterialButton đều được
import android.widget.EditText;
import android.widget.ImageButton; // Thêm import cho nút Back
import android.widget.Toast;

import com.google.android.material.button.MaterialButton;

public class VerifyCodeActivity extends AppCompatActivity {

    // 1. Khai báo 4 ô EditText
    EditText etCode1, etCode2, etCode3, etCode4;
    MaterialButton btnNext;
    ImageButton btnBack;
    String email; // Biến để lưu email nhận được

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_verify_code);

        // 2. Nhận dữ liệu email từ Màn 1 (Logic cũ, vẫn giữ)
        email = getIntent().getStringExtra("KEY_EMAIL");

        // 3. Ánh xạ tất cả View từ XML
        btnBack = findViewById(R.id.btnBack);
        etCode1 = findViewById(R.id.etCode1);
        etCode2 = findViewById(R.id.etCode2);
        etCode3 = findViewById(R.id.etCode3);
        etCode4 = findViewById(R.id.etCode4);
        btnNext = findViewById(R.id.btnNextVerify);

        // 4. Gán sự kiện cho nút Back
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Đóng màn hình hiện tại và quay lại Màn 1
            }
        });

        // 5. Gán sự kiện cho nút Next (Logic mới)
        btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Lấy 4 ký tự từ 4 ô
                String s1 = etCode1.getText().toString();
                String s2 = etCode2.getText().toString();
                String s3 = etCode3.getText().toString();
                String s4 = etCode4.getText().toString();

                // Ghép 4 ký tự lại thành 1 chuỗi code hoàn chỉnh
                String verificationCode = s1 + s2 + s3 + s4;

                // (Nên kiểm tra xem người dùng đã nhập đủ 4 số chưa)
                if (verificationCode.length() < 4) {
                    Toast.makeText(VerifyCodeActivity.this, "Please enter all 4 digits", Toast.LENGTH_SHORT).show();
                    return; // Dừng lại nếu chưa nhập đủ
                }

                // --- Bắt đầu logic cũ, không thay đổi ---

                // Tạo Intent sang Màn 3
                Intent intent = new Intent(VerifyCodeActivity.this, CreatePasswordActivity.class);

                // Đóng gói CẢ HAI dữ liệu
                intent.putExtra("KEY_EMAIL", email); // Truyền tiếp email
                intent.putExtra("KEY_CODE", verificationCode); // Truyền code ĐÃ ĐƯỢC GHÉP

                // Khởi chạy Màn 3
                startActivity(intent);
            }
        });

        // (Lưu ý: Để làm cho 4 ô này tự động nhảy khi nhập,
        // bạn sẽ cần thêm code xử lý TextWatcher,
        // nhưng hiện tại, logic chính của bài tập là ghép 4 ô lại khi nhấn "Next")
    }
}