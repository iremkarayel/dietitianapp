package com.example.dietitianapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Spinner spinnerDietitian;
    EditText edtDate, edtTime;
    Button btnNext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinnerDietitian = findViewById(R.id.spinnerDietitian);
        edtDate = findViewById(R.id.edtDate);
        edtTime = findViewById(R.id.edtTime);
        btnNext = findViewById(R.id.btnNext);

        String[] dietitians = {
                "Dyt. Ayşe Yılmaz",
                "Dyt. Elif Kaya",
                "Dyt. Mehmet Demir"
        };

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this,
                        android.R.layout.simple_spinner_dropdown_item,
                        dietitians);

        spinnerDietitian.setAdapter(adapter);

        btnNext.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AppointmentActivity.class);
            intent.putExtra("dietitian", spinnerDietitian.getSelectedItem().toString());
            intent.putExtra("date", edtDate.getText().toString());
            intent.putExtra("time", edtTime.getText().toString());
            startActivity(intent);
        });
    }
}
