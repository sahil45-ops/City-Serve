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

public class SignUpActivity extends AppCompatActivity {

    // UI components
    private EditText etFullName, etPhone, etCreatePassword;
    private Button btnLogin, btnSignUp;
    private TextView btnNext;
    private LinearLayout signupForm, nextButtonContainer;
    private TextView termsText, privacyText;
    private ImageButton googleSignIn;

    // Colors
    private final int COLOR_BLUE_BUTTON = Color.parseColor("#5C9EFF");
    private final int COLOR_BLUE_TAB = Color.parseColor("#6989FF");
    private final int COLOR_BLUE_LINK = Color.parseColor("#5C85FF");
    private final int COLOR_WHITE = Color.parseColor("#FFFFFF");
    private final int COLOR_PINK = Color.parseColor("#F77DA3");
    private final int COLOR_TEXT_DARK = Color.parseColor("#333333");
    private final int COLOR_TEXT_MEDIUM = Color.parseColor("#666666");
    private final int COLOR_TEXT_LIGHT = Color.parseColor("#888888");
    private final int COLOR_BACKGROUND_LIGHT = Color.parseColor("#F5F7FA");
    private final int COLOR_TOGGLE_BACKGROUND = Color.parseColor("#E8F0FF");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        initViews();
        applyColors();
        setListeners();
    }

    private void initViews() {
        etFullName = findViewById(R.id.etFullName);
        etPhone = findViewById(R.id.etPhone);
        etCreatePassword = findViewById(R.id.etCreatePassword);

        signupForm = findViewById(R.id.signupForm);
        btnLogin = findViewById(R.id.btnLogin);
        btnSignUp = findViewById(R.id.btnSignUp);
        btnNext = findViewById(R.id.btnNext);
        nextButtonContainer = findViewById(R.id.nextButtonContainer);

        termsText = findViewById(R.id.termsText);
        privacyText = findViewById(R.id.privacyText);
        googleSignIn = findViewById(R.id.googleSignIn);
    }

    private void applyColors() {
        try {
            // Toggle background
            View toggleContainer = findViewById(R.id.toggleContainer);
            GradientDrawable toggleBackground = (GradientDrawable) toggleContainer.getBackground();
            toggleBackground.setColor(COLOR_TOGGLE_BACKGROUND);

            // EditText background colors
            GradientDrawable etFullNameBg = (GradientDrawable) etFullName.getBackground();
            etFullNameBg.setColor(COLOR_BACKGROUND_LIGHT);

            GradientDrawable etPhoneBg = (GradientDrawable) etPhone.getBackground();
            etPhoneBg.setColor(COLOR_BACKGROUND_LIGHT);

            GradientDrawable etCreatePasswordBg = (GradientDrawable) etCreatePassword.getBackground();
            etCreatePasswordBg.setColor(COLOR_BACKGROUND_LIGHT);

            // Tab styling
            btnSignUp.setTextColor(COLOR_WHITE);
            btnLogin.setTextColor(COLOR_PINK);
            btnSignUp.setBackgroundResource(R.drawable.login_selected);
            btnLogin.setBackgroundResource(R.drawable.signup_unselected);

            // Button background
            nextButtonContainer.setBackgroundTintList(android.content.res.ColorStateList.valueOf(COLOR_BLUE_BUTTON));
            btnNext.setTextColor(COLOR_WHITE);

            // Link colors
            termsText.setTextColor(COLOR_BLUE_LINK);
            privacyText.setTextColor(COLOR_BLUE_LINK);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void setListeners() {
        btnLogin.setOnClickListener(v -> {
            Intent intent = new Intent(SignUpActivity.this, Login.class);
            startActivity(intent);
            finish();
        });

        nextButtonContainer.setOnClickListener(v -> {
            handleSignup();
        });

        termsText.setOnClickListener(v -> {
            Toast.makeText(this, "Terms of Service functionality not implemented yet", Toast.LENGTH_SHORT).show();
        });

        privacyText.setOnClickListener(v -> {
            Toast.makeText(this, "Privacy Policy functionality not implemented yet", Toast.LENGTH_SHORT).show();
        });

        googleSignIn.setOnClickListener(v -> {
            Toast.makeText(this, "Google Sign In functionality not implemented yet", Toast.LENGTH_SHORT).show();
        });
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
    
    private boolean isValidName(String name) {
        // Check if name contains any numbers or special characters
        for (char c : name.toCharArray()) {
            if (Character.isDigit(c) || !Character.isLetter(c) && c != ' ') {
                return false;
            }
        }
        return true;
    }

    private void handleSignup() {
        String fullName = etFullName.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String password = etCreatePassword.getText().toString().trim();

        if (fullName.isEmpty() || phone.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!isValidName(fullName)) {
            Toast.makeText(this, "Name should only contain letters and spaces", Toast.LENGTH_SHORT).show();
            return;
        }

        if (phone.length() != 10) {
            Toast.makeText(this, "Phone number must be exactly 10 digits", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!android.util.Patterns.PHONE.matcher(phone).matches()) {
            Toast.makeText(this, "Please enter a valid phone number", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!isValidPassword(password)) {
            Toast.makeText(this, "Password must be at least 6 characters with one uppercase, one lowercase, and one special character", Toast.LENGTH_SHORT).show();
            return;
        }

        Toast.makeText(this, "Creating account...", Toast.LENGTH_LONG).show();

        // Save first-time launch flag to skip onboarding in future
        SharedPreferences prefs = getSharedPreferences("CityServePrefs", MODE_PRIVATE);
        prefs.edit().putBoolean("isFirstTime", false).apply();

        // Go to Home screen
        Intent intent = new Intent(SignUpActivity.this, home.class);
        startActivity(intent);
        finish();
    }
}
