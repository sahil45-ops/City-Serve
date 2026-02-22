package com.example.cityserve;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "AppPrefs";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        SharedPreferences sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        boolean isLoggedIn = sharedPreferences.getBoolean("isLoggedIn", false);
        boolean hasSeenOnboarding = sharedPreferences.getBoolean("hasSeenOnboarding", false);

        if (isLoggedIn) {
            // User is already logged in, go to main screen (replace HomeActivity.class accordingly)
            Intent intent = new Intent(MainActivity.this, home.class); // TODO: Replace with your real activity
            startActivity(intent);
            finish();
            return;
        } else if (hasSeenOnboarding) {
            // Onboarding completed but not logged in
            Intent intent = new Intent(MainActivity.this, Login.class);
            startActivity(intent);
            finish();
            return;
        }

        // First-time user: show Get Started layout
        setContentView(R.layout.activity_main);

        Button getStarted = findViewById(R.id.btnGetStarted);
        getStarted.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to OnboardingActivity
                Intent intent = new Intent(MainActivity.this, OnboardingActivity.class);
                startActivity(intent);
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_in_left);
                finish();
            }
        });
    }
}
