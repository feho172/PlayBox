package com.example.playbox.Datenhaltung.DAOs;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.playbox.Datenhaltung.EntitiesUndRelations.ProfilGameData;

/**
 * @author Leon Vetterick
 */
@Dao
public interface ProfilGameDataDAO {

    @Insert
    void insertProfilGameData(ProfilGameData profilGameData);

    @Update
    void updateProfilGameData(ProfilGameData profilGameData);

    @Delete
    void deleteProfilGameData(ProfilGameData profilGameData);
}
