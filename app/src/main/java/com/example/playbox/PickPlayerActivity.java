package com.example.playbox;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.playbox.Datenhaltung.EntitiesUndRelations.Profil;
import com.example.playbox.UI.ProfileViewModel;

import java.util.List;

/**
 * @author Felix Horch
 * @author Leon Vetterick (ProfileViewModel implementation)
 */
public class PickPlayerActivity extends AppCompatActivity {

    private AutoCompleteTextView playerOneDropdown, playerTwoDropdown;
    private ArrayAdapter<Profil> playerAdapter;
    private Button startGameButton;
    private ProfileViewModel profileViewModel;
    private Profil playerOneProfil;
    private Profil playerTwoProfil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pickplayer);

        playerOneDropdown = findViewById(R.id.dropdown_playerone);
        playerTwoDropdown = findViewById(R.id.dropdown_playertwo);
        startGameButton = findViewById(R.id.startGame);
        Button addPlayerButton = findViewById(R.id.addPlayer);

        playerAdapter = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line);

        ViewModelProvider viewModelProvider = new ViewModelProvider(this);
        this.profileViewModel = viewModelProvider.get(ProfileViewModel.class);
        this.profileViewModel.getProfilEntities().observe(this, this::updatePlayerDropdown);

        startGameButton.setOnClickListener(v -> startSelectedGame());
        addPlayerButton.setOnClickListener(v -> showDialog());
    }

    private void updatePlayerDropdown(List<Profil> profilList) {
        playerAdapter.clear();
        playerAdapter.addAll(profilList);
        playerOneDropdown.setAdapter(playerAdapter);
        playerTwoDropdown.setAdapter(playerAdapter);
        playerOneDropdown.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Profil profil = (Profil) parent.getItemAtPosition(position);
                setPlayerOneProfil(profil);
            }
        });
        playerTwoDropdown.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Profil profil = (Profil) parent.getItemAtPosition(position);
                setPlayerTwoProfil(profil);
            }
        });
    }

    private void startSelectedGame() {

        if (playerOneProfil == null || playerTwoProfil == null) {
            Toast.makeText(this, "Bitte beide Spieler auswählen!", Toast.LENGTH_SHORT).show();
            return;
        }
        if (playerOneProfil.getProfil_id() == playerTwoProfil.getProfil_id()) {
            Toast.makeText(this, "Bitte verschiedene Spieler auswählen!", Toast.LENGTH_SHORT).show();
            return;
        }

        Intent reply = new Intent();
        reply.putExtra(SpieleActivity.EXTRA_PLAYERONEID, playerOneProfil.getProfil_id());
        reply.putExtra(SpieleActivity.EXTRA_PLAYERTWOID, playerTwoProfil.getProfil_id());
        reply.putExtra(SpieleActivity.EXTRA_GAMENAME, getIntent().getSerializableExtra(SpieleActivity.EXTRA_GAMENAME));
        setResult(RESULT_OK, reply);
        finish();
    }

    private void setPlayerOneProfil(Profil profil) {
        playerOneProfil = profil;
    }

    private void setPlayerTwoProfil(Profil profil) {
        playerTwoProfil = profil;
    }

    private void showDialog() {
        Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.add_player_dialog);

        Button btnCancel = dialog.findViewById(R.id.addPlayerCancel);
        Button btnConfirm = dialog.findViewById(R.id.addPlayerConfirm);
        EditText etNameInput = dialog.findViewById(R.id.addPlayerTextInput);

        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialog.cancel();
            }
        });

        btnConfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String input = etNameInput.getText().toString();
                if (input.isBlank()) {
                    Toast.makeText(PickPlayerActivity.this, "Please enter a valid name", Toast.LENGTH_SHORT).show();
                } else if (false){ //TODO: check if name already exists
                    Toast.makeText(PickPlayerActivity.this, "Name already in use", Toast.LENGTH_SHORT).show();
                } else {
                    Profil profil = new Profil(input);
                    profileViewModel.insertProfilAndGenerateGameData(profil);
                    Toast.makeText(PickPlayerActivity.this, "Successful", Toast.LENGTH_SHORT).show();
                    dialog.dismiss();
                }
            }
        });
        dialog.show();
    }
}
