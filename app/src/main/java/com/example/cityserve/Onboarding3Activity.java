package com.example.cityserve;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

public class Onboarding3Activity extends AppCompatActivity {
    private Button btnNext;
    private TextView btnSkip;
    private ViewPager2 imagePager;
    private LinearLayout dotLayout;
    private int[] images = {R.drawable.phone, R.drawable.city, R.drawable.phone_mockup};

    private static final String PREFS_NAME = "AppPrefs";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding3);

        btnNext = findViewById(R.id.btnNext);
        btnSkip = findViewById(R.id.btnSkip);
        imagePager = findViewById(R.id.imagePager);
        dotLayout = findViewById(R.id.dotLayout);

        // Set up the image pager
        OnboardingImageAdapter adapter = new OnboardingImageAdapter(images);
        imagePager.setAdapter(adapter);

        // Add page change callback to update dot indicators
        imagePager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                updateDotIndicators(position);
            }
        });

        View.OnClickListener goToSignUp = v -> {
            // Save onboarding completion flag
            SharedPreferences sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putBoolean("hasSeenOnboarding", true);
            editor.apply();

            // Go to SignUpActivity
            Intent intent = new Intent(Onboarding3Activity.this, SignUpActivity.class);
            startActivity(intent);
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_in_left);
            finish();
        };

        btnNext.setOnClickListener(goToSignUp);
        btnSkip.setOnClickListener(goToSignUp);
    }

    private void updateDotIndicators(int position) {
        for (int i = 0; i < dotLayout.getChildCount(); i++) {
            View dot = dotLayout.getChildAt(i);
            if (i == position) {
                dot.setBackgroundResource(R.drawable.dot_active);
            } else {
                dot.setBackgroundResource(R.drawable.dot_inactive);
            }
        }
    }
}
