package com.example.RESQ;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DonorDashboardActivity extends AppCompatActivity {

    private TextView tvWelcome;
    private Button btnCheckEligibility, btnViewRequests, btnDonationHistory, btnFindHospitals, btnProfile, btnLogout;
    private SharedPreferences sp;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_donor_dashboard);

        // Initialize ALL 6 buttons
        tvWelcome = findViewById(R.id.tvWelcome);
        btnCheckEligibility = findViewById(R.id.btnCheckEligibility);
        btnViewRequests = findViewById(R.id.btnViewRequests);
        btnDonationHistory = findViewById(R.id.btnDonationHistory);
        btnFindHospitals = findViewById(R.id.btnFindHospitals);
        btnProfile = findViewById(R.id.btnProfile);
        btnLogout = findViewById(R.id.btnLogout);

        sp = getSharedPreferences("BloodLinkPrefs", MODE_PRIVATE);
        db = new DatabaseHelper(this);

        // Set welcome message
        String email = sp.getString("email", "");
        if (!email.isEmpty()) {
            String name = db.getUserName(email);
            tvWelcome.setText("Welcome, " + (name.isEmpty() ? "Donor" : name) + "!");
        }

        // Button actions
        btnCheckEligibility.setOnClickListener(v ->
                startActivity(new Intent(this, EligibilityActivity.class)));

        btnViewRequests.setOnClickListener(v ->
                startActivity(new Intent(this, BloodRequestFeedActivity.class)));

        // Donation History - Create simple activity
        btnDonationHistory.setOnClickListener(v -> {
            Intent intent = new Intent(this, SimpleHistoryActivity.class);
            startActivity(intent);
        });

        // Find Hospitals - Open Google Maps
        btnFindHospitals.setOnClickListener(v -> {
            Uri gmmIntentUri = Uri.parse("geo:0,0?q=hospitals+near+me");
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
            mapIntent.setPackage("com.google.android.apps.maps");

            // Check if Google Maps is installed
            if (mapIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(mapIntent);
            } else {
                // Fallback to web browser or other map apps
                Uri webUri = Uri.parse("https://www.google.com/maps/search/hospitals+near+me");
                Intent webIntent = new Intent(Intent.ACTION_VIEW, webUri);
                startActivity(webIntent);
            }
        });

        // Profile - Should already work
        btnProfile.setOnClickListener(v ->
                startActivity(new Intent(this, ProfileActivity.class)));

        btnLogout.setOnClickListener(v -> {
            sp.edit().clear().apply();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
    }
}