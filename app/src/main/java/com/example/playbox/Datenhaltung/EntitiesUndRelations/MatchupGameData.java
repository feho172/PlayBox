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
                    entity = PvPMatchup.class,
                    parentColumns = "matchup_id",
                    childColumns = "matchup_id",
                    onDelete = ForeignKey.CASCADE
        )},
        indices = {
                @Index(value = {"matchup_id"}),
                @Index(value = {"gameName", "matchup_id"}, unique = true)})
public class MatchupGameData {
    @PrimaryKey(autoGenerate = true)
    public int matchupGameData_id;
    public final GameName gameName;

    public int matchup_id;

    public int roundsPLayed;
    public int winsP1;
    public int winsP2;

    public MatchupGameData(@NonNull GameName gameName, int matchup_id) {
        this.gameName = gameName;
        this.matchup_id = matchup_id;
        this.roundsPLayed = 0;
        this.winsP1 = 0;
        this.winsP2 = 0;
    }

    public int getMatchupGameData_id() {
        return matchupGameData_id;
    }

    public GameName getGameName() {
        return gameName;
    }

    public int getMatchup_id() {
        return matchup_id;
    }

    public int getRoundsPLayed() {
        return roundsPLayed;
    }

    public int getWinsP1() {
        return winsP1;
    }

    public int getWinsP2() {
        return winsP2;
    }

    public void setRoundsPLayed(int roundsPLayed) {
        this.roundsPLayed = roundsPLayed;
    }

    public void setWinsP1(int winsP1) {
        this.winsP1 = winsP1;
    }

    public void setWinsP2(int winsP2) {
        this.winsP2 = winsP2;
    }
}
