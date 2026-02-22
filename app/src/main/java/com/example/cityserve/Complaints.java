package com.example.cityserve;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Complaints extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_complaints);

        // Back button
        ImageView backButton = findViewById(R.id.backButton);
        backButton.setOnClickListener(v -> finish());

        // Bottom navigation
        LinearLayout navComplaints = findViewById(R.id.nav_complaints);
        LinearLayout navQuickActions = findViewById(R.id.nav_quick_actions);
        LinearLayout navProfile = findViewById(R.id.nav_profile);

        navComplaints.setOnClickListener(v -> {
            Toast.makeText(Complaints.this, "You're already on Complaints", Toast.LENGTH_SHORT).show();

        });
        navQuickActions.setOnClickListener(v -> {
            Intent intent = new Intent(Complaints.this, Statistic.class);
            startActivity(intent);
        });
        navProfile.setOnClickListener(v -> {
            Intent intent = new Intent(Complaints.this, profile.class);
            startActivity(intent);
        });
    }
}