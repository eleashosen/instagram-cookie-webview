package com.example.webviewapp;

import android.os.Bundle;
import android.webkit.CookieManager;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    WebView webView;
    Button btnCookies;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        webView = findViewById(R.id.webView);
        btnCookies = findViewById(R.id.btnCookies);

        webView.getSettings().setJavaScriptEnabled(true);
        webView.setWebViewClient(new WebViewClient());

        webView.loadUrl("https://www.instagram.com");

        btnCookies.setOnClickListener(v -> {
            CookieManager cm = CookieManager.getInstance();
            String cookies = cm.getCookie("https://www.instagram.com");

            Toast.makeText(this, cookies, Toast.LENGTH_LONG).show();
        });
    }
}
