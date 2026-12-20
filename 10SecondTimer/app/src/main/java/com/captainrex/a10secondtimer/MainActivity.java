package com.captainrex.a10secondtimer;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView timerText, statusText;
    private Button startButton;
    private CountDownTimer countDownTimer;
    private long timeLeft = 10000;
    private boolean isRunning = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        timerText = findViewById(R.id.timerText);
        statusText = findViewById(R.id.statusText);
        startButton = findViewById(R.id.startButton);
        Button resetButton = findViewById(R.id.resetButton);

        startButton.setOnClickListener(v -> startTimer());
        resetButton.setOnClickListener(v -> resetTimer());
    }

    private void startTimer() {
        if (isRunning) {
            return;
        }

        if (timeLeft <= 0) {
            timeLeft = 10000;
        }

        isRunning = true;
        startButton.setEnabled(false);
        statusText.setText(R.string.status_running);

        countDownTimer = new CountDownTimer(timeLeft, 1000) {

            @Override
            public void onTick(long millisUntilFinished) {
                timeLeft = millisUntilFinished;
                timerText.setText(String.format(
                        java.util.Locale.getDefault(),
                        "00:%02d",
                        (millisUntilFinished + 999) / 1000
                ));
            }

            @Override
            public void onFinish() {
                timeLeft = 0;
                isRunning = false;
                timerText.setText(R.string.initial_timer_zero);
                statusText.setText(R.string.status_times_up);
                startButton.setEnabled(true);

                Intent intent = new Intent(
                        MainActivity.this,
                        MyReceiver.class
                );
                intent.setAction(
                        "com.captainrex.a10secondtimer.TIMER_FINISHED"
                );

                sendBroadcast(intent);
            }
        }.start();
    }

    private void resetTimer() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }

        isRunning = false;
        timeLeft = 10000;

        timerText.setText(R.string.initial_timer);
        statusText.setText(R.string.status_ready);
        startButton.setEnabled(true);
    }

    @Override
    protected void onDestroy() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }

        super.onDestroy();
    }
}