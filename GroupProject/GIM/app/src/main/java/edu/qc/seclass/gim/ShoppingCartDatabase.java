package edu.qc.seclass.gim;

import androidx.room.Database;
import androidx.room.RoomDatabase;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = {User.class, CartItem.class}, version = 4) // Added CartItem to entities, incremented version
public abstract class ShoppingCartDatabase extends RoomDatabase {

    public abstract UserDao userDao();
    public abstract CartItemDao cartItemDao(); // Added CartItemDao

    private static final int NUMBER_OF_THREADS = 4;
    static final ExecutorService databaseWriteExecutor = Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    // Added DateConverter as an inner class

}