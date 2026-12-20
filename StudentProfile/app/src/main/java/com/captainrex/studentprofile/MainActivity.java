package com.captainrex.studentprofile;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText etStudentName, etRollNo, etDescription;

    ImageView imageViewStudent;

    Button btnSelectImage, btnSave, btnReadData, btnClear;

    Uri selectedImageUri = null;

    // Image picker launcher

    ActivityResultLauncher<String> imagePickerLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_main);

        // Edge-to-edge settings

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars()
                    );

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );

                    return insets;
                }
        );

        // Connect XML views with Java

        etStudentName = findViewById(R.id.etStudentName);

        etRollNo = findViewById(R.id.etRollNo);

        etDescription = findViewById(R.id.etDescription);

        imageViewStudent = findViewById(R.id.imageViewStudent);

        btnSelectImage = findViewById(R.id.btnSelectImage);

        btnSave = findViewById(R.id.btnSave);

        btnReadData = findViewById(R.id.btnReadData);

        btnClear = findViewById(R.id.btnClear);

        // Image picker

        imagePickerLauncher = registerForActivityResult(
                new ActivityResultContracts.GetContent(),
                uri -> {

                    if (uri != null) {

                        selectedImageUri = uri;

                        imageViewStudent.setImageURI(uri);
                    }
                }
        );

        // SELECT IMAGE BUTTON

        btnSelectImage.setOnClickListener(v -> {

            imagePickerLauncher.launch("image/*");

        });

        // SAVE BUTTON

        btnSave.setOnClickListener(v -> {

            String name = etStudentName.getText().toString().trim();

            String rollNo = etRollNo.getText().toString().trim();

            String description =
                    etDescription.getText().toString().trim();

            if (name.isEmpty() || rollNo.isEmpty()) {

                Toast.makeText(
                        MainActivity.this,
                        "Please enter student details",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                Toast.makeText(
                        MainActivity.this,
                        "Data Saved Successfully",
                        Toast.LENGTH_SHORT
                ).show();
            }

        });

        // READ DATA BUTTON

        btnReadData.setOnClickListener(v -> {

            String name = etStudentName.getText().toString().trim();

            String rollNo = etRollNo.getText().toString().trim();

            String description =
                    etDescription.getText().toString().trim();

            if (name.isEmpty() || rollNo.isEmpty()) {

                Toast.makeText(
                        MainActivity.this,
                        "Please enter student details",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                Intent intent = new Intent(
                        MainActivity.this,
                        ReadDataActivity.class
                );

                intent.putExtra("NAME", name);

                intent.putExtra("ROLL_NO", rollNo);

                intent.putExtra("DESCRIPTION", description);

                if (selectedImageUri != null) {

                    intent.putExtra(
                            "IMAGE_URI",
                            selectedImageUri.toString()
                    );

                }

                startActivity(intent);
            }

        });

        // CLEAR BUTTON

        btnClear.setOnClickListener(v -> {

            etStudentName.setText("");

            etRollNo.setText("");

            etDescription.setText("");

            imageViewStudent.setImageResource(
                    android.R.drawable.ic_menu_gallery
            );

            selectedImageUri = null;

            Toast.makeText(
                    MainActivity.this,
                    "Data Cleared",
                    Toast.LENGTH_SHORT
            ).show();

        });

    }
}