package com.example.cityserve;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class AdminDashboardActivity extends AppCompatActivity {

    private RecyclerView complaintsRecyclerView;
    private Button manageUsersButton, manageComplaintsButton;
    private ImageButton searchButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        complaintsRecyclerView = findViewById(R.id.complaintsRecyclerView);
        manageUsersButton = findViewById(R.id.manageUsersButton);
        manageComplaintsButton = findViewById(R.id.manageComplaintsButton);
        searchButton = findViewById(R.id.searchButton);

        setupRecyclerView();
        setClickListeners();
    }

    private void setupRecyclerView() {
        List<Complaint> complaints = new ArrayList<>();
        complaints.add(new Complaint("Noise Complaint", "3h ago", R.drawable.potholefst));
        complaints.add(new Complaint("Littering Issue", "2d ago", R.drawable.pothole));
        complaints.add(new Complaint("Broken Sidewalk", "3w ago", R.drawable.potholefst1));

        ComplaintAdapter adapter = new ComplaintAdapter(complaints);
        complaintsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        complaintsRecyclerView.setAdapter(adapter);
    }

    private void setClickListeners() {
        searchButton.setOnClickListener(v ->
                Toast.makeText(this, "Search functionality not implemented yet", Toast.LENGTH_SHORT).show()
        );

        manageUsersButton.setOnClickListener(v -> {
            Intent intent = new Intent(AdminDashboardActivity.this, AdminActivity.class);
            startActivity(intent);
        });

        manageComplaintsButton.setOnClickListener(v -> {
            Intent intent = new Intent(AdminDashboardActivity.this, ComplaintDetailActivity.class);
            startActivity(intent);
        });
    }

    // Complaint model class
    private static class Complaint {
        private final String title;
        private final String time;
        private final int imageResourceId;

        public Complaint(String title, String time, int imageResourceId) {
            this.title = title;
            this.time = time;
            this.imageResourceId = imageResourceId;
        }

        public String getTitle() { return title; }
        public String getTime() { return time; }
        public int getImageResourceId() { return imageResourceId; }
    }

    // Adapter class
    private static class ComplaintAdapter extends RecyclerView.Adapter<ComplaintAdapter.ComplaintViewHolder> {
        private final List<Complaint> complaints;

        public ComplaintAdapter(List<Complaint> complaints) {
            this.complaints = complaints;
        }

        @NonNull
        @Override
        public ComplaintViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_complaint, parent, false);
            return new ComplaintViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ComplaintViewHolder holder, int position) {
            Complaint complaint = complaints.get(position);
            holder.titleTextView.setText(complaint.getTitle());
            holder.timeTextView.setText(complaint.getTime());
            holder.imageView.setImageResource(complaint.getImageResourceId());

            holder.itemView.setOnClickListener(v -> {
                Intent intent = new Intent(v.getContext(), ComplaintDetailActivity.class);
                v.getContext().startActivity(intent);
            });
        }

        @Override
        public int getItemCount() {
            return complaints.size();
        }

        static class ComplaintViewHolder extends RecyclerView.ViewHolder {
            ImageView imageView;
            TextView titleTextView;
            TextView timeTextView;

            public ComplaintViewHolder(@NonNull View itemView) {
                super(itemView);
                imageView = itemView.findViewById(R.id.complaintImage);
                titleTextView = itemView.findViewById(R.id.complaintTitle);
                timeTextView = itemView.findViewById(R.id.complaintTime);
            }
        }
    }
}
