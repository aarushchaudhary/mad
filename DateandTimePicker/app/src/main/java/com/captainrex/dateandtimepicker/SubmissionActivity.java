package com.captainrex.dateandtimepicker;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

public class SubmissionActivity extends AppCompatActivity {

    TextView projectTitle, timeLabel;
    TimePicker timeSelect;
    Button readfileBtn, writefileBtn;

    String name, department, dob;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_submission);

        // Connect your existing XML views
        projectTitle = findViewById(R.id.textView2);
        timeLabel = findViewById(R.id.textView3);
        timeSelect = findViewById(R.id.timeSelect);
        readfileBtn = findViewById(R.id.readfileBtn);
        writefileBtn = findViewById(R.id.writefileBtn);

        // Receive employee details from MainActivity
        name = getIntent().getStringExtra("name");
        department = getIntent().getStringExtra("department");
        dob = getIntent().getStringExtra("dob");

        if (name == null) name = "";
        if (department == null) department = "";
        if (dob == null) dob = "";

        projectTitle.setText("ABC Retail Project");
        timeLabel.setText("Time of Project Submission");

        // WRITE FILE button
        writefileBtn.setOnClickListener(v -> {

            int hour = timeSelect.getHour();
            int minute = timeSelect.getMinute();

            String data =
                    "Employee Name: " + name + "\n"
                            + "Department: " + department + "\n"
                            + "Date of Birth: " + dob + "\n"
                            + "Project Name: ABC Retail Project\n"
                            + "Submission Time: "
                            + String.format(Locale.getDefault(), "%02d:%02d", hour, minute);

            try (FileOutputStream fos =
                         openFileOutput("project.txt", MODE_PRIVATE)) {

                fos.write(data.getBytes(StandardCharsets.UTF_8));

                Toast.makeText(this, "File saved successfully",
                        Toast.LENGTH_SHORT).show();

            } catch (IOException e) {
                Toast.makeText(this, "Error saving file",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // READ FILE button
        readfileBtn.setOnClickListener(v -> {

            try (BufferedReader reader =
                         new BufferedReader(
                                 new InputStreamReader(
                                         openFileInput("project.txt"),
                                         StandardCharsets.UTF_8))) {

                StringBuilder data = new StringBuilder();
                String line;

                while ((line = reader.readLine()) != null) {
                    data.append(line).append("\n");
                }

                projectTitle.setText(data.toString());

            } catch (IOException e) {
                Toast.makeText(this,
                        "No saved file. Please write the file first.",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
