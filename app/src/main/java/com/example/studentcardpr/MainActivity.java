package com.example.studentcardpr;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.jetbrains.annotations.NotNull;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "LIFECYRCLE_MAIN";

    private EditText edtName, edtGroup;
    private Switch swDark;
    private Button btnOpenProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate");
        setContentView(R.layout.activity_main);

        edtName = findViewById(R.id.edtName);
        edtGroup = findViewById(R.id.edtGroup);
        swDark = findViewById(R.id.swDark);
        btnOpenProfile = findViewById(R.id.btnOpenProfile);

        if (savedInstanceState != null){
            edtName.setText(savedInstanceState.getString("NAME", ""));
            edtGroup.setText(savedInstanceState.getString("GRUPA", ""));
            swDark.setChecked(savedInstanceState.getBoolean("DARK", false));
        }

    btnOpenProfile.setOnClickListener(v ->{
        String name = edtName.getText().toString().trim();
        String group = edtGroup.getText().toString().trim();

        Intent intent = new Intent(MainActivity.this, profile.class);
        intent.putExtra("NAME", name);
        intent.putExtra("GROUP", group);
        intent.putExtra("DARK", swDark.isChecked());

        startActivity(intent);

    } );

    }
    @Override
    public void onSaveInstanceState(@NotNull Bundle outState){

        super.onSaveInstanceState(outState);
        outState.putString("NAME", edtName.getText().toString());
        outState.putString("GROUP", edtGroup.getText().toString());
        outState.putBoolean("DARK", swDark.isChecked());
    }

    @Override protected void onStart(){
        super.onStart();
        Log.d(TAG, "OnStart");
    }
    @Override protected void onResume(){
        super.onResume();
        Log.d(TAG, "OnResume");
    }
    @Override protected void onPause(){
        Log.d(TAG, "OnPause");
        super.onPause();
    }
    @Override protected void onStop(){
        Log.d(TAG, "OnStop");
        super.onStop();
    }

    @Override protected void onDestroy(){
        Log.d(TAG, "OnDestroy");
        super.onDestroy();
    }

}