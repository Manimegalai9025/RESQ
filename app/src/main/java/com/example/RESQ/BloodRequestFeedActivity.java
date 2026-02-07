package com.example.RESQ;

import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class BloodRequestFeedActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private TextView tvEmptyState;
    private DatabaseHelper db;
    private BloodRequestAdapter adapter;
    private List<BloodRequest> requestList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_blood_request_feed);

        recyclerView = findViewById(R.id.rvRequests);
        tvEmptyState = findViewById(R.id.tvEmptyState);
        db = new DatabaseHelper(this);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setHasFixedSize(true);

        // Add sample data if empty
        Cursor c = db.getAllBloodRequests();
        if (c != null && c.getCount() == 0) {
            db.addBloodRequest("Apollo Hospital", "O+", "Chennai", "9876543210", "Critical");
            db.addBloodRequest("Fortis Hospital", "A+", "Mumbai", "9988776655", "Urgent");
            db.addBloodRequest("AIIMS", "O-", "Hyderabad", "9090909090", "Critical");
        }
        if (c != null) c.close();

        loadBloodRequests();
    }

    private void loadBloodRequests() {
        requestList = new ArrayList<>();
        Cursor cursor = db.getAllBloodRequests();

        if (cursor != null && cursor.moveToFirst()) {
            do {
                String hospital = cursor.getString(cursor.getColumnIndexOrThrow("hospital_name"));
                String blood = cursor.getString(cursor.getColumnIndexOrThrow("blood_needed"));
                String location = cursor.getString(cursor.getColumnIndexOrThrow("location"));
                String contact = cursor.getString(cursor.getColumnIndexOrThrow("contact"));
                String urgency = cursor.getString(cursor.getColumnIndexOrThrow("urgency"));
                long date = cursor.getLong(cursor.getColumnIndexOrThrow("date"));

                BloodRequest request = new BloodRequest(hospital, blood, location, contact, urgency, date);
                requestList.add(request);
            } while (cursor.moveToNext());
            cursor.close();
        }

        if (requestList.isEmpty()) {
            tvEmptyState.setVisibility(android.view.View.VISIBLE);
            recyclerView.setVisibility(android.view.View.GONE);
        } else {
            tvEmptyState.setVisibility(android.view.View.GONE);
            recyclerView.setVisibility(android.view.View.VISIBLE);

            adapter = new BloodRequestAdapter(this, requestList, request -> {
                // On item click - Call hospital
                Intent callIntent = new Intent(Intent.ACTION_DIAL);
                callIntent.setData(Uri.parse("tel:" + request.getContact()));
                startActivity(callIntent);
            });
            recyclerView.setAdapter(adapter);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadBloodRequests(); // Refresh on resume
    }
}