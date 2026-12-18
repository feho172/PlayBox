package com.example.playbox.Datenhaltung.DAOs;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.playbox.Datenhaltung.EntitiesUndRelations.MatchupGameData;

/**
 * @author Leon Vetterick
 */
@Dao
public interface MatchupGameDataDAO {

    @Insert
    void insertMatchupGameData(MatchupGameData matchupGameData);

    @Update
    void updateMatchupGameData(MatchupGameData matchupGameData);

    @Delete
    void deleteMatchupGameData(MatchupGameData matchupGameData);
}
