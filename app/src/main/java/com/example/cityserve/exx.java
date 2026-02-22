package com.example.cityserve;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Arrays;
import java.util.List;

import android.view.View;

public class exx extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exx);

        // Initialize the back button and set a click listener to finish the current activity
        ImageView backButton = findViewById(R.id.backButton);
        backButton.setOnClickListener(v -> finish());

        // Set up ViewPager2 for the first card (image slider)
        ViewPager2 viewPagerCard1 = findViewById(R.id.viewPagerCard1);
        LinearLayout dotsIndicatorCard1 = findViewById(R.id.dotsIndicatorCard1);

        // List of image resources for the first card
        List<Integer> imagesCard1 = Arrays.asList(R.drawable.potholefst, R.drawable.potholefst1);

        // Adapter to show images in ViewPager2
        ImageSliderAdapter adapter1 = new ImageSliderAdapter(this, imagesCard1);
        viewPagerCard1.setAdapter(adapter1);

        // Set up dot indicators for the first ViewPager
        setupDotsIndicator(dotsIndicatorCard1, imagesCard1.size(), viewPagerCard1);

        // Set up ViewPager2 for the second card (another image slider)
        ViewPager2 viewPagerCard2 = findViewById(R.id.viewPagerCard2);
        LinearLayout dotsIndicatorCard2 = findViewById(R.id.dotsIndicatorCard2);

        // List of image resources for the second card
        List<Integer> imagesCard2 = Arrays.asList(R.drawable.pothole, R.drawable.potholesnd2);

        // Adapter for the second ViewPager
        ImageSliderAdapter adapter2 = new ImageSliderAdapter(this, imagesCard2);
        viewPagerCard2.setAdapter(adapter2);

        // Set up dot indicators for the second ViewPager
        setupDotsIndicator(dotsIndicatorCard2, imagesCard2.size(), viewPagerCard2);

        // Bottom navigation bar - setting up three buttons to navigate between screens
        LinearLayout navComplaints = findViewById(R.id.nav_complaints);
        LinearLayout navQuickActions = findViewById(R.id.nav_quick_actions);
        LinearLayout navProfile = findViewById(R.id.nav_profile);

        // Navigate to complaints (home screen)
        navComplaints.setOnClickListener(v -> {
            Intent intent = new Intent(exx.this, home.class);
            startActivity(intent);
        });

        // Navigate to quick actions/statistics screen
        navQuickActions.setOnClickListener(v -> {
            Intent intent = new Intent(exx.this, Statistic.class);
            startActivity(intent);
        });

        // Navigate to user profile screen
        navProfile.setOnClickListener(v -> {
            Intent intent = new Intent(exx.this, profile.class);
            startActivity(intent);
        });
    }

    /**
     * Sets up a dots indicator layout for a given ViewPager2
     *
     * @param dotsLayout Layout container for the dots
     * @param count Number of pages/images
     * @param viewPager Associated ViewPager2 instance
     */
    private void setupDotsIndicator(LinearLayout dotsLayout, int count, ViewPager2 viewPager) {
        ImageView[] dots = new ImageView[count];
        dotsLayout.removeAllViews(); // Clear existing dots if any

        // Create and add dots (inactive state by default)
        for (int i = 0; i < count; i++) {
            dots[i] = new ImageView(this);
            dots[i].setImageResource(R.drawable.dot_inactive);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT);

            params.setMargins(8, 0, 8, 0); // Margin between dots

























            dotsLayout.addView(dots[i], params);
        }

        // Set the first dot as active initially
        if (count > 0) dots[0].setImageResource(R.drawable.dot_active);

        // Change active dot as user scrolls through pages
        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                for (int i = 0; i < count; i++) {
                    dots[i].setImageResource(i == position ? R.drawable.dot_active : R.drawable.dot_inactive);
                }
            }
        });
    }
}
