package com.example.comp2000_cw2;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {MenuItem.class, Reservation.class}, version = 3)
public abstract class RestaurantDatabase extends RoomDatabase {

    // Creating an instance for the database class
    private static RestaurantDatabase instance;

    // Abstract variable for Dao(s)
    public abstract MenuDao menuDao();
    public abstract ResDao resDao();

    // Getting instance for the database
    public static synchronized RestaurantDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(
                    context.getApplicationContext(),
                    RestaurantDatabase.class,
                    "restaurant_database"
            )
                    .fallbackToDestructiveMigration()
                    .build();
        }
        return instance;
    }
}
