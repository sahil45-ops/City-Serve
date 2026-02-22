package com.example.cityserve;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class NewComplaintActivity extends AppCompatActivity {
    private static final int PICK_IMAGE_REQUEST = 1;
    private EditText editTextTitle, editTextDescription, editTextLocation;
    private Spinner spinnerCategory;
    private ImageView imagePhoto, imageMap, backButton;
    private Button buttonSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_new_complaint);

        // Initialize views
        editTextTitle = findViewById(R.id.editTextTitle);
        editTextDescription = findViewById(R.id.editTextDescription);
        editTextLocation = findViewById(R.id.editTextLocation);
        spinnerCategory = findViewById(R.id.spinnerCategory);
        imagePhoto = findViewById(R.id.imagePhoto);
        imageMap = findViewById(R.id.imageMap);
        buttonSubmit = findViewById(R.id.buttonSubmit);
        backButton = findViewById(R.id.backButton);

        // Setup category spinner
        setupCategorySpinner();

        // Set click listeners
        setClickListeners();
    }

    private void setupCategorySpinner() {
        String[] categories = {"Road Maintenance", "Garbage Collection", "Street Lights", 
                             "Water Supply", "Sewage", "Noise Pollution", "Other"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, 
            android.R.layout.simple_spinner_item, categories);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(adapter);
    }

    private void setClickListeners() {
        backButton.setOnClickListener(v -> finish());

        imagePhoto.setOnClickListener(v -> {
            Intent intent = new Intent();
            intent.setType("image/*");
            intent.setAction(Intent.ACTION_GET_CONTENT);
            startActivityForResult(Intent.createChooser(intent, "Select Picture"), PICK_IMAGE_REQUEST);
        });

        imageMap.setOnClickListener(v -> {
            // TODO: Implement map selection
            Toast.makeText(this, "Map selection not implemented yet", Toast.LENGTH_SHORT).show();
        });

        buttonSubmit.setOnClickListener(v -> {
            if (validateForm()) {
                submitComplaint();
            }
        });
    }

    private boolean validateForm() {
        if (editTextTitle.getText().toString().trim().isEmpty()) {
            editTextTitle.setError("Title is required");
            return false;
        }
        if (editTextDescription.getText().toString().trim().isEmpty()) {
            editTextDescription.setError("Description is required");
            return false;
        }
        if (editTextLocation.getText().toString().trim().isEmpty()) {
            editTextLocation.setError("Location is required");
            return false;
        }
        return true;
    }

    private void submitComplaint() {
        // TODO: Implement actual complaint submission
        Toast.makeText(this, "Complaint submitted successfully!", Toast.LENGTH_SHORT).show();
        finish();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == Activity.RESULT_OK && 
            data != null && data.getData() != null) {
            imagePhoto.setImageURI(data.getData());
        }
    }
} 