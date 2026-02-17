package com.example.studentcardpr;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class profile extends AppCompatActivity {

    private static final String TAG = "LIFECYCLE_PROFILE";
    private static final int REQ_SETTINGS = 1001;
    private TextView txtInfo, txtVisits;
    private Button btnInc, btnSettings, btnBack;

    private int visits = 0;
    private boolean showAge = false;

    private String name = "";
    private String group = "";
    private boolean dark = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate");
        setContentView(R.layout.activity_profile);

        txtInfo = findViewById(R.id.txtInfo);
        txtVisits = findViewById(R.id.txtVisits);
        btnInc = findViewById(R.id.btnInc);
        btnSettings = findViewById(R.id.btnSettings);
        btnBack = findViewById(R.id.btnback);

        // 1) Date primite
        Intent it = getIntent();
        name = it.getStringExtra("NAME");
        group = it.getStringExtra("GROUP");
        dark = it.getBooleanExtra("DARK", false);

        if (name == null) name = "";
        if (group == null) group = "";

        // 2) Restore state (rotație)
        if (savedInstanceState != null) {
            visits = savedInstanceState.getInt("VISITS", 0);
            showAge = savedInstanceState.getBoolean("SHOW_AGE", false);
        }

        btnInc.setOnClickListener(v -> {
            visits++;
            renderVisits();
        });

        btnSettings.setOnClickListener(v -> {
            Intent intent = new Intent(profile.this, settings.class);
            intent.putExtra("SHOW_AGE", showAge);
            startActivityForResult(intent, REQ_SETTINGS);
        });

        btnBack.setOnClickListener(v -> finish());

        renderInfo();
        renderVisits();
    }

    private void renderInfo() {
        String base = "Nume: " + name
                + "\nGrupa: " + group
                + "\nDark mode (demo): " + dark;

        String ageLine = showAge ? "\nVârsta: 19 (demo)" : "";
        txtInfo.setText(base + ageLine);
    }

    private void renderVisits() {
        txtVisits.setText("Vizite: " + visits);
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("VISITS", visits);
        outState.putBoolean("SHOW_AGE", showAge);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQ_SETTINGS && resultCode == RESULT_OK && data != null) {
            showAge = data.getBooleanExtra("SHOW_AGE", false);
            renderInfo();
        }
    }

    @Override
    protected void onStart() {
        super.onStart(); Log.d(TAG, "onStart");
    }
    @Override
    protected void onResume() {
        super.onResume(); Log.d(TAG, "onResume");
    }
    @Override
    protected void onPause() {
        Log.d(TAG, "onPause");
        super.onPause(); }
    @Override
    protected void onStop() {
        Log.d(TAG, "onStop");
        super.onStop(); }
    @Override
    protected void onDestroy() {
        Log.d(TAG, "onDestroy");
        super.onDestroy(); }
}
