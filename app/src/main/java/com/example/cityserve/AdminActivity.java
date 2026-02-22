package com.example.cityserve;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AdminActivity extends AppCompatActivity {
    private ImageButton adminDashboardButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        // Initialize views
        adminDashboardButton = findViewById(R.id.adminDashboardButton);
        Button btnAddComplaint = findViewById(R.id.btnAddComplaint);
        btnAddComplaint.setOnClickListener(v -> {
            // TODO: Add complaint logic or open add complaint screen
            Toast.makeText(this, "Add Complaint clicked", Toast.LENGTH_SHORT).show();
        });

        Button btnViewComplaint1 = findViewById(R.id.btnViewComplaint1);
        btnViewComplaint1.setOnClickListener(v -> {
            Intent intent = new Intent(AdminActivity.this, ComplaintDetailActivity.class);
            startActivity(intent);
        });

        Button btnViewComplaint2 = findViewById(R.id.btnViewComplaint2);
        btnViewComplaint2.setOnClickListener(v -> {
            Intent intent = new Intent(AdminActivity.this, ComplaintDetailActivity.class);
            startActivity(intent);
        });

        Button btnViewComplaint3 = findViewById(R.id.btnViewComplaint3);
        btnViewComplaint3.setOnClickListener(v -> {
            Intent intent = new Intent(AdminActivity.this, ComplaintDetailActivity.class);
            startActivity(intent);
        });

        Button btnLogout = findViewById(R.id.btnLogout);
        btnLogout.setOnClickListener(v -> {
            // Optional: Clear admin session or preferences here
            Intent intent = new Intent(AdminActivity.this, AuthorityLogin.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });

        // Set click listeners
        adminDashboardButton.setOnClickListener(v -> {
            Intent intent = new Intent(AdminActivity.this, AdminDashboardActivity.class);
            startActivity(intent);
        });
    }
} 