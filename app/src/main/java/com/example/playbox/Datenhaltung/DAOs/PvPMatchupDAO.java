package com.example.playbox.Datenhaltung.DAOs;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.example.playbox.Datenhaltung.EntitiesUndRelations.GameName;
import com.example.playbox.Datenhaltung.EntitiesUndRelations.MatchupGameData;
import com.example.playbox.Datenhaltung.EntitiesUndRelations.PvPMatchup;

/**
 * DataAccesObject fuer PvPMatchups Entities
 * und zugehoerige MatchupGameData
 *
 * @author Leon Vetterick
 */

@Dao
public abstract class PvPMatchupDAO {

    public void insertMatchupAndGenerateGameData(PvPMatchup matchup) {
        int matchup_id = (int) insertMatchup(matchup);
        if (matchup_id > 0) {
            for (GameName gameName : GameName.values()) {
                MatchupGameData matchupGameData = new MatchupGameData(gameName, matchup_id);
                insertMatchupGameData(matchupGameData);
            }
        }
    }

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    public abstract long insertMatchup(PvPMatchup matchup);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    public abstract void insertMatchupGameData(MatchupGameData matchupGameData);

    @Delete
    public abstract void deleteMatchup(PvPMatchup matchup);

    @Query("SELECT * FROM PvPMatchup " +
            "WHERE (PvPMatchup.profil_id_1 = :profil_id_1 AND PvPMatchup.profil_id_2 = :profil_id_2) " +
            "OR (PvPMatchup.profil_id_1 = :profil_id_2 AND PvPMatchup.profil_id_2 = :profil_id_1)")
    public abstract LiveData<PvPMatchup> getMatchupByProfilIds(int profil_id_1, int profil_id_2);
}
