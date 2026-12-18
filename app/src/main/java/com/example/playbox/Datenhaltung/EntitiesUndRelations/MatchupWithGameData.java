package com.example.playbox.Datenhaltung.EntitiesUndRelations;

import androidx.room.Embedded;
import androidx.room.Relation;

import java.util.List;

/**
 * @author Leon Vetterick
 */
public class MatchupWithGameData {
    @Embedded
    public PvPMatchup matchup;
    @Relation(
            parentColumn = "matchup_id",
            entityColumn = "matchup_id"
    )
    public List<MatchupGameData> matchupGameData;
}
