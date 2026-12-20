package com.captainrex.studentprofile;

import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ReadDataActivity extends AppCompatActivity {

    ImageView ivReadStudentImage;

    Button btnBack;

    TextView tvReadDetails;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_read_data);

        // Connect XML views with Java

        ivReadStudentImage =
                findViewById(R.id.ivReadStudentImage);

        btnBack = findViewById(R.id.btnBack);

        tvReadDetails = findViewById(R.id.tvReadDetails);

        // Receive data from MainActivity

        String name = getIntent().getStringExtra("NAME");

        String rollNo = getIntent().getStringExtra("ROLL_NO");

        String description =
                getIntent().getStringExtra("DESCRIPTION");

        String imageUriString =
                getIntent().getStringExtra("IMAGE_URI");

        // Display student details

        String details =
                "Student Name: " + name +
                        "\n\nRoll Number: " + rollNo +
                        "\n\nDescription: " + description;

        tvReadDetails.setText(details);

        // Display student image

        if (imageUriString != null &&
                !imageUriString.isEmpty()) {

            Uri imageUri = Uri.parse(imageUriString);

            ivReadStudentImage.setImageURI(imageUri);

        } else {

            ivReadStudentImage.setImageResource(
                    android.R.drawable.ic_menu_gallery
            );

        }

        // BACK BUTTON

        btnBack.setOnClickListener(v -> {

            finish();

        });

    }
}