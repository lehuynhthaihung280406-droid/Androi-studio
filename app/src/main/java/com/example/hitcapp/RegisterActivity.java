package com.example.hitcapp;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class RegisterActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        EditText editTextName = findViewById(R.id.editTextRegName);
        EditText editTextPhone = findViewById(R.id.editTextRegPhone);
        EditText editTextPassword = findViewById(R.id.editTextRegPassword);
        AppCompatButton buttonRegister = findViewById(R.id.buttonRegister);

        buttonRegister.setOnClickListener(v -> {
            String name = editTextName.getText().toString().trim();
            String phone = editTextPhone.getText().toString().trim();
            String password = editTextPassword.getText().toString().trim();

            if (name.isEmpty() || phone.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
            } else {
                // Lưu vào SharedPreferences với các key cố định
                SharedPreferences sharedPref = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPref.edit();
                editor.putString("saved_name", name);
                editor.putString("saved_phone", phone);
                editor.putString("saved_password", password);
                editor.apply();

                Toast.makeText(this, "Đăng ký thành công tài khoản: " + phone, Toast.LENGTH_SHORT).show();
                finish(); // Quay lại màn hình đăng nhập
            }
        });

        findViewById(R.id.textViewSignIn).setOnClickListener(v -> finish());
    }
}