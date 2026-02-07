package com.example.RESQ;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

public class DonorListActivity extends AppCompatActivity {

    private ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_donor_list);

        listView = findViewById(R.id.listView);

        // Sample donor data
        String[] donors = {
                "John Doe - A+ - Chennai - 9876543210",
                "Jane Smith - O+ - Mumbai - 9876543211",
                "Mike Johnson - B+ - Delhi - 9876543212",
                "Sarah Williams - AB+ - Bangalore - 9876543213",
                "David Brown - A- - Hyderabad - 9876543214"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                donors
        );

        listView.setAdapter(adapter);
    }
}



