package com.example.cityserve;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class Complaint12345 extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_complaint12345);

        // Back button
        ImageView backButton = findViewById(R.id.backButton);
        backButton.setOnClickListener(v -> finish());

        // Bottom navigation
        LinearLayout navComplaints = findViewById(R.id.nav_complaints);
        LinearLayout navQuickActions = findViewById(R.id.nav_quick_actions);
        LinearLayout navProfile = findViewById(R.id.nav_profile);

        navComplaints.setOnClickListener(v -> {
            // Go to complaints list or home
            Intent intent = new Intent(Complaint12345.this, Complaints.class);
            startActivity(intent);

        });
        navQuickActions.setOnClickListener(v -> {
            // Go to quick actions (statistic or other)
            Intent intent = new Intent(Complaint12345.this, Statistic.class);
            startActivity(intent);
        });
        navProfile.setOnClickListener(v -> {
            Intent intent = new Intent(Complaint12345.this, profile.class);
            startActivity(intent);
        });
    }
}