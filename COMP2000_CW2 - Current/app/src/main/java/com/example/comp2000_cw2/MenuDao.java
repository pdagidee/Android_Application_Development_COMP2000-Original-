package com.example.comp2000_cw2;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface MenuDao {

    @Insert
    void insert(MenuItem item);

    @Delete
    void delete(MenuItem item);


    @Update
    void update(MenuItem item);

    @Query("SELECT * FROM menu")
    List<MenuItem> getAllMenuItems();

    //Get specific item Id
    @Query("SELECT * FROM menu WHERE item_id =:itemId")
    MenuItem getMenuItemById(int itemId);

    //Get specific item by title
    @Query("SELECT * FROM menu WHERE item_title =:itemTitle")
    MenuItem getMenuItemByTitle(String itemTitle);
}
