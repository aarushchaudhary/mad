package com.captainrex.sumofseries;

import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText enterN;
    Button calculateBtn;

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
        enterN = findViewById(R.id.enterN);
        calculateBtn = findViewById(R.id.calculateBtn);

        calculateBtn.setOnClickListener(v-> {
            String input = enterN.getText().toString();
            if (input.isEmpty()) {
                Toast.makeText(MainActivity.this,"Please enter a number",Toast.LENGTH_SHORT).show();
            }
            return;
        }
        int n = Integer.parseInt(input);
        if(n<=0){
            Toast.makeText(MainActivity.this,getString(R.string.error_positive_n),Toast.LENGTH_SHORT).show();
            return;
        }

        double sum = 0;
        for (int i=1; i<=n; i++){
            sum+=1.0/i;
        }

        Intent intent = new Intent(MainActivity.this, ResultActivity.class);
        intent.putExtra("NUMBER",n);
        intent.putExtra("RESULT",sum);

        startActivity(intent);
    });
}
