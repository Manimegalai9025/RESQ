package com.example.RESQ;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.RESQ.api.ApiClient;
import com.example.RESQ.api.ApiService;
import com.example.RESQ.models.Donor;
import com.example.RESQ.models.EligibilityResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class EligibilityActivity extends AppCompatActivity {

    private EditText etAge, etWeight, etMonthsSinceDonation;
    private RadioGroup rgGender, rgMedicalConditions;
    private Spinner spinnerBloodGroup, spinnerCity;
    private Button btnCheckEligibility;
    private ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_eligibility);

        // Initialize views
        etAge = findViewById(R.id.etAge);
        etWeight = findViewById(R.id.etWeight);
        etMonthsSinceDonation = findViewById(R.id.etMonthsSinceDonation);
        rgGender = findViewById(R.id.rgGender);
        rgMedicalConditions = findViewById(R.id.rgMedicalConditions);
        spinnerBloodGroup = findViewById(R.id.spinnerBloodGroup);
        spinnerCity = findViewById(R.id.spinnerCity);
        btnCheckEligibility = findViewById(R.id.btnCheckEligibility);
        progressBar = findViewById(R.id.progressBar);

        // Setup Blood Group Spinner
        String[] bloodGroups = {
                "A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-",
                "Bombay Blood Group", "Rh-null"
        };
        ArrayAdapter<String> bloodAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, bloodGroups);
        bloodAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerBloodGroup.setAdapter(bloodAdapter);

        // Setup City Spinner
        String[] cities = {"Chennai", "Mumbai", "Delhi", "Bangalore", "Kolkata", "Hyderabad"};
        ArrayAdapter<String> cityAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, cities);
        cityAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCity.setAdapter(cityAdapter);

        // Button Click
        btnCheckEligibility.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkEligibility();
            }
        });
    }

    private void checkEligibility() {
        // Validate inputs
        if (!validateInputs()) {
            return;
        }

        // Get values
        int age = Integer.parseInt(etAge.getText().toString().trim());
        double weight = Double.parseDouble(etWeight.getText().toString().trim());
        int monthsSinceDonation = Integer.parseInt(etMonthsSinceDonation.getText().toString().trim());

        // Get gender (0 = Female, 1 = Male)
        int selectedGenderId = rgGender.getCheckedRadioButtonId();
        RadioButton selectedGender = findViewById(selectedGenderId);
        int gender = selectedGender.getText().toString().equals("Male") ? 1 : 0;

        // Get medical conditions (0 = No, 1 = Yes)
        int selectedMedicalId = rgMedicalConditions.getCheckedRadioButtonId();
        RadioButton selectedMedical = findViewById(selectedMedicalId);
        int medicalConditions = selectedMedical.getText().toString().equals("Yes") ? 1 : 0;

        String bloodGroup = spinnerBloodGroup.getSelectedItem().toString();
        String city = spinnerCity.getSelectedItem().toString();

        // Fixed latitude and longitude for Chennai (you can update this)
        double latitude = 13.0827;
        double longitude = 80.2707;

        // Create Donor object
        Donor donor = new Donor(age, gender, bloodGroup, medicalConditions,
                monthsSinceDonation, weight, city, latitude, longitude);

        // Show progress
        progressBar.setVisibility(View.VISIBLE);
        btnCheckEligibility.setEnabled(false);

        // Call API
        ApiService apiService = ApiClient.getClient().create(ApiService.class);
        Call<EligibilityResponse> call = apiService.checkEligibility(donor);

        call.enqueue(new Callback<EligibilityResponse>() {
            @Override
            public void onResponse(Call<EligibilityResponse> call, Response<EligibilityResponse> response) {
                progressBar.setVisibility(View.GONE);
                btnCheckEligibility.setEnabled(true);

                if (response.isSuccessful() && response.body() != null) {
                    String result = response.body().getEligible();

                    // Navigate to Result Activity
                    Intent intent = new Intent(EligibilityActivity.this, ResultActivity.class);
                    intent.putExtra("RESULT", result);
                    startActivity(intent);
                } else {
                    Toast.makeText(EligibilityActivity.this,
                            "Error: " + response.message(), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<EligibilityResponse> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                btnCheckEligibility.setEnabled(true);

                Toast.makeText(EligibilityActivity.this,
                        "Connection Error: " + t.getMessage() +
                                "\n\nMake sure Flask server is running!",
                        Toast.LENGTH_LONG).show();
            }
        });
    }

    private boolean validateInputs() {
        // Validate Age
        if (etAge.getText().toString().trim().isEmpty()) {
            etAge.setError("Age is required");
            etAge.requestFocus();
            return false;
        }

        int age = Integer.parseInt(etAge.getText().toString().trim());
        if (age < 18 || age > 65) {
            etAge.setError("Age must be between 18 and 65");
            etAge.requestFocus();
            return false;
        }

        // Validate Weight
        if (etWeight.getText().toString().trim().isEmpty()) {
            etWeight.setError("Weight is required");
            etWeight.requestFocus();
            return false;
        }

        double weight = Double.parseDouble(etWeight.getText().toString().trim());
        if (weight < 50) {
            etWeight.setError("Weight must be at least 50 kg");
            etWeight.requestFocus();
            return false;
        }

        // Validate Months Since Donation
        if (etMonthsSinceDonation.getText().toString().trim().isEmpty()) {
            etMonthsSinceDonation.setError("This field is required");
            etMonthsSinceDonation.requestFocus();
            return false;
        }

        // Validate Gender
        if (rgGender.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, "Please select gender", Toast.LENGTH_SHORT).show();
            return false;
        }

        // Validate Medical Conditions
        if (rgMedicalConditions.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, "Please select medical condition status", Toast.LENGTH_SHORT).show();
            return false;
        }

        return true;
    }
}