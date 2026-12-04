package com.example.cs_path_draft;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Use dark mode for the V4 interface
        AppCompatDelegate.setDefaultNightMode(
                AppCompatDelegate.MODE_NIGHT_YES
        );

        // Match the system bars with the app background
        getWindow().setStatusBarColor(
                Color.parseColor("#0C171E")
        );

        getWindow().setNavigationBarColor(
                Color.parseColor("#0C171E")
        );

        setContentView(R.layout.activity_main);

        // Connect our clickable mode cards
        View btnDiscovery =
                findViewById(R.id.btnDiscovery);

        View btnMatching =
                findViewById(R.id.btnMatching);

        // DISCOVERY MODE
        btnDiscovery.setOnClickListener(v -> {
            openMatchingDetails("DISCOVERY");
        });

        // MATCHING MODE
        btnMatching.setOnClickListener(v -> {
            openMatchingDetails("MATCHING");
        });
    }

    private void openMatchingDetails(String mode) {

        Intent intent = new Intent(
                MainActivity.this,
                StudentProfileActivity.class
        );

        // Tell the details screen which mode was selected
        intent.putExtra("SELECTED_MODE", mode);

        // This is manual input, not CV extraction
        intent.putExtra("PROFILE_SOURCE", "MANUAL");

        startActivity(intent);
    }
}
