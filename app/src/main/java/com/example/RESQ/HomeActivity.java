package com.example.RESQ;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    private Button btnEmergency, btnRequests, btnFindDonors, btnProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Initialize buttons
        btnEmergency = findViewById(R.id.btnEmergency);
        btnRequests = findViewById(R.id.btnRequests);
        btnFindDonors = findViewById(R.id.btnFindDonors);
        btnProfile = findViewById(R.id.btnProfile);

        // Emergency Alerts
        btnEmergency.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, EmergencyAlertActivity.class);
                startActivity(intent);
            }
        });

        // Blood Requests
        btnRequests.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, BloodRequestFeedActivity.class);
                startActivity(intent);
            }
        });

        // Find Donors
        btnFindDonors.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, DonorListActivity.class);
                startActivity(intent);
            }
        });

        // Profile
        btnProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, ProfileActivity.class);
                startActivity(intent);
            }
        });
    }
}