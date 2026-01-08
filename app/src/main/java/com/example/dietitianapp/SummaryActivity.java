package com.example.dietitianapp;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SummaryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        TextView txtSummary = findViewById(R.id.txtSummary);

        String name = getIntent().getStringExtra("name");
        String dietitian = getIntent().getStringExtra("dietitian");
        String date = getIntent().getStringExtra("date");
        String time = getIntent().getStringExtra("time");

        txtSummary.setText(
                "Name: " + name +
                        "\nDietitian: " + dietitian +
                        "\nDate: " + date +
                        "\nTime: " + time
        );
    }
}
