package com.example.RESQ;

import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class HospitalDashboardActivity extends AppCompatActivity {

    // ONLY THESE 5 BUTTONS:
    private TextView tvWelcome, tvStats, tvTotalRequests, tvUrgentCount, tvFulfilled;
    private Button btnAddRequest, btnViewRequests, btnUrgentRequests, btnDonorList, btnLogout;
    private SharedPreferences sp;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hospital_dashboard);

        // Initialize ONLY 5 buttons:
        tvWelcome = findViewById(R.id.tvWelcome);
        tvStats = findViewById(R.id.tvStats);
        tvTotalRequests = findViewById(R.id.tvTotalRequests);
        tvUrgentCount = findViewById(R.id.tvUrgentCount);
        tvFulfilled = findViewById(R.id.tvFulfilled);

        btnAddRequest = findViewById(R.id.btnAddRequest);
        btnViewRequests = findViewById(R.id.btnViewRequests);
        btnUrgentRequests = findViewById(R.id.btnUrgentRequests);
        btnDonorList = findViewById(R.id.btnDonorList);
        btnLogout = findViewById(R.id.btnLogout);

        sp = getSharedPreferences("BloodLinkPrefs", MODE_PRIVATE);
        db = new DatabaseHelper(this);

        // Set welcome message
        String email = sp.getString("email", "");
        if (!email.isEmpty()) {
            String name = db.getUserName(email);
            tvWelcome.setText("🏥 Welcome, " + (name.isEmpty() ? "Hospital Admin" : name));
        }

        // Update stats
        updateStats();

        // ONLY 5 CLICK LISTENERS:
        btnAddRequest.setOnClickListener(v ->
                startActivity(new Intent(this, UploadRequestActivity.class)));

        btnViewRequests.setOnClickListener(v ->
                startActivity(new Intent(this, ViewRequestsActivity.class)));

        btnUrgentRequests.setOnClickListener(v ->
                startActivity(new Intent(this, UrgentRequestsActivity.class)));

        btnDonorList.setOnClickListener(v ->
                startActivity(new Intent(this, DonorListActivity.class)));

        btnLogout.setOnClickListener(v -> logout());
    }

    private void updateStats() {
        Cursor allCursor = db.getAllBloodRequests();
        int total = allCursor != null ? allCursor.getCount() : 0;
        if (allCursor != null) allCursor.close();

        Cursor urgentCursor = db.getUrgentRequests();
        int urgent = urgentCursor != null ? urgentCursor.getCount() : 0;
        if (urgentCursor != null) urgentCursor.close();

        tvTotalRequests.setText(String.valueOf(total));
        tvUrgentCount.setText(String.valueOf(urgent));
        tvFulfilled.setText("0");
        tvStats.setText("📊 " + total + " Total | " + urgent + " Urgent");
    }

    private void logout() {
        sp.edit().clear().apply();
        startActivity(new Intent(this, LoginActivity.class));
        finish();
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateStats();
    }
}