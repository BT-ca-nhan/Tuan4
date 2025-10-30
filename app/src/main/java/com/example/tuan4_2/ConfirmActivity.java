package com.example.tuan4_2; // Hãy đảm bảo đây là tên package của bạn

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.Toast;

// Import các lớp Material Design
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class ConfirmActivity extends AppCompatActivity {

    // 1. Khai báo các View
    TextInputEditText etConfirmEmail, etConfirmCode, etConfirmPassword;
    MaterialButton btnSubmit;
    ImageButton btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirm);

        // 2. Nhận CẢ BA dữ liệu từ Màn 3 (Logic cốt lõi)
        String email = getIntent().getStringExtra("KEY_EMAIL");
        String code = getIntent().getStringExtra("KEY_CODE");
        String password = getIntent().getStringExtra("KEY_PASSWORD");

        // 3. Ánh xạ tất cả View từ XML
        btnBack = findViewById(R.id.btnBack);
        etConfirmEmail = findViewById(R.id.etConfirmEmail);
        etConfirmCode = findViewById(R.id.etConfirmCode);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        btnSubmit = findViewById(R.id.btnSubmit);

        // 4. Gán dữ liệu nhận được vào các ô EditText
        etConfirmEmail.setText(email);
        etConfirmCode.setText(code);
        etConfirmPassword.setText(password);

        // (Tùy chọn) Không cho người dùng sửa thông tin ở màn hình xác nhận
        etConfirmEmail.setEnabled(false);
        etConfirmCode.setEnabled(false);
        etConfirmPassword.setEnabled(false);

        // 5. Gán sự kiện cho nút Back
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Đóng màn hình hiện tại
            }
        });

        // 6. Gán sự kiện cho nút Submit
        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Đây là nơi bạn sẽ gọi API gửi 3 dữ liệu này lên server
                // Để kiểm tra, chúng ta sẽ hiển thị Toast
                String fullData = "Email: " + email + "\nCode: " + code + "\nPassword: " + password;

                Toast.makeText(ConfirmActivity.this, "Submitting:\n" + fullData, Toast.LENGTH_LONG).show();

                // Sau khi submit thành công, bạn có thể đưa người dùng về màn hình đầu tiên
                // Intent intent = new Intent(ConfirmActivity.this, ForgotPasswordActivity.class);
                // intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                // startActivity(intent);
                // finish(); // Đóng màn hình này
            }
        });
    }
}