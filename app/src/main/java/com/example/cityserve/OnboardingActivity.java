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

public class OnboardingActivity extends AppCompatActivity {


    Button nextBtn;
    TextView skipBtn;
    private ViewPager2 imagePager;
    private LinearLayout dotLayout;
    private int[] images = {R.drawable.phone_mockup, R.drawable.city, R.drawable.phone};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding);

        nextBtn = findViewById(R.id.nextBtn);
        skipBtn = findViewById(R.id.skipBtn);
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

        nextBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start the Onboarding2Activity when Next is clicked
                Intent intent = new Intent(OnboardingActivity.this, Onboarding2Activity.class);
                startActivity(intent);

                // Apply horizontal slide transition (Slide in from right)
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_in_left);

                finish();  // Optional: This will close the current activity
            }
        });

        skipBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to SignUpActivity when skipped
                Intent intent = new Intent(OnboardingActivity.this, SignUpActivity.class);
                startActivity(intent);

                // Apply horizontal slide transition (Slide in from right)
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_in_left);

                finish(); // Close onboarding flow
            }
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
