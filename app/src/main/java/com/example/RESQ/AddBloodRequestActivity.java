package com.example.RESQ;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AddBloodRequestActivity extends AppCompatActivity {

    EditText etHospital, etBlood, etLocation, etContact, etUrgency;
    Button btnSubmit;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_blood_request);

        db = new DatabaseHelper(this);

        etHospital = findViewById(R.id.etHospital);
        etBlood = findViewById(R.id.etBlood);
        etLocation = findViewById(R.id.etLocation);
        etContact = findViewById(R.id.etContact);
        etUrgency = findViewById(R.id.etUrgency);
        btnSubmit = findViewById(R.id.btnSubmitRequest);

        btnSubmit.setOnClickListener(v -> addRequest());
    }

    private void addRequest() {

        String h = etHospital.getText().toString();
        String b = etBlood.getText().toString();
        String l = etLocation.getText().toString();
        String c = etContact.getText().toString();
        String u = etUrgency.getText().toString();

        if(h.isEmpty() || b.isEmpty() || l.isEmpty() || c.isEmpty() || u.isEmpty()){
            Toast.makeText(this,"Fill all fields",Toast.LENGTH_SHORT).show();
            return;
        }

        boolean done = db.addBloodRequest(h,b,l,c,u);

        if(done){
            Toast.makeText(this,"Request Added",Toast.LENGTH_SHORT).show();
            finish();
        }else{
            Toast.makeText(this,"Failed",Toast.LENGTH_SHORT).show();
        }
    }
}
