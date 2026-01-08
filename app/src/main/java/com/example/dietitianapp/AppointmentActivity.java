package com.example.dietitianapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AppointmentActivity extends AppCompatActivity {

    EditText edtName;
    Button btnConfirm;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_appointment);

        edtName = findViewById(R.id.edtName);
        btnConfirm = findViewById(R.id.btnConfirm);

        db = new DatabaseHelper(this);

        btnConfirm.setOnClickListener(v -> {
            String name = edtName.getText().toString();
            String dietitian = getIntent().getStringExtra("dietitian");
            String date = getIntent().getStringExtra("date");
            String time = getIntent().getStringExtra("time");

            boolean result = db.addAppointment(name, dietitian, date, time);

            if (result) {
                Intent intent = new Intent(this, SummaryActivity.class);
                intent.putExtra("name", name);
                intent.putExtra("dietitian", dietitian);
                intent.putExtra("date", date);
                intent.putExtra("time", time);
                startActivity(intent);
            } else {
                Toast.makeText(this, "Database Error", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
