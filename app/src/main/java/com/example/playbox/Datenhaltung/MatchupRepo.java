package com.example.playbox.Datenhaltung;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.example.playbox.Datenhaltung.DAOs.MatchupGameDataDAO;
import com.example.playbox.Datenhaltung.DAOs.MatchupWithGameDataDAO;
import com.example.playbox.Datenhaltung.DAOs.PvPMatchupDAO;
import com.example.playbox.Datenhaltung.EntitiesUndRelations.MatchupGameData;
import com.example.playbox.Datenhaltung.EntitiesUndRelations.MatchupWithGameData;
import com.example.playbox.Datenhaltung.EntitiesUndRelations.PvPMatchup;

import java.util.List;

/**
 * Leider konnte das Matchup feature wegen Zeitdruck nicht mehr iplementiert werden :(
 * @author Leon Vetterick
 */
public class MatchupRepo {
    private PvPMatchupDAO matchupDAO;
    private MatchupGameDataDAO matchupGameDataDAO;
    private MatchupWithGameDataDAO matchupWithGameDataDAO;

    private LiveData<List<MatchupWithGameData>> matchupsWithGameData;

    public MatchupRepo(Application application) {
        AppDatabase appDatabase = AppDatabase.getDatabase(application);
        matchupDAO = appDatabase.matchupDAO();
        matchupGameDataDAO = appDatabase.matchupGameDataDAO();
        matchupWithGameDataDAO = appDatabase.matchupWithGameDataDAO();
        matchupsWithGameData = matchupWithGameDataDAO.getAllMatchupWithGameData();
    }

    public void insertMatchupAndGenerateGameData(PvPMatchup matchup) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            this.matchupDAO.insertMatchupAndGenerateGameData(matchup);
        });
    }

    public void insertMatchup(PvPMatchup matchup) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            this.matchupDAO.insertMatchup(matchup);
        });
    }

    public void insertMatchupGameData(MatchupGameData matchupGameData) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            this.matchupGameDataDAO.insertMatchupGameData(matchupGameData);
        });
    }

    public void updateMatchupGameData(MatchupGameData matchupGameData) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            this.matchupGameDataDAO.updateMatchupGameData(matchupGameData);
        });
    }

    public void deleteMatchup(PvPMatchup matchup) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            this.matchupDAO.deleteMatchup(matchup);
        });
    }

    public LiveData<List<MatchupWithGameData>> getMatchupsWithGameData() {
        return this.matchupsWithGameData;
    }

    public LiveData<MatchupWithGameData> getMatchupWithGameDataById(int id) {
        return this.matchupWithGameDataDAO.getMatchupWithGameDataById(id);
    }

    public LiveData<PvPMatchup> getMatchupByProfilIds(int profil_id_1, int profil_id_2) {
        return this.matchupDAO.getMatchupByProfilIds(profil_id_1, profil_id_2);
    }
}
