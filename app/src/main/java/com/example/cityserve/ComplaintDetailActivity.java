package com.example.cityserve;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ComplaintDetailActivity extends AppCompatActivity {
    private ImageButton adminDashboardButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_complaint_detail);

        ImageView backButton = findViewById(R.id.backButton);
        backButton.setOnClickListener(v -> finish());
        Button btnAddComment = findViewById(R.id.btnAddComment);
        Button btnAssignToMe = findViewById(R.id.btnAssignToMe);
        adminDashboardButton = findViewById(R.id.adminDashboardButton);

        btnAddComment.setOnClickListener(v ->
            Toast.makeText(this, "Add Comment Clicked", Toast.LENGTH_SHORT).show()
        );

        btnAssignToMe.setOnClickListener(v ->
            Toast.makeText(this, "Assigned to you!", Toast.LENGTH_SHORT).show()
        );

        adminDashboardButton.setOnClickListener(v -> {
            Intent intent = new Intent(ComplaintDetailActivity.this, AdminDashboardActivity.class);
            startActivity(intent);
        });
    }
} 