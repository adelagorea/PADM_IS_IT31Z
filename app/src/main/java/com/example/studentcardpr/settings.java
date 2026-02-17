package com.example.studentcardpr;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.Switch;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class settings extends AppCompatActivity {

    private static final String TAG = "LIFECYCLE_SETTINGS";

    private Switch swShowAge;
    private Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate");
        setContentView(R.layout.activity_settings);

        swShowAge = findViewById(R.id.swShowage);
        btnSave = findViewById(R.id.btnsave);

        // inițial din extras
        boolean initial = getIntent().getBooleanExtra("SHOW_AGE", false);
        swShowAge.setChecked(initial);

        btnSave.setOnClickListener(v -> {
            Intent data = new Intent();
            data.putExtra("SHOW_AGE", swShowAge.isChecked());
            setResult(RESULT_OK, data);
            finish();
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart"); }
    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume"); }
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