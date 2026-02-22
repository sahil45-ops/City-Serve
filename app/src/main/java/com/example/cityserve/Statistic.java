package com.example.cityserve;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Statistic extends AppCompatActivity {

    Button btnCreateComplaint;
    LinearLayout navStatistic, navProfile, navComplaints;
    ImageView backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_statistic); // Ensure XML filename is activity_statistic.xml

        // Initialize back button
        backButton = findViewById(R.id.backButton);
        backButton.setOnClickListener(v -> finish());

        // Initialize views
        btnCreateComplaint = findViewById(R.id.btnCreateComplaint);
        navStatistic = findViewById(R.id.nav_Statistic);
        navProfile = findViewById(R.id.nav_profile);
        navComplaints = findViewById(R.id.nav_complaints);

        // Button click handler
        btnCreateComplaint.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Navigate to Create Complaint Activity
                 Intent intent = new Intent(Statistic.this, NewComplaintActivity.class);
                startActivity(intent);
            }
        });

        // Bottom Nav: Go to Complaints
        navComplaints.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Statistic.this, Complaints.class); // Create this activity
                startActivity(intent);
                finish();
            }
        });



        // Bottom Nav: Go to Profile
        navProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Statistic.this, profile.class); // Create this activity
                startActivity(intent);
                finish();
            }
        });
    }
}
