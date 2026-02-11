package com.example.comp2000_cw2;


import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(
        tableName="menu",
        indices = {@Index(value = {"item_title"}, unique = true)
        })
public class MenuItem {
    @PrimaryKey(autoGenerate = true)
    private int item_id;

    private String item_title;
    private int item_image;
    private double item_price;
    private String item_description;


    // Constructor for Database
    public MenuItem(String item_title, int item_image, double item_price, String item_description){
        this.item_title = item_title;
        this.item_image = item_image;
        this.item_price = item_price;
        this.item_description = item_description;
    }

    public int getItem_id() {
        return item_id;
    }

    public void setItem_id(int item_id) {
        this.item_id = item_id;
    }

    public String getItem_title() {
        return item_title;
    }

    public void setItem_title(String item_title) {
        this.item_title = item_title;
    }

    public int getItem_image() {
        return item_image;
    }

    public void setItem_image(int item_image) {
        this.item_image = item_image;
    }

    public double getItem_price() {
        return item_price;
    }

    public void setItem_price(double item_price) {
        this.item_price = item_price;
    }

    public String getItem_description() {
        return item_description;
    }

    public void setItem_description(String item_description) {
        this.item_description = item_description;
    }
}
