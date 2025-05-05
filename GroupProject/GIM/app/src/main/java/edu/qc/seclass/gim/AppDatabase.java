package edu.qc.seclass.gim;

import androidx.room.Database;
import androidx.room.RoomDatabase;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = {Video.class}, version = 2)
public abstract class AppDatabase extends RoomDatabase {
    public abstract GameDao gameDao();

    private static final int NUMBER_OF_THREADS = 4;


    static final ExecutorService databaseWriteExecutor = Executors.newFixedThreadPool(NUMBER_OF_THREADS);



}