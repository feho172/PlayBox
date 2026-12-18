package com.example.playbox;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.NumberPicker;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import com.example.playbox.Datenhaltung.EntitiesUndRelations.GameName;
import com.example.playbox.Datenhaltung.EntitiesUndRelations.ProfilGameData;
import com.example.playbox.Datenhaltung.EntitiesUndRelations.ProfilWithGameData;
import com.example.playbox.Spiele.Hangman;
import com.example.playbox.UI.ProfileViewModel;

import java.util.Arrays;

/**
 * @author Felix Horch
 */
public class Hangman_menue extends AppCompatActivity {
    public static final String EXTRA_PLAYERONEWIN = "com.example.playbox.player_one_win";

    private final ActivityResultLauncher<Intent> hangmanLauncher = this.registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            this::onHangmanResult);

    private String wordGiven;
    private int attemps;

    private EditText editText;
    private NumberPicker numberPicker;

    private ProfilGameData playerOneGameData;
    private ProfilGameData playerTwoGameData;

    private ProfileViewModel profileViewModel;
    private final GameName currentGame = GameName.HANGMAN;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_hangman_menue);

        Intent intent = getIntent();
        int playerOneId = intent.getIntExtra(SpieleActivity.EXTRA_PLAYERONEID, 0);
        int playerTwoId = intent.getIntExtra(SpieleActivity.EXTRA_PLAYERTWOID, 0);

        ViewModelProvider viewModelProvider = new ViewModelProvider(this);
        this.profileViewModel = viewModelProvider.get(ProfileViewModel.class);
        this.profileViewModel.getProfilWithGameDataById(playerOneId).observe(this, this::setPlayerOneGameData);
        this.profileViewModel.getProfilWithGameDataById(playerTwoId).observe(this, this::setPlayerTwoGameData);

        init();


        Button start_btn = findViewById(R.id.hangman_menue_start_btn);


        start_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent =  new Intent(Hangman_menue.this, Hangman.class);
                intent.putExtra("WORT", getWordGiven());
                intent.putExtra("VERSUCHE", getAttemps());
                hangmanLauncher.launch(intent);
            }
        });

    }


    private void init(){

        editText = findViewById(R.id.hangman_edittext_result_word);


        numberPicker = findViewById(R.id.hangman_attemp_picker);
        numberPicker.setMinValue(1);
        numberPicker.setMaxValue(10);
        numberPicker.setValue(5);

    }

    private String getWordGiven(){
        String input = editText.getText().toString().trim();  // Leerzeichen entfernen
        if (input.isEmpty()) {
            return "STANDARDWORT";  // Fallback, falls kein Wort eingegeben wurde
        }
        return input;
    }


    private int getAttemps(){
        attemps = numberPicker.getValue();
        return attemps;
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

    /**
     * @author Leon Vetterick
     */
    private void onHangmanResult(@NonNull ActivityResult activityResult) {
        Intent returnIntent = activityResult.getData();

        playerOneGameData.setRoundsPlayed(playerOneGameData.getRoundsPlayed() + 1);
        playerTwoGameData.setRoundsPlayed(playerTwoGameData.getRoundsPlayed() + 1);
        if (returnIntent.getBooleanExtra(EXTRA_PLAYERONEWIN, false)) {
            playerOneGameData.setWins(playerOneGameData.getWins() + 1);
            playerTwoGameData.setLosses(playerTwoGameData.getLosses() + 1);
        } else {
            playerOneGameData.setLosses(playerOneGameData.getLosses() + 1);
            playerTwoGameData.setWins(playerTwoGameData.getWins() + 1);
        }

        profileViewModel.updateGameData(playerOneGameData);
        profileViewModel.updateGameData(playerTwoGameData);
    }

}