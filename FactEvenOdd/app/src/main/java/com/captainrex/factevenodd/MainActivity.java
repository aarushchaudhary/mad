package com.captainrex.factevenodd;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText num;
    Button evenodd, factorial;
    TextView result;
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        num=findViewById(R.id.num);
        evenodd=findViewById(R.id.evenodd);
        factorial=findViewById(R.id.factorial);
        result=findViewById(R.id.result);
        evenodd.setOnClickListener(v -> calculateEvenOdd());
        factorial.setOnClickListener(v -> calculateFactorial());
    }
    private void calculateFactorial() {
        String input = num.getText().toString().trim();
        if (input.isEmpty()) {
            Toast.makeText(this, "Please enter a number", Toast.LENGTH_SHORT).show();
        } else {
            try {
                int n = Integer.parseInt(input);
                if (n < 0) {
                    Toast.makeText(this, "Factorial is not defined for negative numbers", Toast.LENGTH_SHORT).show();
                } else {
                    long fact = 1;
                    for (int i = 1; i <= n; i++) {
                        fact *= i;
                    }
                    result.setText("" + fact);
                }
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Invalid Input", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void calculateEvenOdd() {
        String input = num.getText().toString().trim();
        if (input.isEmpty()) {
            Toast.makeText(this, "Please enter a number", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            int number = Integer.parseInt(input);
            if (number % 2 == 0) {
                result.setText(number + " is Even");
            } else {
                result.setText(number + " is Odd");
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid Input", Toast.LENGTH_SHORT).show();
        }
    }
}