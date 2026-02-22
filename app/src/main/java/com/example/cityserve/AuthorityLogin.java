package com.example.cityserve;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AuthorityLogin extends AppCompatActivity {
    private EditText etEmail, etPassword;
    private LinearLayout loginButton;
    private TextView btnMainAction, forgotPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_authority_login);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        loginButton = findViewById(R.id.loginButtonContainer);
        btnMainAction = findViewById(R.id.btnMainAction);
        forgotPassword = findViewById(R.id.forgotPassword);

        loginButton.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please enter authority email and password", Toast.LENGTH_SHORT).show();
            } else {
                // TODO: Implement authority authentication logic
                Toast.makeText(this, "Authority login successful (demo)", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(this, AdminActivity.class));
                finish();
            }
        });

        forgotPassword.setOnClickListener(v ->
            Toast.makeText(this, "Authority forgot password not implemented", Toast.LENGTH_SHORT).show()
        );
    }
} 