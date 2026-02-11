package com.example.comp2000_cw2;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface ResDao {

    @Insert
    void insert(Reservation reservation);

    @Delete
    void delete(Reservation reservation);

    @Update
    void update(Reservation reservation);

    // Query method to get all Reservations
    @Query("SELECT * FROM reservations")
    List<Reservation> getAll();

    // Query method to get specific reservation
    @Query("SELECT * FROM reservations WHERE res_name =:Res_Name")
    Reservation getReservationByResName(String Res_Name);

    @Query("SELECT * FROM reservations WHERE username =:Username")
    Reservation getUserResByUsername(String Username);

    @Query("SELECT * FROM reservations WHERE username =:username")
    List<Reservation> getUserReservations(String username);
}
