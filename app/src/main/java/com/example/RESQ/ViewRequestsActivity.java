package com.example.RESQ;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;

import java.util.ArrayList;

public class ViewRequestsActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    BloodRequestAdapter adapter;
    DatabaseHelper db;
    ArrayList<BloodRequest> list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_request);

        recyclerView = findViewById(R.id.recyclerViewRequests);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        db = new DatabaseHelper(this);
        list = new ArrayList<>();

        loadRequests();
    }

    private void loadRequests() {
        Cursor cursor = db.getAllBloodRequests();

        if (cursor.getCount() == 0) {
            Toast.makeText(this, "No Requests Found", Toast.LENGTH_SHORT).show();
            return;
        }

        while (cursor.moveToNext()) {
            // BloodRequest constructor: hospital, blood, location, contact, urgency, date
            // Adjust column indices based on your database structure
            list.add(new BloodRequest(
                    cursor.getString(1),  // hospital (String)
                    cursor.getString(2),  // blood group (String)
                    cursor.getString(3),  // location (String)
                    cursor.getString(4),  // contact (String)
                    cursor.getString(5),  // urgency (String)
                    cursor.getLong(0)     // date/id (long) - changed from getInt
            ));
        }

        // Create adapter with OnItemClickListener (3rd parameter required)
        adapter = new BloodRequestAdapter(this, list, new BloodRequestAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(BloodRequest request) {
                // Handle click - Call the hospital
                String phoneNumber = request.getContact();
                Intent callIntent = new Intent(Intent.ACTION_DIAL);
                callIntent.setData(Uri.parse("tel:" + phoneNumber));
                startActivity(callIntent);
            }
        });

        recyclerView.setAdapter(adapter);
    }
}