package com.example.playbox;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.playbox.Datenhaltung.EntitiesUndRelations.Profil;
import com.example.playbox.Datenhaltung.EntitiesUndRelations.ProfilWithGameData;
import com.example.playbox.UI.ProfileAdapter;
import com.example.playbox.UI.ProfileViewModel;

import java.util.List;


/**
 * @author Leon Vetterick
 */
public class ProfileActivity extends AppCompatActivity {
    private ProfileViewModel profileViewModel;
    private ProfileAdapter profileAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_profiles);

        // StatusBar dauerhaft ausblenden
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_FULLSCREEN |
                        View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
                        View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);

        RecyclerView rvProfils = findViewById(R.id.rv_profile);
        rvProfils.setLayoutManager(new LinearLayoutManager(this));
        rvProfils.setHasFixedSize(true);

        this.profileAdapter = new ProfileAdapter();
        rvProfils.setAdapter(profileAdapter);

        ViewModelProvider viewModelProvider = new ViewModelProvider(this);
        this.profileViewModel = viewModelProvider.get(ProfileViewModel.class);
        this.profileViewModel.getProfilWithGameDataEntities().observe(this, this::onChangeInProfilWithGameData);

        Button btnAddProfil = findViewById(R.id.btn_add_profil);

        btnAddProfil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDialog();
            }
        });

        new ItemTouchHelper(new ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT | ItemTouchHelper.RIGHT) {
            @Override
            public boolean onMove(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder target) {
                return false;
            }

            @Override
            public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int direction) {
                AlertDialog.Builder alertBuilder = new AlertDialog.Builder(ProfileActivity.this);
                alertBuilder.setMessage("Do you really want to delete this Profile?: " + profileAdapter.getProfilAt(viewHolder.getAdapterPosition()).getName());
                alertBuilder.setPositiveButton("Yes", (dialog, which) -> {
                    profileViewModel.deleteProfil(profileAdapter.getProfilAt(viewHolder.getAdapterPosition()));
                    profileAdapter.notifyItemRemoved(viewHolder.getAdapterPosition());
                    Toast.makeText(ProfileActivity.this, "profil deleted", Toast.LENGTH_SHORT).show();
                });
                alertBuilder.setNegativeButton("No", (dialog, which) -> {
                    profileAdapter.notifyItemChanged(viewHolder.getAdapterPosition());
                });
                alertBuilder.show();
            }
        }).attachToRecyclerView(rvProfils);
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
                    Toast.makeText(ProfileActivity.this, "Please enter a valid name", Toast.LENGTH_SHORT).show();
                } else if (false){ //TODO: check if name already exists
                    Toast.makeText(ProfileActivity.this, "Name already in use", Toast.LENGTH_SHORT).show();
                } else {
                    Profil profil = new Profil(input);
                    profileViewModel.insertProfilAndGenerateGameData(profil);
                    Toast.makeText(ProfileActivity.this, "Successful", Toast.LENGTH_SHORT).show();
                    dialog.dismiss();
                }
            }
        });
        dialog.show();
    }

    private void onChangeInProfilWithGameData(List<ProfilWithGameData> updatedProfilWithGameData) {
        this.profileAdapter.profilDataChanged(updatedProfilWithGameData);
    }
}