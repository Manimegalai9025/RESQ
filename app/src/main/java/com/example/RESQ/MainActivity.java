package com.example.RESQ;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button btnCheckEligibility, btnRegisterDonor, btnFindDonors;
    SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        sharedPreferences = getSharedPreferences("BloodLinkPrefs", MODE_PRIVATE);

        btnCheckEligibility = findViewById(R.id.btnCheckEligibility);
        btnRegisterDonor = findViewById(R.id.btnRegisterDonor);
        btnFindDonors = findViewById(R.id.btnFindDonors);
        // REMOVED: btnLogout = findViewById(R.id.btnLogout);

        btnCheckEligibility.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, EligibilityActivity.class)));

        btnRegisterDonor.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, RegisterDonorActivity.class)));

        btnFindDonors.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, DonorListActivity.class)));

        // REMOVED LOGOUT BUTTON CODE
    }
}