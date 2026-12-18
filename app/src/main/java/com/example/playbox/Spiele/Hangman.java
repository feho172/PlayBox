package com.example.playbox.Spiele;


import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.playbox.Hangman_menue;
import com.example.playbox.R;

import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import java.util.HashSet;
import java.util.Set;

/**
 * @author Felix Horch
 */
public class Hangman extends AppCompatActivity {

    private TextView wordDisplay, usedLetters, remainingAttempts;
    private EditText inputLetter;
    private Button submitButton;
    private String wordToGuess;
    private StringBuilder displayedWord;
    private Set<Character> guessedLetters = new HashSet<>();
    private int maxAttempts;
    private int attemptsLeft;
    private boolean playerOneWin = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_hangman);

        wordDisplay = findViewById(R.id.wordDisplay);
        usedLetters = findViewById(R.id.usedLetters);
        remainingAttempts = findViewById(R.id.remainingAttempts);
        inputLetter = findViewById(R.id.inputLetter);
        submitButton = findViewById(R.id.submitButton);

        Intent intent = getIntent();

        if (intent.hasExtra("WORT") && intent.hasExtra("VERSUCHE")) {
            wordToGuess = intent.getStringExtra("WORT").toUpperCase();
            maxAttempts = intent.getIntExtra("VERSUCHE", 5);
            attemptsLeft = maxAttempts;

            Log.e("HANGMAN_WORT", "Wort: " + wordToGuess + ", Versuche: " + maxAttempts);
        } else {
            Log.e( "HANGMAN_WORT","Fehler: Keine Daten empfangen!");
        }

        displayedWord = new StringBuilder();
        for (int i = 0; i < wordToGuess.length(); i++) {
            displayedWord.append("_ ");
        }
        displayedWord.deleteCharAt(displayedWord.length() - 1);
        wordDisplay.setText(displayedWord.toString());
        remainingAttempts.setText("Versuche übrig: " + attemptsLeft);

        submitButton.setOnClickListener(v -> checkLetter());
    }

    private void checkLetter() {
        String input = inputLetter.getText().toString().toUpperCase();
        if (input.length() != 1) {
            Toast.makeText(this, "Bitte einen Buchstaben eingeben!", Toast.LENGTH_SHORT).show();
            return;
        }

        char guessedChar = input.charAt(0);
        if (guessedLetters.contains(guessedChar)) {
            Toast.makeText(this, "Buchstabe bereits verwendet!", Toast.LENGTH_SHORT).show();
            return;
        }

        guessedLetters.add(guessedChar);
        usedLetters.setText("Benutzte Buchstaben: " + guessedLetters.toString());

        if (wordToGuess.indexOf(guessedChar) >= 0) {
            for (int i = 0; i < wordToGuess.length(); i++) {
                if (wordToGuess.charAt(i) == guessedChar) {
                    displayedWord.setCharAt(i * 2, guessedChar);
                }
            }
            wordDisplay.setText(displayedWord.toString());

            if (!displayedWord.toString().contains("_")) {
                showGameEndDialog("Glückwunsch!\nSpieler 2 hat das Wort erraten!");
            }
        } else {
            attemptsLeft--;
            remainingAttempts.setText("Versuche übrig: " + attemptsLeft);
            if (attemptsLeft == 0) {
                playerOneWin = true;
                showGameEndDialog("Spiel verloren!\nSpieler 1 gewinnt. \nDas Wort war: " + wordToGuess);
            }
        }
        inputLetter.setText("");
    }

    private void showGameEndDialog(String message) {
        new AlertDialog.Builder(this)
                .setTitle("Spiel beendet")
                .setMessage(message)
                .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        Intent replyIntent = new Intent();
                        replyIntent.putExtra(Hangman_menue.EXTRA_PLAYERONEWIN, playerOneWin);
                        setResult(RESULT_OK, replyIntent);
                        finish();
                    }
                })
                .setCancelable(false)
                .show();
    }
}
