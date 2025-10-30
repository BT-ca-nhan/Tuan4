package com.example.tuan4_2; // Hãy đảm bảo đây là tên package của bạn

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton; // Thêm import cho nút Back
import android.widget.Toast;

// Import các lớp Material Design
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class CreatePasswordActivity extends AppCompatActivity {

    // 1. Biến để lưu dữ liệu nhận được
    String email, code;

    // 2. Khai báo View với kiểu Material
    TextInputEditText etPassword, etConfirmPassword;
    MaterialButton btnNext;
    ImageButton btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_password);

        // 3. Nhận CẢ HAI dữ liệu từ Màn 2 (Logic cũ, giữ nguyên)
        email = getIntent().getStringExtra("KEY_EMAIL");
        code = getIntent().getStringExtra("KEY_CODE");

        // 4. Ánh xạ tất cả View từ XML
        btnBack = findViewById(R.id.btnBack);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        btnNext = findViewById(R.id.btnNextCreate);

        // 5. Gán sự kiện cho nút Back
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Đóng màn hình hiện tại
            }
        });

        // 6. Gán sự kiện cho nút Next (Logic cũ, giữ nguyên)
        btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Lấy text từ 2 ô password
                String password = etPassword.getText().toString();
                String confirmPassword = etConfirmPassword.getText().toString();

                // Kiểm tra mật khẩu khớp (dùng .equals() cho String)
                if (password.isEmpty() || !password.equals(confirmPassword)) {
                    Toast.makeText(CreatePasswordActivity.this, "Passwords do not match!", Toast.LENGTH_SHORT).show();
                    return; // Dừng lại nếu không khớp
                }

                // --- Bắt đầu logic luồng dữ liệu ---

                // Tạo Intent sang Màn 4
                Intent intent = new Intent(CreatePasswordActivity.this, ConfirmActivity.class);

                // Đóng gói CẢ BA dữ liệu
                intent.putExtra("KEY_EMAIL", email);
                intent.putExtra("KEY_CODE", code);
                intent.putExtra("KEY_PASSWORD", password); // Gửi mật khẩu mới

                // Khởi chạy Màn 4
                startActivity(intent);
            }
        });
    }
}