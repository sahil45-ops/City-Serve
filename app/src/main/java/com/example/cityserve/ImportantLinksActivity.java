package com.example.cityserve;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ImportantLinksActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_important_links);

        try {
            // Bottom navigation click listeners
            View navComplaints = findViewById(R.id.nav_complaints);
            View navStatistic = findViewById(R.id.nav_Statistic);
            View navProfile = findViewById(R.id.nav_profile);

            if (navComplaints != null) {
                navComplaints.setOnClickListener(v -> {
                    Intent intent = new Intent(ImportantLinksActivity.this, Complaints.class);
                    startActivity(intent);
                });
            }

            if (navStatistic != null) {
                navStatistic.setOnClickListener(v -> {
                    Intent intent = new Intent(ImportantLinksActivity.this, Statistic.class);
                    startActivity(intent);
                });
            }

            if (navProfile != null) {
                navProfile.setOnClickListener(v -> {
                    Intent intent = new Intent(ImportantLinksActivity.this, profile.class);
                    startActivity(intent);
                });
            }
        } catch (Exception e) {
            Toast.makeText(this, "Error initializing navigation: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
} 