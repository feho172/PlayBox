package com.example.playbox.Datenhaltung.EntitiesUndRelations;

import androidx.annotation.NonNull;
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
                    childColumns = "ownerProfil_id",
                    onDelete = ForeignKey.CASCADE
        )},
        indices = {
                @Index(value = {"ownerProfil_id"}),
                @Index(value = {"gameName", "ownerProfil_id"}, unique = true)})

public class ProfilGameData {
    @PrimaryKey(autoGenerate = true)
    public int gameData_id;

    public final GameName gameName;
    public int ownerProfil_id;

    public int roundsPlayed;

    public int wins;

    public int losses;

    public ProfilGameData(@NonNull GameName gameName, int ownerProfil_id) {
        this.gameName = gameName;
        this.ownerProfil_id = ownerProfil_id;
        this.roundsPlayed = 0;
        this.wins = 0;
        this.losses = 0;
    }

    public int getGameData_id() {
        return gameData_id;
    }

    public GameName getGameName() {
        return gameName;
    }

    public int getOwnerProfil_id() {
        return ownerProfil_id;
    }

    public int getRoundsPlayed() {
        return roundsPlayed;
    }

    public int getWins() {
        return wins;
    }

    public int getLosses() {
        return losses;
    }

    public void setRoundsPlayed(int roundsPlayed) {
        this.roundsPlayed = roundsPlayed;
    }

    public void setWins(int wins) {
        this.wins = wins;
    }

    public void setLosses(int losses) {
        this.losses = losses;
    }
}
