package com.example.playbox.Spiele;

import android.content.Intent;
import android.os.Bundle;
import android.app.AlertDialog;
import android.graphics.drawable.Drawable;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProvider;

import com.example.playbox.Datenhaltung.EntitiesUndRelations.GameName;
import com.example.playbox.Datenhaltung.EntitiesUndRelations.ProfilGameData;
import com.example.playbox.Datenhaltung.EntitiesUndRelations.ProfilWithGameData;
import com.example.playbox.R;
import com.example.playbox.SpieleActivity;
import com.example.playbox.UI.ProfileViewModel;

/**
 * @author Felix Horch
 */
public class TicTacToe extends AppCompatActivity {

    private ImageButton[][] board = new ImageButton[3][3];
    private TextView textView;
    private String currentPlayer = "X";
    private String[][] gameState = new String[3][3];
    private boolean gameEnded = false;

    private ProfilGameData playerOneGameData;
    private ProfilGameData playerTwoGameData;

    private ProfileViewModel profileViewModel;
    private final GameName currentGame = GameName.TICTACTOE;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tic_tac_toe);

        initViewModel();
        init();
    }

    /**
     * @author Leon Vetterick
     */
    private void initViewModel() {
        Intent intent = getIntent();
        int playerOneId = intent.getIntExtra(SpieleActivity.EXTRA_PLAYERONEID, 0);
        int playerTwoId = intent.getIntExtra(SpieleActivity.EXTRA_PLAYERTWOID, 0);

        ViewModelProvider viewModelProvider = new ViewModelProvider(this);
        this.profileViewModel = viewModelProvider.get(ProfileViewModel.class);
        this.profileViewModel.getProfilWithGameDataById(playerOneId).observe(this, this::setPlayerOneGameData);
        this.profileViewModel.getProfilWithGameDataById(playerTwoId).observe(this, this::setPlayerTwoGameData);
    }

    private void init() {
        textView = findViewById(R.id.ttt_textView);
        board[0][0] = findViewById(R.id.btn_1_1);
        board[0][1] = findViewById(R.id.btn_1_2);
        board[0][2] = findViewById(R.id.btn_1_3);
        board[1][0] = findViewById(R.id.btn_2_1);
        board[1][1] = findViewById(R.id.btn_2_2);
        board[1][2] = findViewById(R.id.btn_2_3);
        board[2][0] = findViewById(R.id.btn_3_1);
        board[2][1] = findViewById(R.id.btn_3_2);
        board[2][2] = findViewById(R.id.btn_3_3);

        resetGame();
    }

    private void resetGame() {
        gameEnded = false;
        currentPlayer = "X";
        textView.setText("X ist am Zug");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                gameState[i][j] = "";
                board[i][j].setImageDrawable(null);
                board[i][j].setEnabled(true);
                board[i][j].setBackgroundResource(R.drawable.button_bg);

                final int row = i;
                final int col = j;
                board[i][j].setOnClickListener(v -> onButtonClick(row, col));

            }
        }
    }

    private void onButtonClick(int row, int col) {
        if (gameEnded || !gameState[row][col].isEmpty()) return;

        Drawable drawable;
        if (currentPlayer.equals("X")) {
            gameState[row][col] = "X";
            drawable = ContextCompat.getDrawable(this, R.drawable.ttt_cross);
        } else {
            gameState[row][col] = "O";
            drawable = ContextCompat.getDrawable(this, R.drawable.ttt_circle);
        }
        board[row][col].setImageDrawable(drawable);

        if (checkWin()) {
            gameEnded = true;
            updatePlayerStats(currentPlayer.equals("X"));
            showWinnerPopup(currentPlayer + " hat gewonnen!");
            disableBoard();
            return;
        }

        if (isBoardFull()) {
            gameEnded = true;
            showWinnerPopup("Unentschieden!");
            disableBoard();
            return;
        }

        currentPlayer = currentPlayer.equals("X") ? "O" : "X";
        textView.setText(currentPlayer + " ist am Zug");
    }

    private boolean checkWin() {
        for (int i = 0; i < 3; i++) {
            if (gameState[i][0].equals(currentPlayer) && gameState[i][1].equals(currentPlayer) && gameState[i][2].equals(currentPlayer))
                return true;
            if (gameState[0][i].equals(currentPlayer) && gameState[1][i].equals(currentPlayer) && gameState[2][i].equals(currentPlayer))
                return true;
        }
        if (gameState[0][0].equals(currentPlayer) && gameState[1][1].equals(currentPlayer) && gameState[2][2].equals(currentPlayer))
            return true;
        if (gameState[0][2].equals(currentPlayer) && gameState[1][1].equals(currentPlayer) && gameState[2][0].equals(currentPlayer))
            return true;
        return false;
    }

    private boolean isBoardFull() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (gameState[i][j].isEmpty()) {
                    return false;
                }
            }
        }
        return true;
    }

    private void showWinnerPopup(String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Spiel beendet");
        builder.setMessage(message);
        builder.setPositiveButton("Neustart", (dialog, which) -> resetGame());
        builder.setCancelable(false);
        builder.show();
    }

    private void disableBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j].setEnabled(false);
            }
        }
    }

    /**
     * @author Leon Vetterick
     */
    private void updatePlayerStats(boolean playerOneWin) {
        playerOneGameData.setRoundsPlayed(playerOneGameData.getRoundsPlayed() + 1);
        playerTwoGameData.setRoundsPlayed(playerTwoGameData.getRoundsPlayed() + 1);
        if (playerOneWin) {
            playerOneGameData.setWins(playerOneGameData.getWins() + 1);
            playerTwoGameData.setLosses(playerTwoGameData.getLosses() + 1);
        } else {
            playerOneGameData.setLosses(playerOneGameData.getLosses() + 1);
            playerTwoGameData.setWins(playerTwoGameData.getWins() + 1);
        }

        profileViewModel.updateGameData(playerOneGameData);
        profileViewModel.updateGameData(playerTwoGameData);
    }

    /**
     * @author Leon Vetterick
     */
    private void setPlayerOneGameData(ProfilWithGameData profilWithGameData) {
        playerOneGameData = findGameDataForCurrentGame(profilWithGameData);
    }

    /**
     * @author Leon Vetterick
     */
    private void setPlayerTwoGameData(ProfilWithGameData profilWithGameData) {
        playerTwoGameData = findGameDataForCurrentGame(profilWithGameData);
    }

    /**
     * @author Leon Vetterick
     */
    private ProfilGameData findGameDataForCurrentGame(ProfilWithGameData profilWithGameData) {
        https://stackoverflow.com/questions/32262059/java-find-element-in-array-using-condition-and-lambda
        return profilWithGameData.profilGameData.stream().
                filter(profilGameData ->
                        profilGameData.getGameName().equals(currentGame)).
                findFirst().
                orElse(null);
    }
}
