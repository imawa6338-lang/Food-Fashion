package com.college.ecomapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.college.ecomapp.data.SessionManager;

public class LoginActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        EditText nameInput = findViewById(R.id.editName);
        EditText phoneInput = findViewById(R.id.editPhone);
        Button loginBtn = findViewById(R.id.btnLogin);

        loginBtn.setOnClickListener(v -> {
            String name = nameInput.getText().toString().trim();
            String phone = phoneInput.getText().toString().trim();

            if (name.isEmpty() || phone.isEmpty()) {
                Toast.makeText(this, "Please enter name and phone", Toast.LENGTH_SHORT).show();
                return;
            }

            SessionManager.setUser(name, phone);
            startActivity(new Intent(this, HomeActivity.class));
            finish();
        });
    }
}

