package com.example.RESQ;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SignupActivity extends AppCompatActivity {
    private static final String TAG = "SignupActivity";

    private EditText etName, etEmail, etPhone, etPassword, etConfirmPassword;
    private RadioGroup rgRole;
    private RadioButton rbDonor, rbHospital;
    private Button btnSignup;
    private TextView tvLogin;
    private DatabaseHelper dbHelper;
    private ProgressDialog progressDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        // Initialize views
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        rgRole = findViewById(R.id.rgRole);
        rbDonor = findViewById(R.id.rbDonor);
        rbHospital = findViewById(R.id.rbHospital);
        btnSignup = findViewById(R.id.btnSignup);
        tvLogin = findViewById(R.id.tvLogin);

        dbHelper = new DatabaseHelper(this);
        progressDialog = new ProgressDialog(this);
        progressDialog.setMessage("Creating account...");
        progressDialog.setCancelable(false);

        tvLogin.setOnClickListener(v -> {
            startActivity(new Intent(SignupActivity.this, LoginActivity.class));
            finish();
        });

        btnSignup.setOnClickListener(v -> registerUser());
    }

    private void registerUser() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String confirmPassword = etConfirmPassword.getText().toString().trim();

        // ========== VALIDATION ==========
        if (name.isEmpty()) {
            etName.setError("Name required");
            etName.requestFocus();
            return;
        }

        if (email.isEmpty()) {
            etEmail.setError("Email required");
            etEmail.requestFocus();
            return;
        }

        if (!email.contains("@") || !email.contains(".")) {
            etEmail.setError("Invalid email format");
            etEmail.requestFocus();
            return;
        }

        if (phone.isEmpty()) {
            etPhone.setError("Phone required");
            etPhone.requestFocus();
            return;
        }

        if (phone.length() < 10) {
            etPhone.setError("Invalid phone number");
            etPhone.requestFocus();
            return;
        }

        if (password.isEmpty()) {
            etPassword.setError("Password required");
            etPassword.requestFocus();
            return;
        }

        if (password.length() < 6) {
            etPassword.setError("Password must be at least 6 characters");
            etPassword.requestFocus();
            return;
        }

        if (!password.equals(confirmPassword)) {
            etConfirmPassword.setError("Passwords do not match");
            etConfirmPassword.requestFocus();
            return;
        }

        // ========== GET ROLE ==========
        int selectedRoleId = rgRole.getCheckedRadioButtonId();
        if (selectedRoleId == -1) {
            Toast.makeText(this, "Please select your role (Donor or Hospital)", Toast.LENGTH_LONG).show();
            return;
        }

        // Get the role properly
        String role;
        if (selectedRoleId == R.id.rbDonor) {
            role = "donor";
            Log.d(TAG, "✓ Role selected: DONOR");
        } else {
            role = "hospital";
            Log.d(TAG, "✓ Role selected: HOSPITAL");
        }

        // Show loading
        progressDialog.show();

        // ========== DATABASE OPERATION IN BACKGROUND ==========
        final String finalRole = role;
        new Thread(() -> {
            boolean emailExists = dbHelper.emailExists(email);
            boolean success = false;

            if (!emailExists) {
                Log.d(TAG, "→ Attempting to register user...");
                Log.d(TAG, "   Email: " + email);
                Log.d(TAG, "   Name: " + name);
                Log.d(TAG, "   Phone: " + phone);
                Log.d(TAG, "   Role: " + finalRole);

                success = dbHelper.registerUser(email, password, name, phone, finalRole);

                if (success) {
                    Log.d(TAG, "✓ Registration successful!");

                    // Verify the registration
                    String verifyRole = dbHelper.getUserRole(email);
                    Log.d(TAG, "✓ Verified role in database: " + verifyRole);
                } else {
                    Log.e(TAG, "✗ Registration FAILED!");
                }
            } else {
                Log.e(TAG, "✗ Email already exists: " + email);
            }

            // Update UI on main thread
            final boolean finalSuccess = success;
            final boolean finalEmailExists = emailExists;
            runOnUiThread(() -> {
                progressDialog.dismiss();

                if (finalEmailExists) {
                    Toast.makeText(this, "❌ Email already registered", Toast.LENGTH_SHORT).show();
                } else if (finalSuccess) {
                    Toast.makeText(this, "✅ Registration successful!\nPlease login.", Toast.LENGTH_LONG).show();

                    // Debug: Print all users
                    dbHelper.printAllUsers();

                    // Go to login
                    Intent intent = new Intent(SignupActivity.this, LoginActivity.class);
                    intent.putExtra("email", email); // Pre-fill email in login
                    startActivity(intent);
                    finish();
                } else {
                    Toast.makeText(this, "❌ Registration failed. Please try again.", Toast.LENGTH_LONG).show();
                }
            });
        }).start();
    }
}