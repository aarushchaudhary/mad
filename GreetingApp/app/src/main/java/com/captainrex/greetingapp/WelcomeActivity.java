package com.captainrex.greetingapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class WelcomeActivity extends AppCompatActivity {
    TextView name;
    Button btnBack;
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_welcome);
        name = findViewById(R.id.name);
        btnBack = findViewById(R.id.btnBack);
        String newname = getIntent().getStringExtra("username");
        name.setText("Hello, "+newname);
        btnBack.setOnClickListener(v->finish());
    }
}
