package com.example.playbox.Datenhaltung.EntitiesUndRelations;

import androidx.room.Embedded;
import androidx.room.Relation;

import java.util.List;

/**
 * @author Leon Vetterick
 */
public class ProfilWithGameData {
    @Embedded
    public Profil profil;
    @Relation(
            parentColumn = "profil_id",
            entityColumn = "ownerProfil_id"
    )
    public List<ProfilGameData> profilGameData;
}
