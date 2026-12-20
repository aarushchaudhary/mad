package com.captainrex.webviewapp;

import android.os.Bundle;
import android.webkit.WebView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class StaticActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_static);

        WebView webView = findViewById(R.id.webview);
        webView.loadData("<html><body>" +
                "<h1><b>Welcome to NMIMS</b></h1>" +
                "<p>It's a Static Web HTML Content</p>" +
                "</body></html>", "text/html", "UTF-8");
    }
}
