package com.example.RESQ;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class RoleSelectionActivity extends AppCompatActivity {

    private Button btnDonor, btnHospital;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_role_selection);

        // Find the buttons (they exist in your XML)
        btnDonor = findViewById(R.id.btnDonor);
        btnHospital = findViewById(R.id.btnHospital);

        // Donor click → go to Donor Dashboard
        btnDonor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(RoleSelectionActivity.this, DonorDashboardActivity.class);
                startActivity(intent);
                finish();
            }
        });

        // Hospital click → go to Hospital Dashboard
        btnHospital.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(RoleSelectionActivity.this, HospitalDashboardActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }
}