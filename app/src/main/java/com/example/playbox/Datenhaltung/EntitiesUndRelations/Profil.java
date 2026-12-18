package com.example.playbox.Datenhaltung.EntitiesUndRelations;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.Index;
import androidx.room.PrimaryKey;

/**
 * @author Leon Vetterick
 */
@Entity(indices = {@Index(value = {"name"}, unique = true)})
public class Profil {
    @PrimaryKey(autoGenerate = true)
    public int profil_id;

    @NonNull
    public String name;

    public Profil (@NonNull String name) {
        this.name = name;
    }

    public void setProfil_id(int profil_id) {
        this.profil_id = profil_id;
    }

    public int getProfil_id() {
        return profil_id;
    }

    @NonNull
    public String getName() {
        return name;
    }

    @NonNull
    @Override
    public String toString() {
        return name;
    }
}
