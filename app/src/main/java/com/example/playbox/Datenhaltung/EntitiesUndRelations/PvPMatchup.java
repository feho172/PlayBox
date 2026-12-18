package com.example.playbox.Datenhaltung.EntitiesUndRelations;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

/**
 * @author Leon Vetterick
 */
@Entity(
        foreignKeys = {
                @ForeignKey(
                        entity = Profil.class,
                        parentColumns = "profil_id",
                        childColumns = "profil_id_1",
                        onDelete = ForeignKey.CASCADE
                ),
                @ForeignKey(
                        entity = Profil.class,
                        parentColumns = "profil_id",
                        childColumns = "profil_id_2",
                        onDelete = ForeignKey.CASCADE
                )
        },
        indices = {
                @Index(value = {"profil_id_1"}),
                @Index(value = {"profil_id_2"}),
                @Index(value = {"profil_id_1", "profil_id_2"}, unique = true)
        }
)
public class PvPMatchup {
    @PrimaryKey(autoGenerate = true)
    public int matchup_id;

    public int profil_id_1;
    public int profil_id_2;

    public PvPMatchup(int profil_id_1, int profil_id_2) {
        this.profil_id_1 = profil_id_1;
        this.profil_id_2 = profil_id_2;
    }

    public int getMatchup_id() {
        return matchup_id;
    }

    public int getProfil_id_1() {
        return profil_id_1;
    }

    public int getProfil_id_2() {
        return profil_id_2;
    }
}
