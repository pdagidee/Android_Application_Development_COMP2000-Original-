package com.example.comp2000_cw2;

import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(
        tableName="reservations",
        indices = {@Index(value = {"res_name"}, unique = true)
        })
public class Reservation {

    @PrimaryKey (autoGenerate = true)
    private long res_id;

    private String username;
    private int guest_no;
    private String res_name;
    private String res_date;
    private String res_time;
    private String res_status;

    // Constructor for Reservation
    public Reservation(String username, int guest_no, String res_name, String res_date, String res_time, String res_status){
        this.username = username;
        this.guest_no = guest_no;
        this.res_name = res_name;
        this.res_date = res_date;
        this.res_time = res_time;
        this.res_status = res_status;
    }



    // Getter and Setter Methods


    public long getRes_id() {
        return res_id;
    }

    public void setRes_id(long res_id) {
        this.res_id = res_id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getGuest_no() {
        return guest_no;
    }

    public void setGuest_no(int guest_no) {
        this.guest_no = guest_no;
    }

    public String getRes_name() {
        return res_name;
    }

    public void setRes_name(String res_name) {
        this.res_name = res_name;
    }

    public String getRes_date() {
        return res_date;
    }

    public void setRes_date(String res_date) {
        this.res_date = res_date;
    }

    public String getRes_time() {
        return res_time;
    }

    public void setRes_time(String res_time) {
        this.res_time = res_time;
    }

    public String getRes_status() {
        return res_status;
    }

    public void setRes_status(String res_status) {
        this.res_status = res_status;
    }
}
