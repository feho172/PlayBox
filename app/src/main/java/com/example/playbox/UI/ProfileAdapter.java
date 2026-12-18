package com.example.playbox.UI;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.playbox.Datenhaltung.EntitiesUndRelations.GameName;
import com.example.playbox.Datenhaltung.EntitiesUndRelations.Profil;
import com.example.playbox.Datenhaltung.EntitiesUndRelations.ProfilGameData;
import com.example.playbox.Datenhaltung.EntitiesUndRelations.ProfilWithGameData;
import com.example.playbox.R;

import org.w3c.dom.Text;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Leon Vetterick
 */
public class ProfileAdapter extends RecyclerView.Adapter<ProfileAdapter.ProfileViewHolder> {
    private List<ProfilWithGameData> profilWithGameDataList = new ArrayList<>();

//    public ProfileAdapter(List<ProfilWithGameData> profilWithGameDataList) {
//        this.profilWithGameDataList = profilWithGameDataList;
//    }

    @NonNull
    @Override
    public ProfileViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.single_profile, parent, false);
        return new ProfileViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProfileViewHolder holder, int position) {
        ProfilWithGameData current = profilWithGameDataList.get(position);
        holder.bind(current);
    }

    @Override
    public int getItemCount() {
        return profilWithGameDataList.size();
    }

    public void profilDataChanged(List<ProfilWithGameData> updatedProfilWithGameData) {
        this.profilWithGameDataList = updatedProfilWithGameData;
        this.notifyDataSetChanged();
    }

    public Profil getProfilAt(int adapterPosition) {
        return this.profilWithGameDataList.get(adapterPosition).profil;
    }

    public class ProfileViewHolder extends RecyclerView.ViewHolder {
        private final TextView profile_name;
        private final TextView tv_hangman_rounds_played;
        private final TextView tv_hangman_wins;
        private final TextView tv_hangman_losses;
        private final TextView tv_ttt_rounds_played;
        private final TextView tv_ttt_wins;
        private final TextView tv_ttt_losses;
        private final TextView tv_confour_rounds_played;
        private final TextView tv_confour_wins;
        private final TextView tv_confour_losses;

        public ProfileViewHolder(@NonNull View itemView) {
            super(itemView);
            this.profile_name = itemView.findViewById(R.id.profile_name);
            this.tv_hangman_rounds_played = itemView.findViewById(R.id.tv_hangman_rounds_played);
            this.tv_hangman_wins = itemView.findViewById(R.id.tv_hangman_wins);
            this.tv_hangman_losses = itemView.findViewById(R.id.tv_hangman_losses);
            this.tv_ttt_rounds_played = itemView.findViewById(R.id.tv_ttt_rounds_played);
            this.tv_ttt_wins = itemView.findViewById(R.id.tv_ttt_wins);
            this.tv_ttt_losses = itemView.findViewById(R.id.tv_ttt_losses);
            this.tv_confour_rounds_played = itemView.findViewById(R.id.tv_confour_rounds_played);
            this.tv_confour_wins = itemView.findViewById(R.id.tv_confour_wins);
            this.tv_confour_losses = itemView.findViewById(R.id.tv_confour_losses);
        }

        public void bind(ProfilWithGameData profilWithGameData) {
            profile_name.setText(profilWithGameData.profil.getName());
            Log.i("bind", "bind: " + profilWithGameData.profilGameData.toString());
            String rounds;
            String wins;
            String losses;
            for (ProfilGameData profilGameData: profilWithGameData.profilGameData) {
                rounds = "Rounds Played: " + profilGameData.getRoundsPlayed();
                wins = "Wins: " + profilGameData.getWins();
                losses = "Losses: " + profilGameData.getLosses();
                switch (profilGameData.getGameName()) {
                    case HANGMAN:
                        tv_hangman_rounds_played.setText(rounds);
                        tv_hangman_wins.setText(wins);
                        tv_hangman_losses.setText(losses);
                        break;
                    case TICTACTOE:
                        tv_ttt_rounds_played.setText(rounds);
                        tv_ttt_wins.setText(wins);
                        tv_ttt_losses.setText(losses);
                        break;
                    case CONNECTFOUR:
                        tv_confour_rounds_played.setText(rounds);
                        tv_confour_wins.setText(wins);
                        tv_confour_losses.setText(losses);
                        break;
                }
            }
        }
    }
}
