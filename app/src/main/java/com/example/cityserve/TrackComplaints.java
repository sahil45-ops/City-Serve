package com.example.cityserve;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class TrackComplaints extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_track_complaints);

        Button btnPothole = findViewById(R.id.btnPothole);
        Button btnSewage = findViewById(R.id.btnSewage);
        Button btnElectricity = findViewById(R.id.btnElectricity);
        Button btnGarbage = findViewById(R.id.btnGarbage);

        View.OnClickListener openDetail = v -> {
            Intent intent = new Intent(TrackComplaints.this, ComplaintDetailActivity.class);
            startActivity(intent);
        };

        if (btnPothole != null) btnPothole.setOnClickListener(openDetail);
        if (btnSewage != null) btnSewage.setOnClickListener(openDetail);
        if (btnElectricity != null) btnElectricity.setOnClickListener(openDetail);
        if (btnGarbage != null) btnGarbage.setOnClickListener(openDetail);

        View navComplaints = findViewById(R.id.nav_complaints);
        if (navComplaints != null) {
            navComplaints.setOnClickListener(v -> {
                Intent intent = new Intent(TrackComplaints.this, Complaints.class);
                startActivity(intent);
            });
        }

        View navStatistic = findViewById(R.id.nav_Statistic);
        if (navStatistic != null) {
            navStatistic.setOnClickListener(v -> {
                Intent intent = new Intent(TrackComplaints.this, Statistic.class);
                startActivity(intent);
            });
        }

        View navProfile = findViewById(R.id.nav_profile);
        if (navProfile != null) {
            navProfile.setOnClickListener(v -> {
                Intent intent = new Intent(TrackComplaints.this, profile.class);
                startActivity(intent);
            });
        }

        ImageView backButton = findViewById(R.id.backButton);
        if (backButton != null) {
            backButton.setOnClickListener(v -> finish());
        }
    }
}
