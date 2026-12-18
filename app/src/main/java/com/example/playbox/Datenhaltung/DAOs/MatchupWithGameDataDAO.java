package com.example.playbox.Datenhaltung.DAOs;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Query;
import androidx.room.Transaction;

import com.example.playbox.Datenhaltung.EntitiesUndRelations.MatchupWithGameData;

import java.util.List;

/**
 * @author Leon Vetterick
 */
@Dao
public interface MatchupWithGameDataDAO {

    @Transaction
    @Query("SELECT * FROM PvPMatchup")
    LiveData<List<MatchupWithGameData>> getAllMatchupWithGameData();

    @Transaction
    @Query("SELECT * FROM PvPMatchup WHERE matchup_id = :matchup_id")
    LiveData<MatchupWithGameData> getMatchupWithGameDataById(int matchup_id);
}
