package com.captainrex.groceryapp;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    // Create Objects
    TextView dateText;
    ListView homeList;
    Button btnSubmit;
    List<GroceryItem> groceryList;
    GroceryAdapter adapter;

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
        dateText = findViewById(R.id.dateText);
        homeList = findViewById(R.id.homeList);
        btnSubmit = findViewById(R.id.btnSubmit);

        dateText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePicker();
            }
        });

        // Initialize Data
        groceryList = new ArrayList<>();
        groceryList.add(new GroceryItem("Potato", android.R.drawable.ic_menu_gallery, 30.0));
        groceryList.add(new GroceryItem("Onion", android.R.drawable.ic_menu_camera, 40.0));
        groceryList.add(new GroceryItem("Tomato", android.R.drawable.ic_menu_compass, 50.0));
        groceryList.add(new GroceryItem("Cabbage", android.R.drawable.ic_menu_day, 25.0));
        groceryList.add(new GroceryItem("Cauliflower", android.R.drawable.ic_menu_agenda, 35.0));

        adapter = new GroceryAdapter(this, groceryList);
        homeList.setAdapter(adapter);

        // Submit Button Click: Read User Inputs and Display Total
        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ArrayList<GroceryItem> selectedItems = new ArrayList<>();
                for (GroceryItem item : groceryList) {
                    if (item.getQuantity() > 0) {
                        selectedItems.add(item);
                    }
                }

                if (selectedItems.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please enter quantity for at least one item.", Toast.LENGTH_SHORT).show();
                } else {
                    Intent intent = new Intent(MainActivity.this, SummaryActivity.class);
                    intent.putExtra("selected_items", selectedItems);
                    intent.putExtra("order_date", dateText.getText().toString());
                    startActivity(intent);
                }
            }
        });
    }

    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                MainActivity.this,
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int selectedYear, int selectedMonth, int selectedDay) {
                        String[] months = {"JANUARY", "FEBRUARY", "MARCH", "APRIL", "MAY", "JUNE",
                                "JULY", "AUGUST", "SEPTEMBER", "OCTOBER", "NOVEMBER", "DECEMBER"};
                        String formattedDate = months[selectedMonth] + " " + selectedDay + " " + selectedYear;
                        dateText.setText(formattedDate);
                    }
                }, year, month, day);

        datePickerDialog.show();
    }
}