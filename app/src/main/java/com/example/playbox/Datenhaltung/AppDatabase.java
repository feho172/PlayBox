package com.example.playbox.Datenhaltung;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.playbox.Datenhaltung.DAOs.MatchupGameDataDAO;
import com.example.playbox.Datenhaltung.DAOs.MatchupWithGameDataDAO;
import com.example.playbox.Datenhaltung.DAOs.ProfilDAO;
import com.example.playbox.Datenhaltung.DAOs.ProfilGameDataDAO;
import com.example.playbox.Datenhaltung.DAOs.ProfilWithGameDataDAO;
import com.example.playbox.Datenhaltung.DAOs.PvPMatchupDAO;
import com.example.playbox.Datenhaltung.EntitiesUndRelations.MatchupGameData;
import com.example.playbox.Datenhaltung.EntitiesUndRelations.Profil;
import com.example.playbox.Datenhaltung.EntitiesUndRelations.ProfilGameData;
import com.example.playbox.Datenhaltung.EntitiesUndRelations.PvPMatchup;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Implementierung der RoomDatabase mit Threads
 *
 * @author Leon Vetterick
 * @see androidx.room.RoomDatabase
 */

@Database(
        entities = {
                Profil.class,
                ProfilGameData.class,
                PvPMatchup.class,
                MatchupGameData.class
        },
        version = 3,
        exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    public abstract ProfilDAO profilDAO();
    public abstract ProfilGameDataDAO profilGameDataDAO();
    public abstract ProfilWithGameDataDAO profilWithGameDataDAO();
    public abstract PvPMatchupDAO matchupDAO();
    public abstract MatchupGameDataDAO matchupGameDataDAO();
    public abstract MatchupWithGameDataDAO matchupWithGameDataDAO();

    private static volatile AppDatabase INSTANCE;
    public static final ExecutorService databaseWriteExecutor =
            Executors.newFixedThreadPool(4);

    public static AppDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class, "playbox_database")
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}
