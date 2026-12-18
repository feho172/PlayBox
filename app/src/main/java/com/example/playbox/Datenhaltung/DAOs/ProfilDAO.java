package com.example.playbox.Datenhaltung.DAOs;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Transaction;
import androidx.room.Update;

import com.example.playbox.Datenhaltung.EntitiesUndRelations.GameName;
import com.example.playbox.Datenhaltung.EntitiesUndRelations.Profil;
import com.example.playbox.Datenhaltung.EntitiesUndRelations.ProfilGameData;
import com.example.playbox.Datenhaltung.EntitiesUndRelations.ProfilWithGameData;

import java.util.List;

/**
 * DataAccesObject fuer Profil Entities
 * und zugehoerige ProfilGameData
 *
 * @author Leon Vetterick
 */

@Dao
public abstract class ProfilDAO {

    public void insertProfilAndGenerateGameData(Profil profil) {
        int profil_id = (int) insertProfil(profil);
        if (profil_id > 0) {
            Log.i("databse shit", "insertProfilAndGenerateGameData: " + String.valueOf(profil_id) + Thread.currentThread().getName());
            for (GameName gameName : GameName.values()) {
                ProfilGameData profilGameData = new ProfilGameData(gameName, profil_id);

                try {
                    insertProfilGameData(profilGameData);
                } catch (Exception e) {
                    Log.e("database", "insertProfilAndGenerateGameData: "+ profil_id+ ",  " + Thread.currentThread().getName(), e);
                }
            }
        }
    }

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    public abstract long insertProfil(Profil profil);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    public abstract void insertProfilGameData(ProfilGameData profilGameData);

    @Update
    public abstract void updateProfil(Profil profil);

    @Delete
    public abstract void deleteProfil(Profil profil);

    @Query("SELECT * FROM Profil WHERE profil_id = :profil_id")
    public abstract LiveData<Profil> getProfilById(int profil_id);

    @Query("SELECT * FROM Profil WHERE name = :name")
    public abstract LiveData<Profil> getProfilByName(String name);

    @Query("SELECT * FROM Profil")
    public abstract LiveData<List<Profil>> getAll();

    @Query("DELETE FROM Profil")
    public abstract void deleteAll();
}
