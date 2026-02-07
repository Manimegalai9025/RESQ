package com.example.RESQ;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class EmergencyAlertActivity extends AppCompatActivity {

    private ListView listView;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_emergency_alert);

        listView = findViewById(R.id.listView);
        db = new DatabaseHelper(this);

        loadEmergencyRequests();
    }

    private void loadEmergencyRequests() {
        Cursor cursor = db.getUrgentRequests();
        ArrayList<String> emergencyList = new ArrayList<>();

        if (cursor.moveToFirst()) {
            do {
                String hospital = cursor.getString(cursor.getColumnIndexOrThrow("hospital_name"));
                String blood = cursor.getString(cursor.getColumnIndexOrThrow("blood_needed"));
                String location = cursor.getString(cursor.getColumnIndexOrThrow("location"));

                emergencyList.add("🚨 URGENT: " + blood + " needed at " + hospital + ", " + location);
            } while (cursor.moveToNext());
        }
        cursor.close();

        if (emergencyList.isEmpty()) {
            emergencyList.add("No emergency requests at the moment");
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, emergencyList);
        listView.setAdapter(adapter);
    }
}
