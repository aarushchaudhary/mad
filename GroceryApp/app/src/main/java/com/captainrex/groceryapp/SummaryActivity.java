package com.captainrex.groceryapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class SummaryActivity extends AppCompatActivity {

    TextView billDateText, itemsBill;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        billDateText = findViewById(R.id.billDateText);
        itemsBill = findViewById(R.id.itemsBill);
        btnBack = findViewById(R.id.btnBack);

        String date = getIntent().getStringExtra("order_date");
        ArrayList<GroceryItem> selectedItems = (ArrayList<GroceryItem>) getIntent().getSerializableExtra("selected_items");

        billDateText.setText("Date: " + date);

        StringBuilder bill = new StringBuilder();
        double grandTotal = 0;

        if (selectedItems != null) {
            for (GroceryItem item : selectedItems) {
                double itemTotal = item.getQuantity() * item.getPricePerKg();
                grandTotal += itemTotal;
                bill.append(String.format("%-15s x %.2f kg\n", item.getName(), item.getQuantity()));
                bill.append(String.format("   (₹%.2f/kg) = ₹%.2f\n\n", item.getPricePerKg(), itemTotal));
            }
        }

        bill.append("---------------------------\n");
        bill.append(String.format("GRAND TOTAL:    ₹%.2f", grandTotal));

        itemsBill.setText(bill.toString());

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}