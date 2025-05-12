package edu.qc.seclass.gim;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {
        Video.class,
        Card.class,
        Board.class,
        Employee.class,
        Customer.class,
        CartItem.class
}, version = 1)
public abstract class AppDatabase extends RoomDatabase {
    public abstract VideoDao videoDao();
    public abstract CardDao cardDao();
    public abstract BoardDao boardDao();
    public abstract CustomerDao customerDao();
    public abstract CartItemDao cartItemDao();
    private static volatile AppDatabase INSTANCE;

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