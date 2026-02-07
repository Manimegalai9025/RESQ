package com.example.RESQ;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Check if user is already logged in
        checkLoginStatus();
    }

    private void checkLoginStatus() {
        SharedPreferences sp = getSharedPreferences("BloodLinkPrefs", MODE_PRIVATE);
        String email = sp.getString("email", null);
        boolean isLoggedIn = sp.getBoolean("is_logged_in", false);

        if (isLoggedIn && email != null) {
            // User is already logged in
            DatabaseHelper db = new DatabaseHelper(this);
            String role = db.getUserRole(email);

            if (role != null) {
                if (role.equalsIgnoreCase("donor")) {
                    startActivity(new Intent(this, DonorDashboardActivity.class));
                } else if (role.equalsIgnoreCase("hospital")) {
                    startActivity(new Intent(this, HospitalDashboardActivity.class));
                } else {
                    // If role not recognized, go to login
                    goToLoginAfterDelay();
                }
                finish();
                return;
            }
        }

        // If not logged in, go to login after delay
        goToLoginAfterDelay();
    }

    private void goToLoginAfterDelay() {
        // Navigate to LoginActivity after 2.5 seconds
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            Intent intent = new Intent(SplashActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        }, 2500);
    }
}