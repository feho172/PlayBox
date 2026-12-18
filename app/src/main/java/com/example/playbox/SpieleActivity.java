package com.example.playbox;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.playbox.Datenhaltung.EntitiesUndRelations.GameName;
import com.example.playbox.Spiele.ConnectFour;
import com.example.playbox.Spiele.Hangman;
import com.example.playbox.Spiele.TicTacToe;

import java.util.Objects;

/**
 * @author Felix Horch
 */
public class SpieleActivity extends AppCompatActivity {
    public static final String EXTRA_PLAYERONEID = "com.example.playbox.player_one_id";
    public static final String EXTRA_PLAYERTWOID = "com.example.playbox.player_two_id";
    public static final String EXTRA_GAMENAME = "com.example.playbox.gamename";

    private final ActivityResultLauncher<Intent> pickPlayerActivityLauncher = this.registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            this::onActivityResult);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_spiele);

        // StatusBar dauerhaft ausblenden
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_FULLSCREEN |
                        View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
                        View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);


        init();
    }

    private void init(){
        this.initReturnBtn();
        this.setListenerHangman();
        this.setListenerC4();
        this.setListenerTTT();
    }

    private void initReturnBtn() {
        ImageButton btn_return = findViewById(R.id.btn_return);
        btn_return.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(SpieleActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });
    }

    private void setListenerTTT() {
        Button btn_play_ttt = findViewById(R.id.btn_tictactoe);
        btn_play_ttt.setOnClickListener(v -> openPickPlayerActivity(GameName.TICTACTOE));
    }

    private void setListenerC4() {
        Button btn_play_c4 = findViewById(R.id.btn_c4);
        btn_play_c4.setOnClickListener(v -> openPickPlayerActivity(GameName.CONNECTFOUR));
    }

    private void setListenerHangman() {
        Button btn_play_hangman = findViewById(R.id.btn_hangman);
        btn_play_hangman.setOnClickListener(view -> openPickPlayerActivity(GameName.HANGMAN));
    }

    /**
     * @author Leon Vetterick
     * @param gameName
     */
    private void openPickPlayerActivity(GameName gameName) {
        Intent pickPlayerIntent = new Intent(SpieleActivity.this, PickPlayerActivity.class);
        pickPlayerIntent.putExtra(EXTRA_GAMENAME, gameName);
        pickPlayerActivityLauncher.launch(pickPlayerIntent);
    }

    /**
     *
     * @author Leon Vetterick
     * @param activityResult
     */
    public void onActivityResult(@NonNull ActivityResult activityResult) {
        Intent returnedIntent = activityResult.getData();
        if (returnedIntent == null) return;

        int playerOneId = returnedIntent.getIntExtra(EXTRA_PLAYERONEID, 0);
        int playerTwoId = returnedIntent.getIntExtra(EXTRA_PLAYERTWOID, 0);
        GameName gameName = (GameName) returnedIntent.getSerializableExtra(EXTRA_GAMENAME);


        switch (Objects.requireNonNull(gameName)) {
            case TICTACTOE:
                Intent tttintent = new Intent(SpieleActivity.this, TicTacToe.class);
                tttintent.putExtra(EXTRA_PLAYERONEID, playerOneId);
                tttintent.putExtra(EXTRA_PLAYERTWOID, playerTwoId);
                startActivity(tttintent);
                break;
            case CONNECTFOUR:
                Intent c4intent = new Intent(SpieleActivity.this, ConnectFour.class);
                c4intent.putExtra(EXTRA_PLAYERONEID, playerOneId);
                c4intent.putExtra(EXTRA_PLAYERTWOID, playerTwoId);
                startActivity(c4intent);
                break;
            case HANGMAN:
                Intent hgintent = new Intent(SpieleActivity.this, Hangman_menue.class);
                hgintent.putExtra(EXTRA_PLAYERONEID, playerOneId);
                hgintent.putExtra(EXTRA_PLAYERTWOID, playerTwoId);
                startActivity(hgintent);
                break;
            default:
                //wtf?
        }

    }


}