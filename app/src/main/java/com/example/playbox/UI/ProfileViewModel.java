package com.example.playbox.UI;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.playbox.Datenhaltung.EntitiesUndRelations.GameName;
import com.example.playbox.Datenhaltung.EntitiesUndRelations.Profil;
import com.example.playbox.Datenhaltung.EntitiesUndRelations.ProfilGameData;
import com.example.playbox.Datenhaltung.EntitiesUndRelations.ProfilWithGameData;
import com.example.playbox.Datenhaltung.ProfilRepo;

import java.util.List;

/**
 * @author Leon Vetterick
 */
public class ProfileViewModel extends AndroidViewModel {
    private ProfilRepo profilRepo;
    private final LiveData<List<Profil>> profilEntities;
    private final LiveData<List<ProfilWithGameData>> profilWithGameDataEntities;

    public ProfileViewModel(@NonNull Application application) {
        super(application);
        this.profilRepo = new ProfilRepo(application);
        this.profilEntities = this.profilRepo.getProfilEntities();
        this.profilWithGameDataEntities = this.profilRepo.getProfilWithGameDataEntities();
    }

    public LiveData<List<ProfilWithGameData>> getProfilWithGameDataEntities() {
        return profilWithGameDataEntities;
    }

    public LiveData<ProfilWithGameData> getProfilWithGameDataById(int id) {
        return profilRepo.getProfilWithGameDataById(id);
    }

    public LiveData<Profil> getProfilById(int id) {
        return profilRepo.getProfilById(id);
    }

    public void insertProfilAndGenerateGameData(Profil profil) {
        profilRepo.insertProfilAndGenerateGameData(profil);
    }

    public void insertProfil(Profil profil) {
        profilRepo.insertProfil(profil);
    }

    public void insertGameData(ProfilGameData profilGameData) {
        profilRepo.insertProfilGameData(profilGameData);
    }

    public void updateGameData(ProfilGameData profilGameData) {
        profilRepo.updateProfilGameData(profilGameData);
    }

    public void deleteProfil(Profil profil) {
        profilRepo.deleteProfil(profil);
    }

    public void deleteAll() {
        profilRepo.deleteAll();
    }

    public LiveData<List<Profil>> getProfilEntities() {
        return profilEntities;
    }

    public LiveData<Profil> getProfilByName(String name) {
        return  profilRepo.getProfilByName(name);
    }
}
