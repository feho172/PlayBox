package com.example.playbox.Datenhaltung;

import android.app.Application;
import android.util.Log;

import androidx.lifecycle.LiveData;

import com.example.playbox.Datenhaltung.DAOs.ProfilDAO;
import com.example.playbox.Datenhaltung.DAOs.ProfilGameDataDAO;
import com.example.playbox.Datenhaltung.DAOs.ProfilWithGameDataDAO;
import com.example.playbox.Datenhaltung.EntitiesUndRelations.GameName;
import com.example.playbox.Datenhaltung.EntitiesUndRelations.Profil;
import com.example.playbox.Datenhaltung.EntitiesUndRelations.ProfilGameData;
import com.example.playbox.Datenhaltung.EntitiesUndRelations.ProfilWithGameData;

import java.util.List;

/**
 * @author Leon Vetterick
 */
public class ProfilRepo {
    private ProfilDAO profilDAO;
    private ProfilGameDataDAO profilGameDataDAO;
    private ProfilWithGameDataDAO profilWithGameDataDAO;

    private final LiveData<List<Profil>> profilEntities;
    private final LiveData<List<ProfilWithGameData>> profilWithGameDataEntities;

    public ProfilRepo (Application application) {
        AppDatabase appDatabase = AppDatabase.getDatabase(application);
        profilDAO = appDatabase.profilDAO();
        profilGameDataDAO = appDatabase.profilGameDataDAO();
        profilWithGameDataDAO = appDatabase.profilWithGameDataDAO();
        profilEntities = profilDAO.getAll();
        profilWithGameDataEntities = profilWithGameDataDAO.getAllWithGameData();
    }

    public void insertProfilAndGenerateGameData(Profil profil) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            this.profilDAO.insertProfilAndGenerateGameData(profil);
        });
    }

    public void insertProfil(Profil profil) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            this.profilDAO.insertProfil(profil);
        });
    }

    public void updateProfil(Profil profil) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            this.profilDAO.updateProfil(profil);
        });
    }

    public void insertProfilGameData(ProfilGameData profilGameData) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            this.profilGameDataDAO.insertProfilGameData(profilGameData);
        });
    }

    public void updateProfilGameData(ProfilGameData profilGameData) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            this.profilGameDataDAO.updateProfilGameData(profilGameData);
        });
    }

    public void deleteProfil(Profil profil) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            this.profilDAO.deleteProfil(profil);
        });
    }

    public void deleteAll() {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            this.profilDAO.deleteAll();
        });
    }

    public LiveData<List<Profil>> getProfilEntities() {
        return this.profilEntities;
    }

    public LiveData<List<ProfilWithGameData>> getProfilWithGameDataEntities() {
        return this.profilWithGameDataEntities;
    }

    public LiveData<Profil> getProfilById(int id) {
        return this.profilDAO.getProfilById(id);
    }

    public LiveData<ProfilWithGameData> getProfilWithGameDataById(int id) {
        return this.profilWithGameDataDAO.getProfilWithGameDataById(id);
    }

    public LiveData<Profil> getProfilByName(String name)  {
        return this.profilDAO.getProfilByName(name);
    }
}
