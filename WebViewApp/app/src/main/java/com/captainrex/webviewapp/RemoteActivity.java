package com.captainrex.webviewapp;

import android.os.Bundle;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class RemoteActivity extends AppCompatActivity {
    WebView webView;
    Button btnDisplay;
    EditText entUrl;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_remote);

        btnDisplay = findViewById(R.id.displayBtn);
        webView = findViewById(R.id.webView);
        entUrl = findViewById(R.id.remoteText);

        webView.setWebViewClient(new WebViewClient());
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.getSettings().setSupportZoom(true);
        webView.getSettings().setBuiltInZoomControls(true);
        webView.getSettings().setDisplayZoomControls(false);

        // Open On Click Listener
        btnDisplay.setOnClickListener(v -> {
            String enterUrl = entUrl.getText().toString().trim();
            if (!enterUrl.isEmpty()) {
                String finalUrl;
                if (!enterUrl.startsWith("http://") && !enterUrl.startsWith("https://")) {
                    finalUrl = "https://" + enterUrl;
                } else {
                    finalUrl = enterUrl;
                }
                webView.loadUrl(finalUrl);
            }
            InputMethodManager imm = (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
            if (imm != null) {
                imm.hideSoftInputFromWindow(v.getWindowToken(), 0);
            }
            entUrl.clearFocus();
        });

    }
}
