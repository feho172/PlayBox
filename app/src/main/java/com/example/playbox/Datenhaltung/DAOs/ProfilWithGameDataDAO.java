package com.example.playbox.Datenhaltung.DAOs;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Query;
import androidx.room.Transaction;

import com.example.playbox.Datenhaltung.EntitiesUndRelations.ProfilWithGameData;

import java.util.List;

/**
 * @author Leon Vetterick
 */
@Dao
public interface ProfilWithGameDataDAO {

    @Transaction
    @Query("SELECT * FROM Profil WHERE profil_id = :profil_id")
    LiveData<ProfilWithGameData> getProfilWithGameDataById(int profil_id);

    @Transaction
    @Query("SELECT * FROM Profil")
    LiveData<List<ProfilWithGameData>> getAllWithGameData();
}
