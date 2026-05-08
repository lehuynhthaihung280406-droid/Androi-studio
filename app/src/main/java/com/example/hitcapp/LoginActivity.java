package com.example.hitcapp;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class LoginActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        EditText editTextUsername = findViewById(R.id.editTextUsername);
        EditText editTextPassword = findViewById(R.id.editTextPassword);
        AppCompatButton buttonLogin = findViewById(R.id.buttonLogin);
        TextView textViewSignUp = findViewById(R.id.textViewSignUp);

        buttonLogin.setOnClickListener(v -> {
            String inputUser = editTextUsername.getText().toString().trim();
            String inputPass = editTextPassword.getText().toString().trim();

            if (inputUser.isEmpty() || inputPass.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
                return;
            }

            // Lấy thông tin từ SharedPreferences
            SharedPreferences sharedPref = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);
            
            // Lấy dữ liệu với đúng các key đã lưu ở RegisterActivity
            String savedPhone = sharedPref.getString("saved_phone", "");
            String savedName = sharedPref.getString("saved_name", "");
            String savedPass = sharedPref.getString("saved_password", "");

            // Logic kiểm tra:
            // 1. Tài khoản admin mặc định
            boolean isAdmin = inputUser.equals("admin") && inputPass.equals("123456");
            
            // 2. Khớp với Số điện thoại HOẶC Họ tên đã đăng ký
            boolean isUserMatch = (inputUser.equals(savedPhone) || inputUser.equals(savedName)) && !savedPhone.isEmpty();
            boolean isPasswordMatch = inputPass.equals(savedPass) && !savedPass.isEmpty();

            if (isAdmin || (isUserMatch && isPasswordMatch)) {
                Toast.makeText(this, "Đăng nhập thành công", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(this, MainActivity.class));
                finish();
            } else {
                Toast.makeText(this, "Sai tài khoản hoặc mật khẩu!", Toast.LENGTH_SHORT).show();
            }
        });

        textViewSignUp.setOnClickListener(v -> {
            startActivity(new Intent(this, RegisterActivity.class));
        });
    }
}