package com.example.RESQ;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;  // ← ADD THIS IMPORT

public class ResultActivity extends AppCompatActivity {

    private ImageView ivResultIcon;
    private TextView tvResultTitle, tvResultMessage;
    private Button btnBackToHome, btnCheckAgain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        // Initialize views
        ivResultIcon = findViewById(R.id.ivResultIcon);
        tvResultTitle = findViewById(R.id.tvResultTitle);
        tvResultMessage = findViewById(R.id.tvResultMessage);
        btnBackToHome = findViewById(R.id.btnBackToHome);
        btnCheckAgain = findViewById(R.id.btnCheckAgain);

        // Get result from intent
        String result = getIntent().getStringExtra("RESULT");

        // Display result
        if (result != null && result.equalsIgnoreCase("Yes")) {
            showEligibleResult();
        } else {
            showNotEligibleResult();
        }

        // Button listeners
        btnBackToHome.setOnClickListener(v -> {
            Intent intent = new Intent(ResultActivity.this, DonorDashboardActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });

        btnCheckAgain.setOnClickListener(v -> finish());
    }

    private void showEligibleResult() {
        ivResultIcon.setImageResource(android.R.drawable.checkbox_on_background);

        tvResultTitle.setText("ELIGIBLE");
        tvResultTitle.setTextColor(ContextCompat.getColor(this, com.google.android.material.R.color.material_dynamic_primary60));
        // Or use a custom color from colors.xml → recommended!
        // tvResultTitle.setTextColor(ContextCompat.getColor(this, R.color.green_success));

        tvResultMessage.setText("Congratulations! You are eligible to donate blood.\n\n" +
                "Your donation can save up to 3 lives!\n\n" +
                "Please proceed to the nearest blood bank to donate and make a difference.");
    }

    private void showNotEligibleResult() {
        ivResultIcon.setImageResource(android.R.drawable.ic_delete);

        tvResultTitle.setText("NOT ELIGIBLE");
        tvResultTitle.setTextColor(ContextCompat.getColor(this, com.google.android.material.R.color.material_dynamic_primary40));
        // Or use custom color: R.color.red_error

        tvResultMessage.setText("Unfortunately, you are not eligible to donate blood at this time.\n\n" +
                "This could be due to:\n" +
                "• Age requirements (18-65 years)\n" +
                "• Weight requirements (minimum 50 kg)\n" +
                "• Recent donation (wait 3 months)\n" +
                "• Medical conditions\n\n" +
                "Please consult with a healthcare professional for more information.");
    }
}