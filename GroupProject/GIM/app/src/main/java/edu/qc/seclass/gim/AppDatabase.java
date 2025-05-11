package edu.qc.seclass.gim;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;

@Database(entities = {
        Video.class,
        Card.class,
        Board.class,
        Employee.class,
        Customer.class,
        CartItem.class
}, version = 1) // Make sure the version is 2!
public abstract class AppDatabase extends RoomDatabase {
    public abstract VideoDao videoDao();
    public abstract CustomerDao customerDao();
    public abstract CartItemDao cartItemDao();

    private static volatile AppDatabase INSTANCE;

    // Define the migration from version 1 to 2
//    static final Migration MIGRATION_1_2 = new Migration(1, 2) {
//        @Override
//        public void migrate(SupportSQLiteDatabase database) {
//            // Add each of the new columns to the Video table
//
//        }
//    };
//
    public static AppDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(), AppDatabase.class, "app-database").build();
                }
            }
        }
        return INSTANCE;
    }
}