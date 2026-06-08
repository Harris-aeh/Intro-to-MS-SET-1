package com.harris.lab1;

// Name: Harris Jima | Student ID: 54824 | Lab: 1

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class IntroduceYourselfActivity extends AppCompatActivity {

    private EditText editTextName;
    private TextView textViewResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_introduce_yourself);

        editTextName   = findViewById(R.id.editTextName);
        textViewResult = findViewById(R.id.textViewResult);
        Button buttonWitaj = findViewById(R.id.buttonWitaj);

        buttonWitaj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String input = editTextName.getText().toString().trim();
                if (input.isEmpty()) {
                    textViewResult.setText("Przedstaw się.");
                } else {
                    textViewResult.setText("Witaj " + input);
                }
            }
        });
    }
}
