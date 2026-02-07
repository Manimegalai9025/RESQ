package com.example.RESQ;

import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {
    private static final String TAG = "LoginActivity";

    private EditText etEmailPhone, etPassword;
    private Button btnLogin;
    private TextView tvSignup, tvForgotPassword;
    private DatabaseHelper dbHelper;
    private SharedPreferences sharedPreferences;
    private ProgressDialog progressDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // INITIALIZE SharedPreferences FIRST!
        sharedPreferences = getSharedPreferences("BloodLinkPrefs", MODE_PRIVATE);

        // AUTO-LOGIN CHECK
        if (sharedPreferences.getBoolean("is_logged_in", false)) {
            String role = sharedPreferences.getString("role", "");
            Log.d(TAG, "→ Auto-login detected. Role: " + role);

            if (role.equalsIgnoreCase("donor")) {
                startActivity(new Intent(this, DonorDashboardActivity.class));
            } else if (role.equalsIgnoreCase("hospital")) {
                startActivity(new Intent(this, HospitalDashboardActivity.class));
            }
            finish();
            return;
        }

        setContentView(R.layout.activity_login);

        // Initialize views
        etEmailPhone = findViewById(R.id.etEmailPhone);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvSignup = findViewById(R.id.tvSignup);
        tvForgotPassword = findViewById(R.id.tvForgotPassword);

        dbHelper = new DatabaseHelper(this);
        progressDialog = new ProgressDialog(this);
        progressDialog.setMessage("Logging in...");
        progressDialog.setCancelable(false);

        // Pre-fill email if coming from signup
        String prefillEmail = getIntent().getStringExtra("email");
        if (prefillEmail != null && !prefillEmail.isEmpty()) {
            etEmailPhone.setText(prefillEmail);
            etPassword.requestFocus();
        }

        tvSignup.setOnClickListener(v ->
                startActivity(new Intent(LoginActivity.this, SignupActivity.class)));

        btnLogin.setOnClickListener(v -> loginUser());
    }

    private void loginUser() {
        String emailPhone = etEmailPhone.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        // Validation
        if (emailPhone.isEmpty()) {
            etEmailPhone.setError("Email required");
            etEmailPhone.requestFocus();
            return;
        }

        if (password.isEmpty()) {
            etPassword.setError("Password required");
            etPassword.requestFocus();
            return;
        }

        // Show loading
        progressDialog.show();

        // RUN DATABASE OPERATIONS IN BACKGROUND THREAD
        new Thread(() -> {
            Log.d(TAG, "→ Attempting login for: " + emailPhone);

            boolean isLoggedIn = dbHelper.loginUser(emailPhone, password);
            String role = null;

            if (isLoggedIn) {
                role = dbHelper.getUserRole(emailPhone);
                Log.d(TAG, "✓ Login successful! Role: " + role);
            } else {
                Log.e(TAG, "✗ Login failed for: " + emailPhone);
            }

            // UPDATE UI ON MAIN THREAD
            final String finalRole = role;
            runOnUiThread(() -> {
                progressDialog.dismiss();

                if (isLoggedIn && finalRole != null) {
                    // Save session
                    SharedPreferences.Editor editor = sharedPreferences.edit();
                    editor.putString("email", emailPhone);
                    editor.putString("role", finalRole);
                    editor.putBoolean("is_logged_in", true);
                    editor.apply();

                    Toast.makeText(this, "✅ Login successful!", Toast.LENGTH_SHORT).show();

                    // Navigate based on role
                    Log.d(TAG, "→ Navigating to dashboard for role: " + finalRole);

                    if ("donor".equalsIgnoreCase(finalRole)) {
                        startActivity(new Intent(this, DonorDashboardActivity.class));
                    } else if ("hospital".equalsIgnoreCase(finalRole)) {
                        startActivity(new Intent(this, HospitalDashboardActivity.class));
                    } else {
                        Log.e(TAG, "✗ Unknown role: " + finalRole);
                        Toast.makeText(this, "Error: Unknown user role", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    finish();
                } else {
                    Toast.makeText(this, "❌ Invalid email or password", Toast.LENGTH_LONG).show();
                }
            });
        }).start();
    }

    @Override
    protected void onStart() {
        super.onStart();
        etPassword.setText("");
    }
}