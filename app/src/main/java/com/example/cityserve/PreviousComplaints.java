package com.example.cityserve;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class PreviousComplaints extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_previous_complaints);

        // Complaint button click listeners
        Button btnPothole = findViewById(R.id.btnPothole);
        Button btnSewage = findViewById(R.id.btnSewage);
        Button btnElectricity = findViewById(R.id.btnElectricity);
        Button btnGarbage = findViewById(R.id.btnGarbage);

        btnPothole.setOnClickListener(v -> {
            Intent intent = new Intent(PreviousComplaints.this, exx.class);
            startActivity(intent);
        });

        btnSewage.setOnClickListener(v -> {
            Intent intent = new Intent(PreviousComplaints.this, exx.class);
            startActivity(intent);
        });

        btnElectricity.setOnClickListener(v -> {
            Intent intent = new Intent(PreviousComplaints.this, exx.class);
            startActivity(intent);
        });

        btnGarbage.setOnClickListener(v -> {
            Intent intent = new Intent(PreviousComplaints.this, exx.class);
            startActivity(intent);
        });

        // Bottom navigation click listeners
        findViewById(R.id.nav_complaints).setOnClickListener(v -> {
            Intent intent = new Intent(PreviousComplaints.this, Complaints.class);
            startActivity(intent);
        });

        findViewById(R.id.nav_Statistic).setOnClickListener(v -> {
            Intent intent = new Intent(PreviousComplaints.this, Statistic.class);
            startActivity(intent);
        });

        findViewById(R.id.nav_profile).setOnClickListener(v -> {
            Intent intent = new Intent(PreviousComplaints.this, profile.class);
            startActivity(intent);
        });

        // Back button click listener
        ImageView backButton = findViewById(R.id.backButton);
        backButton.setOnClickListener(v -> {
            Intent intent = new Intent(PreviousComplaints.this, home.class);
            startActivity(intent);
            finish(); // Optional: prevents going back to this activity with the back button
        });
    }
}
