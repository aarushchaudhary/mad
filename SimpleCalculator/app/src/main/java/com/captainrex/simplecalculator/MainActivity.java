package com.captainrex.simplecalculator;

import android.annotation.SuppressLint;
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
    // 1. Create Objects
    EditText num1, num2;
    Button btnadd, btnsub, btnmul, btndiv;
    TextView result;
    @SuppressLint("WrongViewCast")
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
        // 2. Bind UI with Java
        num1 = findViewById(R.id.num1);
        num2 = findViewById(R.id.num2);
        btnadd = findViewById(R.id.btnadd);
        btnsub = findViewById(R.id.btnsub);
        btnmul = findViewById(R.id.btnmul);
        btndiv = findViewById(R.id.btndiv);
        result = findViewById(R.id.result);
        // Button Click Listener
        btnadd.setOnClickListener(v -> calculate("+"));
        btnsub.setOnClickListener(v -> calculate("-"));
        btnmul.setOnClickListener(v -> calculate("*"));
        btndiv.setOnClickListener(v -> calculate("/"));
    }
    private void calculate(String operation) {
        String first = num1.getText().toString().trim();
        String second = num2.getText().toString().trim();
        if (first.isEmpty()||second.isEmpty()){
            Toast.makeText(this, "Please enter both numbers", Toast.LENGTH_SHORT).show();
            return;
        }
        double num1 = Double.parseDouble(first);
        double num2 = Double.parseDouble(second);
        double answer = 0;
        switch (operation){
            case "+":
                answer = num1 + num2;
                break;
            case "-":
                answer = num1 - num2;
                break;
            case "*":
                answer = num1 * num2;
                break;
            case "/":
                if (num2 == 0){
                    Toast.makeText(this, "Cannot divide by zero", Toast.LENGTH_SHORT).show();
                    return;
                }
                answer = num1 / num2;
                break;
        }
        result.setText("" + answer);
    }
}