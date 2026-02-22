package com.example.cityserve;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.io.IOException;

public class profile extends AppCompatActivity {
    private static final int PICK_IMAGE_REQUEST = 1; // Request code for image picker

    // UI elements
    private ImageView profileImageView, backButton;
    private EditText etFullName, etUsername, etBio, etLocation;
    private Button btnEditPhoto, btnSave, btnLogout;
    private Uri imageUri; // To store selected image URI

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile); // Set the layout for this activity

        // Find all UI components from layout
        backButton = findViewById(R.id.backButton);
        profileImageView = findViewById(R.id.profileImageView);
        etFullName = findViewById(R.id.etFullName);
        etUsername = findViewById(R.id.etUsername);
        etBio = findViewById(R.id.etBio);
        etLocation = findViewById(R.id.etLocation);
        btnEditPhoto = findViewById(R.id.btnEditPhoto);
        btnSave = findViewById(R.id.btnSaveProfile);
        btnLogout = findViewById(R.id.btnLogout);

        // Go back to previous screen when back button is clicked
        backButton.setOnClickListener(v -> finish());

        // Load saved profile data if available
        loadProfile();

        // Open gallery to pick image when 'Edit Photo' is clicked
        btnEditPhoto.setOnClickListener(v -> pickImage());

        // Save profile info to SharedPreferences when 'Save' is clicked
        btnSave.setOnClickListener(v -> saveProfile());

        // Log out the user
        btnLogout.setOnClickListener(v -> {
            SharedPreferences sharedPreferences = getSharedPreferences("AppPrefs", MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putBoolean("isLoggedIn", false); // Mark user as logged out
            editor.apply();

            // Redirect to login screen and clear the back stack
            Intent intent = new Intent(profile.this, Login.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });

        // Bottom Navigation: Statistic
        findViewById(R.id.nav_Statistic).setOnClickListener(v -> {
            Intent intent = new Intent(profile.this, Statistic.class);
            startActivity(intent);
            finish();
        });

        // Bottom Navigation: Complaints
        findViewById(R.id.nav_complaints).setOnClickListener(v -> {
            Intent intent = new Intent(profile.this, Complaints.class);
            startActivity(intent);
            finish();
        });

        // Bottom Navigation: Profile (current page)
        findViewById(R.id.nav_profile).setOnClickListener(v -> {
            Toast.makeText(profile.this, "You are already on Profile", Toast.LENGTH_SHORT).show();
        });
    }

    // Opens image picker to select profile photo
    private void pickImage() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(intent, PICK_IMAGE_REQUEST);
    }

    // Handle result from image picker
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == Activity.RESULT_OK && data != null && data.getData() != null) {
            imageUri = data.getData(); // Get selected image URI
            try {
                Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), imageUri);
                profileImageView.setImageBitmap(bitmap); // Display selected image
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    // Save user profile details using SharedPreferences
    private void saveProfile() {
        SharedPreferences prefs = getSharedPreferences("profile", MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString("fullName", etFullName.getText().toString());
        editor.putString("username", etUsername.getText().toString());
        editor.putString("bio", etBio.getText().toString());
        editor.putString("location", etLocation.getText().toString());
        if (imageUri != null) {
            editor.putString("imageUri", imageUri.toString()); // Save image URI if available
        }
        editor.apply(); // Commit changes
        Toast.makeText(this, "Profile saved!", Toast.LENGTH_SHORT).show();
    }

    // Load previously saved profile data
    private void loadProfile() {
        SharedPreferences prefs = getSharedPreferences("profile", MODE_PRIVATE);
        etFullName.setText(prefs.getString("fullName", ""));
        etUsername.setText(prefs.getString("username", ""));
        etBio.setText(prefs.getString("bio", ""));
        etLocation.setText(prefs.getString("location", ""));

        String uriString = prefs.getString("imageUri", null);
        if (uriString != null) {
            imageUri = Uri.parse(uriString); // Parse saved URI
            try {
                Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), imageUri);
                profileImageView.setImageBitmap(bitmap); // Load and display saved image
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            // Set default profile picture if no image is saved
            profileImageView.setImageResource(R.drawable.default_dp);
        }
    }
}
