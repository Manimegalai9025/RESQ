package com.example.RESQ;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SimpleHistoryActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_simple);

        TextView tv = findViewById(R.id.tvTitle);
        tv.setText("Donation History\n\nYour past donations will appear here.");
    }
}