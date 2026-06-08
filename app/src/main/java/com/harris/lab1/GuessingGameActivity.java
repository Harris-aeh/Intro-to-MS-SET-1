package com.harris.lab1;

// Name: Harris Jima | Student ID: 54824 | Lab: 1

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class GuessingGameActivity extends AppCompatActivity {

    private EditText editTextGuess;
    private TextView textViewMessage;
    private TextView textViewAttempt;

    private final Random random = new Random();
    private int secretNumber;
    private int attemptCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_guessing_game);

        editTextGuess   = findViewById(R.id.editTextGuess);
        textViewMessage = findViewById(R.id.textViewMessage);
        textViewAttempt = findViewById(R.id.textViewAttempt);
        Button buttonGuess = findViewById(R.id.buttonGuess);

        buttonGuess.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleGuess();
            }
        });

        startNewGame();
    }

    private void startNewGame() {
        secretNumber = random.nextInt(10) + 1; // 1..10 inclusive
        attemptCount = 0;
        updateAttemptLabel();
    }

    private void handleGuess() {
        String raw = editTextGuess.getText().toString().trim();

        // Validate: empty or non-integer
        if (raw.isEmpty()) {
            textViewMessage.setText("Please enter an integer number.");
            return;
        }
        int guess;
        try {
            guess = Integer.parseInt(raw);
        } catch (NumberFormatException e) {
            textViewMessage.setText("Please enter an integer number.");
            return;
        }

        // Validate: out of range
        if (guess < 1 || guess > 10) {
            textViewMessage.setText("Number must be in range 1..10.");
            return;
        }

        // Valid guess — increment attempt counter
        attemptCount++;
        editTextGuess.setText("");
        updateAttemptLabel();

        if (guess < secretNumber) {
            textViewMessage.setText("Value too small");
        } else if (guess > secretNumber) {
            textViewMessage.setText("Value too large");
        } else {
            // Correct guess
            if (attemptCount == 2) {
                // Win — game ends, new game starts
                textViewMessage.setText("Correct — achieved on the 2nd attempt!");
                startNewGame();
            } else {
                // Correct but not on 2nd attempt — reset
                textViewMessage.setText("Correct, but not on the 2nd attempt. Try again.");
                startNewGame();
            }
        }
    }

    private void updateAttemptLabel() {
        textViewAttempt.setText("Attempt: " + (attemptCount + 1));
    }
}
