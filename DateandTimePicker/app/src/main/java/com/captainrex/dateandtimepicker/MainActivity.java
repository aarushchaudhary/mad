package com.captainrex.dateandtimepicker;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.CalendarView;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {
    EditText nameText, departmentText;
    CalendarView dobSelect;
    Button submitBtn;

    String dob = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        nameText = findViewById(R.id.nameText);
        departmentText = findViewById(R.id.departmentText);
        dobSelect = findViewById(R.id.dobSelect);
        submitBtn = findViewById(R.id.submitBtn);

        dobSelect.setOnDateChangeListener(
                (view,year,month,dateOfMonth) -> {
                    dob = dateOfMonth+"/"+(month+1)+"/"+year;
                }
        );

        submitBtn.setOnClickListener(v -> {
            String name = nameText.getText().toString().trim();
            String department = departmentText.getText().toString().trim();

            if (name.isEmpty()||department.isEmpty()){
                Toast.makeText(this,
                        "Please enter your name and department",
                        Toast.LENGTH_SHORT).show();
                return;
            }
            if (dob.isEmpty()){
                java.util.Calendar calendar = java.util.Calendar.getInstance();

                dob = calendar.get(
                        Calendar.DAY_OF_MONTH)+"/"
                        + (calendar.get(
                        Calendar.MONTH) + 1) +"/"
                        + calendar.get(
                        Calendar.YEAR);
            }

            Intent intent = new Intent(
                    MainActivity.this, SubmissionActivity.class
            );

            intent.putExtra("name",name);
            intent.putExtra("department",department);
            intent.putExtra("dob",dob);

            startActivity(intent);
        });
    }
}