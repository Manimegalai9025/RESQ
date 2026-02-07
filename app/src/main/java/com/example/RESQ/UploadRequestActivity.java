package com.example.RESQ;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class UploadRequestActivity extends AppCompatActivity {

    private EditText etHospitalName, etLocation, etContactNumber, etUnitsNeeded;
    private Spinner spinnerBloodGroup, spinnerUrgency;
    private Button btnSubmitRequest;
    private DatabaseHelper dbHelper; // Add DatabaseHelper reference

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        super.setContentView(R.layout.activity_upload_request);

        // Step 1: Initialize DatabaseHelper
        dbHelper = new DatabaseHelper(this);

        // Initialize views
        etHospitalName = findViewById(R.id.etHospitalName);
        etLocation = findViewById(R.id.etLocation);
        etContactNumber = findViewById(R.id.etContactNumber);
        etUnitsNeeded = findViewById(R.id.etUnitsNeeded);
        spinnerBloodGroup = findViewById(R.id.spinnerBloodGroup);
        spinnerUrgency = findViewById(R.id.spinnerUrgency);
        btnSubmitRequest = findViewById(R.id.btnSubmitRequest);

        // Setup Blood Group Spinner
        String[] bloodGroups = {"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"};
        ArrayAdapter<String> bloodAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, bloodGroups);
        bloodAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerBloodGroup.setAdapter(bloodAdapter);

        // Setup Urgency Spinner
        String[] urgencyLevels = {"Normal", "Urgent", "Critical"};
        ArrayAdapter<String> urgencyAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, urgencyLevels);
        urgencyAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerUrgency.setAdapter(urgencyAdapter);

        // Submit Button Click Listener
        btnSubmitRequest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                submitBloodRequest();
            }
        });
    }

    private void submitBloodRequest() {
        // Step 2: Get all values from UI
        String hospitalName = etHospitalName.getText().toString().trim();
        String location = etLocation.getText().toString().trim();
        String contact = etContactNumber.getText().toString().trim();
        String unitsStr = etUnitsNeeded.getText().toString().trim();
        String bloodGroup = spinnerBloodGroup.getSelectedItem().toString();
        String urgency = spinnerUrgency.getSelectedItem().toString();

        // Step 3: Validate inputs
        if (hospitalName.isEmpty()) {
            showToast("Please enter hospital name");
            etHospitalName.requestFocus();
            return;
        }
        if (location.isEmpty()) {
            showToast("Please enter location");
            etLocation.requestFocus();
            return;
        }
        if (contact.isEmpty()) {
            showToast("Please enter contact number");
            etContactNumber.requestFocus();
            return;
        }
        if (unitsStr.isEmpty()) {
            showToast("Please enter units needed");
            etUnitsNeeded.requestFocus();
            return;
        }

        // Validate phone number (basic validation)
        if (!isValidPhoneNumber(contact)) {
            showToast("Please enter a valid 10-digit phone number");
            etContactNumber.requestFocus();
            return;
        }

        // Validate units (should be a number and > 0)
        int units = 0;
        try {
            units = Integer.parseInt(unitsStr);
            if (units <= 0) {
                showToast("Units needed must be greater than 0");
                etUnitsNeeded.requestFocus();
                return;
            }
        } catch (NumberFormatException e) {
            showToast("Please enter a valid number for units");
            etUnitsNeeded.requestFocus();
            return;
        }

        // Step 4: Create combined blood group and units string
        String bloodNeeded = bloodGroup + " (" + units + " units)";

        // Step 5: Call addBloodRequest() method from DatabaseHelper
        boolean isSuccess = dbHelper.addBloodRequest(
                hospitalName,
                bloodNeeded,
                location,
                contact,
                urgency
        );

        // Step 6: Show Toast message based on result
        if (isSuccess) {
            showToast("Blood request posted successfully!");

            // Optional: Clear all fields after successful submission
            clearFormFields();

            // Optional: Go back to previous activity after 2 seconds
            // new Handler().postDelayed(() -> finish(), 2000);

        } else {
            showToast("Failed to post blood request. Please try again.");
        }
    }

    // Helper method to show Toast messages
    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    // Helper method to validate phone number
    private boolean isValidPhoneNumber(String phone) {
        // Simple validation - 10 digits
        String phonePattern = "^[0-9]{10}$";
        return phone.matches(phonePattern);
    }

    // Helper method to clear form fields
    private void clearFormFields() {
        etHospitalName.setText("");
        etLocation.setText("");
        etContactNumber.setText("");
        etUnitsNeeded.setText("");
        spinnerBloodGroup.setSelection(0);
        spinnerUrgency.setSelection(0);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Close database connection if needed
        // Note: DatabaseHelper handles closing automatically
    }
}