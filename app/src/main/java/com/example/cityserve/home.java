package com.example.cityserve;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class home extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Register Complaint Button
        Button btnRegisterComplaint = findViewById(R.id.btnRegisterComplaint);
        btnRegisterComplaint.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(home.this, NewComplaintActivity.class);
                startActivity(intent);
            }
        });

        // Track Complaint Button
        Button btnTrackComplaint = findViewById(R.id.btnTrackComplaint);
        btnTrackComplaint.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // Start the TrackComplaintActivity
                Intent intent = new Intent(home.this, TrackComplaints.class);
                startActivity(intent);
            }
        });

        // Previous Complaints Button
        Button btnPreviousComplaints = findViewById(R.id.btnPreviousComplaints);
        btnPreviousComplaints.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(home.this, PreviousComplaints.class);
                startActivity(intent);
            }
        });

        // Important Links Button
        Button btnImportantLinks = findViewById(R.id.btnImportantLinks);
        btnImportantLinks.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(home.this, ImportantLinksActivity.class);
                startActivity(intent);
            }
        });

        // Complaints Navigation Button
        LinearLayout navComplaints = findViewById(R.id.nav_complaints);
        navComplaints.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(home.this, Complaints.class);
                startActivity(intent);
            }

        });

        // Quick Actions Navigation Button
        LinearLayout navStatistic = findViewById(R.id.nav_Statistic);
        navStatistic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(home.this, Statistic.class);
                startActivity(intent);
            }
        });

        // Profile Navigation Button
        LinearLayout navProfile = findViewById(R.id.nav_profile);
        navProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(home.this, profile.class);
                startActivity(intent);
            }
        });
    }
}
