package com.example.RESQ;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RequestDetailsActivity extends AppCompatActivity {

    private TextView tvRequestInfo, tvHospitalName, tvBloodGroup, tvLocation, tvContactNumber;
    private Button btnCallHospital, btnIWantToHelp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_request_details);

        tvRequestInfo = findViewById(R.id.tvRequestInfo);
        tvHospitalName = findViewById(R.id.tvHospitalName);
        tvBloodGroup = findViewById(R.id.tvBloodGroup);
        tvLocation = findViewById(R.id.tvLocation);
        tvContactNumber = findViewById(R.id.tvContactNumber);
        btnCallHospital = findViewById(R.id.btnCallHospital);
        btnIWantToHelp = findViewById(R.id.btnIWantToHelp);

        // Get request info from intent
        String requestInfo = getIntent().getStringExtra("REQUEST_INFO");
        if (requestInfo != null) {
            tvRequestInfo.setText(requestInfo);
        }

        // Sample data
        tvHospitalName.setText("Apollo Hospital");
        tvBloodGroup.setText("Blood Group Needed: O+");
        tvLocation.setText("Location: Chennai, Tamil Nadu");
        tvContactNumber.setText("Contact: +91 9876543210");

        // Call Hospital
        btnCallHospital.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:+919876543210"));
                startActivity(intent);
            }
        });

        // I Want to Help
        btnIWantToHelp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(RequestDetailsActivity.this,
                        "Thank you! Hospital will be notified.", Toast.LENGTH_LONG).show();
                finish();
            }
        });
    }
}