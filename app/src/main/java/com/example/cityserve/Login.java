package com.example.cityserve;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Login extends AppCompatActivity {

    // UI components
    private EditText etEmail, etPassword;
    private Button btnLogin, btnSignUp, btnLoginAsAuthority;
    private TextView btnMainAction;
    private LinearLayout loginForm, loginButton;
    private TextView forgotPassword;
    private ImageButton googleSignIn;

    // Colors
    private final int COLOR_BLUE_BUTTON = Color.parseColor("#5C9EFF");
    private final int COLOR_BLUE_TAB = Color.parseColor("#6989FF");
    private final int COLOR_BLUE_LINK = Color.parseColor("#5C85FF");
    private final int COLOR_WHITE = Color.parseColor("#FFFFFF");
    private final int COLOR_TEXT_DARK = Color.parseColor("#333333");
    private final int COLOR_TEXT_MEDIUM = Color.parseColor("#666666");
    private final int COLOR_TEXT_LIGHT = Color.parseColor("#888888");
    private final int COLOR_BACKGROUND_LIGHT = Color.parseColor("#F5F7FA");
    private final int COLOR_TOGGLE_BACKGROUND = Color.parseColor("#E8F0FF");

    private boolean isLoginMode = true;
    private static final String PREFS_NAME = "AppPrefs";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        initViews();
        applyColors();
        setListeners();
        switchToLogin();
    }

    private void initViews() {
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        loginForm = findViewById(R.id.loginForm);
        btnLogin = findViewById(R.id.btnLogin);
        btnSignUp = findViewById(R.id.btnSignUp);
        btnLoginAsAuthority = findViewById(R.id.btnLoginAsAuthority);
        btnMainAction = findViewById(R.id.btnMainAction);
        loginButton = findViewById(R.id.loginButtonContainer);
        forgotPassword = findViewById(R.id.forgotPassword);
        googleSignIn = findViewById(R.id.googleSignIn);
    }

    private void applyColors() {
        try {
            View toggleContainer = findViewById(R.id.toggleContainer);
            GradientDrawable toggleBackground = (GradientDrawable) toggleContainer.getBackground();
            toggleBackground.setColor(COLOR_TOGGLE_BACKGROUND);

            GradientDrawable etEmailBg = (GradientDrawable) etEmail.getBackground();
            etEmailBg.setColor(COLOR_BACKGROUND_LIGHT);

            GradientDrawable etPasswordBg = (GradientDrawable) etPassword.getBackground();
            etPasswordBg.setColor(COLOR_BACKGROUND_LIGHT);

            loginButton.setBackgroundTintList(android.content.res.ColorStateList.valueOf(COLOR_BLUE_BUTTON));
            forgotPassword.setTextColor(COLOR_BLUE_LINK);
            btnMainAction.setTextColor(COLOR_WHITE);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void setListeners() {
        btnLogin.setOnClickListener(v -> switchToLogin());

        btnSignUp.setOnClickListener(v -> {
            Intent intent = new Intent(Login.this, SignUpActivity.class);
            startActivity(intent);
            finish();
        });

        loginButton.setOnClickListener(v -> {
            if (isLoginMode) {
                handleLogin();
            } else {
                handleSignUp();
            }
        });

        forgotPassword.setOnClickListener(v ->
                Toast.makeText(this, "Forgot Password functionality not implemented yet", Toast.LENGTH_SHORT).show());

        googleSignIn.setOnClickListener(v ->
                Toast.makeText(this, "Google Sign In functionality not implemented yet", Toast.LENGTH_SHORT).show());

        btnLoginAsAuthority.setOnClickListener(v -> {
            Intent intent = new Intent(Login.this, AuthorityLogin.class);
            startActivity(intent);
        });
    }

    private void switchToLogin() {
        isLoginMode = true;

        btnLogin.setBackgroundResource(R.drawable.login_selected);
        btnSignUp.setBackgroundResource(R.drawable.signup_unselected);

        btnLogin.setTextColor(COLOR_WHITE);
        btnSignUp.setTextColor(COLOR_TEXT_LIGHT);

        btnMainAction.setText("Login");
        loginButton.setBackgroundTintList(android.content.res.ColorStateList.valueOf(COLOR_BLUE_BUTTON));
    }

    private void switchToSignUp() {
        isLoginMode = false;

        btnSignUp.setBackgroundResource(R.drawable.login_selected);
        btnLogin.setBackgroundResource(R.drawable.signup_unselected);

        btnSignUp.setTextColor(COLOR_WHITE);
        btnLogin.setTextColor(COLOR_TEXT_LIGHT);

        btnMainAction.setText("Sign Up");
        loginButton.setBackgroundTintList(android.content.res.ColorStateList.valueOf(COLOR_BLUE_BUTTON));

        Toast.makeText(this, "Sign Up functionality not fully implemented", Toast.LENGTH_SHORT).show();
    }

    private void handleLogin() {
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please enter email and password", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!isValidPassword(password)) {
            Toast.makeText(this, "Password must be at least 6 characters with one uppercase, one lowercase, and one special character", Toast.LENGTH_SHORT).show();
            return;
        }

        // TODO: Replace with actual authentication logic

        // Save login status
        SharedPreferences sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean("isLoggedIn", true);
        editor.apply();

        // Navigate to home screen
        Intent intent = new Intent(Login.this, home.class);
        startActivity(intent);
        finish();
    }

    private boolean isValidPassword(String password) {
        if (password.length() < 6) {
            return false;
        }
        
        boolean hasUpperCase = false;
        boolean hasLowerCase = false;
        boolean hasSpecialChar = false;
        
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) {
                hasUpperCase = true;
            } else if (Character.isLowerCase(c)) {
                hasLowerCase = true;
            } else if (!Character.isLetterOrDigit(c)) {
                hasSpecialChar = true;
            }
        }
        
        return hasUpperCase && hasLowerCase && hasSpecialChar;
    }

    private void handleSignUp() {
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please enter email and password", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!isValidPassword(password)) {
            Toast.makeText(this, "Password must be at least 6 characters with one uppercase, one lowercase, and one special character", Toast.LENGTH_SHORT).show();
            return;
        }

        // TODO: Implement actual sign-up logic
        Toast.makeText(this, "Creating account...", Toast.LENGTH_SHORT).show();
    }
}
