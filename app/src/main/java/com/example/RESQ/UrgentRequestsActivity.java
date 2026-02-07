package com.example.RESQ;

import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class UrgentRequestsActivity extends AppCompatActivity {

    RecyclerView rv;
    DatabaseHelper db;
    ArrayList<BloodRequest> list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_request);

        rv = findViewById(R.id.recyclerViewRequests);
        rv.setLayoutManager(new LinearLayoutManager(this));

        db = new DatabaseHelper(this);
        list = new ArrayList<>();

        loadUrgentRequests();
    }

    private void loadUrgentRequests() {
        Cursor cursor = db.getUrgentRequests();

        if (cursor != null && cursor.getCount() > 0) {
            while (cursor.moveToNext()) {
                // Match the constructor: hospital, blood, location, contact, urgency, date
                list.add(new BloodRequest(
                        cursor.getString(1),  // hospital
                        cursor.getString(2),  // blood group
                        cursor.getString(3),  // location
                        cursor.getString(4),  // contact
                        cursor.getString(5),  // urgency
                        cursor.getLong(0)     // date as long
                ));
            }
            cursor.close();

            // Create adapter with OnItemClickListener (3rd parameter)
            BloodRequestAdapter adapter = new BloodRequestAdapter(this, list, new BloodRequestAdapter.OnItemClickListener() {
                @Override
                public void onItemClick(BloodRequest request) {
                    // Handle click - Call the hospital
                    String phoneNumber = request.getContact();
                    Intent callIntent = new Intent(Intent.ACTION_DIAL);
                    callIntent.setData(Uri.parse("tel:" + phoneNumber));
                    startActivity(callIntent);
                }
            });

            rv.setAdapter(adapter);
        } else {
            Toast.makeText(this, "No urgent requests found", Toast.LENGTH_SHORT).show();
        }
    }
}