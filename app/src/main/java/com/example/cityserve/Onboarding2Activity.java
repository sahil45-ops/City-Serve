package com.example.cityserve;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

public class Onboarding2Activity extends AppCompatActivity {
    private Button btnNext;
    private TextView btnSkip;
    private ViewPager2 imagePager;
    private LinearLayout dotLayout;
    private int[] images = {R.drawable.city, R.drawable.phone, R.drawable.phone_mockup};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding2);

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

        btnNext.setOnClickListener(v -> {
            // Navigate to Onboarding3Activity
            Intent intent = new Intent(Onboarding2Activity.this, Onboarding3Activity.class);
            startActivity(intent);

            // Apply horizontal slide transition
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_in_left);

            finish(); // Optional: close current activity
        });

        btnSkip.setOnClickListener(v -> {
            // Skip to SignUpActivity
            Intent intent = new Intent(Onboarding2Activity.this, SignUpActivity.class);
            startActivity(intent);

            // Apply horizontal slide transition
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_in_left);

            finish(); // Close onboarding flow
        });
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
