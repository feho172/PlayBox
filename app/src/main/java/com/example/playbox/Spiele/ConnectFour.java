package com.example.playbox.Spiele;

import android.content.Intent;
import android.os.Bundle;
import android.app.AlertDialog;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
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
public class ConnectFour extends AppCompatActivity {

    private final int ROWS = 6;
    private final int COLUMNS = 7;
    private Button[][] buttons = new Button[ROWS][COLUMNS];
    private int[][] board = new int[ROWS][COLUMNS];
    private int currentPlayer = 1; // 1 = Spieler 1 (Rot), 2 = Spieler 2 (Gelb)
    private TextView statusText;
    private GridLayout gridLayout;

    private ProfilGameData playerOneGameData;
    private ProfilGameData playerTwoGameData;

    private ProfileViewModel profileViewModel;
    private final GameName currentGame = GameName.CONNECTFOUR;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_connect_four);


        initViewModel();
        init();
        initCells();
        updateText();
    }


    private void init(){
        statusText = findViewById(R.id.statusText);
        gridLayout = findViewById(R.id.gridLayout);
        gridLayout.setColumnCount(COLUMNS);
        gridLayout.setRowCount(ROWS);
    }

    private void initCells(){
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLUMNS; col++) {
                final int column = col;
                buttons[row][col] = new Button(this);

                GridLayout.LayoutParams params = new GridLayout.LayoutParams();
                params.width = 120;
                params.height = 120;
                params.columnSpec = GridLayout.spec(col, 1f);
                params.rowSpec = GridLayout.spec(row, 1f);
                buttons[row][col].setLayoutParams(params);

                buttons[row][col].setBackgroundResource(R.drawable.c4_empty);
                buttons[row][col].setOnClickListener(v -> makeMove(column));

                gridLayout.addView(buttons[row][col]);
            }
        }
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

    private void makeMove(int column) {
        for (int row = ROWS - 1; row >= 0; row--) {
            if (board[row][column] == 0) {
                board[row][column] = currentPlayer;

                // Farbe je nach Spieler setzen
                if (currentPlayer == 1) {
                    buttons[row][column].setBackgroundResource(R.drawable.c4_cell_red);
                } else {
                    buttons[row][column].setBackgroundResource(R.drawable.c4_cell_yellow);
                }

                if (checkWin(row, column)) {
                    updatePlayerStats(currentPlayer == 1);
                    showWinner();
                } else {
                    currentPlayer = (currentPlayer == 1) ? 2 : 1;
                    updateText();
                }
                return;
            }
        }
    }

    private boolean checkWin(int row, int col) {
        return checkDirection(row, col, 1, 0) || // Horizontal
                checkDirection(row, col, 0, 1) || // Vertikal
                checkDirection(row, col, 1, 1) || // Diagonal ↘
                checkDirection(row, col, 1, -1);  // Diagonal ↙
    }

    private boolean checkDirection(int row, int col, int dRow, int dCol) {
        int count = 0;
        int player = board[row][col];

        for (int i = -3; i <= 3; i++) {
            int r = row + i * dRow;
            int c = col + i * dCol;
            if (r >= 0 && r < ROWS && c >= 0 && c < COLUMNS && board[r][c] == player) {
                count++;
                if (count == 4) return true;
            } else {
                count = 0;
            }
        }
        return false;
    }

    private void showWinner() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Spiel beendet");
        builder.setMessage("Spieler " + currentPlayer + " gewinnt!");
        builder.setPositiveButton("Neustart", (dialog, which) -> resetBoard());
        builder.setCancelable(false);
        builder.show();
    }

    private void resetBoard() {
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLUMNS; col++) {
                board[row][col] = 0;
                buttons[row][col].setBackgroundResource(R.drawable.c4_empty);
            }
        }
        currentPlayer = 1;
        updateText();
    }

    private void updateText() {
        statusText.setText("Spieler " + currentPlayer + " ist dran");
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
