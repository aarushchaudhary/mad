package com.captainrex.sumofseries;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {
    TextView nValue;
    TextView sumText;
    @SuppressLint("SetTextI18n")
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_result);
        nValue = findViewById(R.id.nValue);
        sumText = findViewById(R.id.sumText);
        int n = getIntent().getIntExtra("NUMBER",0);
        double result = getIntent().getDoubleExtra("RESULT",0);
        nValue.setText(getString(R.string.label_n,n));
        // <string name="label_n">Value of n = %1$d</string>
        sumText.setText("Sum = {result}");
        // <string name="label_sum">Sum = %1$f</string>
    }
}
