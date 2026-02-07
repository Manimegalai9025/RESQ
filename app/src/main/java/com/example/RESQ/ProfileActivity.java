package com.example.RESQ;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {
    private TextView tvName, tvEmail, tvPhone, tvRole;
    private Button btnEditProfile, btnLogout;
    private DatabaseHelper db;
    private SharedPreferences sp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // Initialize views
        tvName = findViewById(R.id.tvName);
        tvEmail = findViewById(R.id.tvEmail);
        tvPhone = findViewById(R.id.tvPhone);
        tvRole = findViewById(R.id.tvRole);
        btnEditProfile = findViewById(R.id.btnEditProfile);
        btnLogout = findViewById(R.id.btnLogout);

        db = new DatabaseHelper(this);
        sp = getSharedPreferences("BloodLinkPrefs", MODE_PRIVATE);

        // Load user data
        loadUserData();

        // Edit Profile
        btnEditProfile.setOnClickListener(v ->
                Toast.makeText(this, "Edit Profile - Coming Soon", Toast.LENGTH_SHORT).show()
        );

        // Logout
        btnLogout.setOnClickListener(v -> {
            sp.edit().clear().apply();
            Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }

    private void loadUserData() {
        String email = sp.getString("email", "");
        String role = sp.getString("role", "");

        if (!email.isEmpty()) {
            // Get user data from database
            String name = db.getUserName(email);

            tvName.setText(name.isEmpty() ? "User" : name);
            tvEmail.setText(email);
            tvPhone.setText("+91 XXXXXXXXXX"); // You can add phone to SharedPreferences if needed
            tvRole.setText(role.equalsIgnoreCase("donor") ? "Blood Donor" : "Hospital");
        }
    }
}