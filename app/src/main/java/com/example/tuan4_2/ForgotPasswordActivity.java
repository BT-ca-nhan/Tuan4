package com.example.tuan4_2; // Hãy đảm bảo đây là tên package của bạn

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

// Import các lớp Material Design mới
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class ForgotPasswordActivity extends AppCompatActivity {

    // 1. Khai báo biến với đúng kiểu Material
    TextInputEditText etEmail;
    MaterialButton btnNext;
    // (Bạn cũng có thể dùng kiểu cha là EditText và Button, nhưng dùng đúng kiểu sẽ tốt hơn)

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        // 2. Ánh xạ View từ XML (ID vẫn như cũ)
        etEmail = findViewById(R.id.etEmail);
        btnNext = findViewById(R.id.btnNextForgot);

        // 3. Gán sự kiện click cho nút (Logic không có gì thay đổi)
        btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Lấy dữ liệu từ EditText
                String email = etEmail.getText().toString();

                // Tạo Intent để chuyển màn hình
                Intent intent = new Intent(ForgotPasswordActivity.this, VerifyCodeActivity.class);

                // Đóng gói dữ liệu (KEY, value)
                intent.putExtra("KEY_EMAIL", email);

                // Khởi chạy màn hình tiếp theo
                startActivity(intent);
            }
        });

        // Bạn có thể thêm xử lý cho nút back (ivBack) nếu muốn
        // ImageView ivBack = findViewById(R.id.ivBack); // Bạn cần thêm ID này vào XML
        // ivBack.setOnClickListener(v -> {
        //     finish(); // Đóng màn hình hiện tại
        // });
    }
}