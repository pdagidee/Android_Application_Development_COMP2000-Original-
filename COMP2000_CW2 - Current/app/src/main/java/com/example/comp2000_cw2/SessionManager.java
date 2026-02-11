package com.example.comp2000_cw2;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {

    private static SessionManager instance;
    private static final String PREF_NAME = "ReservationAppSession";

    private static final String USER_ID = "user_id";
    private static final String IS_LOGGED_IN = "is_logged_in";
    private static final String USER_NAME = "user_name";
    private static final String USER_EMAIL = "user_email";

    private static final String USER_PHONE = "user_phone";
    private static final String USER_ROLE = "user_role";
    private static final String NOTIFS_ENABLED = "notifs_enabled";

    private static final String GUEST_ROLE = "guest";
    private static final String STAFF_ROLE = "staff";

    private SharedPreferences sharedPreferences;

    // Private constructor
    private SessionManager(Context context) {
        sharedPreferences = context.getApplicationContext()
                .getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    // Method to get one instance for the entire application
    public static synchronized SessionManager getInstance(Context context){
        if (instance == null) {
            instance = new SessionManager(context);
        }
        return instance;
    }

    // For CreateAccount form fill
     /* public void loginGuest (String userId, String name, String email, String userPhone) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean(IS_LOGGED_IN, true);
        editor.putString(USER_ID, userId);
        editor.putString(USER_NAME, name);
        editor.putString(USER_EMAIL, email);
        editor.putString(USER_ROLE, GUEST_ROLE);
        editor.putBoolean(NOTIFS_ENABLED, true);
        editor.apply();
    }

    public void loginStaff (int userId, String name, String email, String userPhone) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean(IS_LOGGED_IN, true);
        editor.putString(USER_NAME, name);
        editor.putString(USER_EMAIL, email);
        editor.putString(USER_PHONE, userPhone);
        editor.putString(USER_ROLE, STAFF_ROLE);
        editor.putBoolean(NOTIFS_ENABLED, true);
        editor.apply();
    } */

    // Convenience method for login using User object
    public void login(User user) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean(IS_LOGGED_IN, true);
        editor.putString(USER_NAME, user.getUsername());
        editor.putString(USER_EMAIL, user.getEmail());
        editor.putString(USER_PHONE, user.getContact(getPhone()));
        editor.putString(USER_ROLE, user.getUsertype());
        editor.putBoolean(NOTIFS_ENABLED, true);
        editor.apply();
    }

    // Method to logout and clear all session data
    public void logout() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear(); // Remove all saved data
        editor.apply();
    }

    // Method that checks if user is logged in
    public boolean isLoggedIn() {
        return sharedPreferences.getBoolean(IS_LOGGED_IN, false);
    }

    // Method that checks if user is a guest
    public boolean isGuest(){
        String role = sharedPreferences.getString(USER_ROLE, "");
        return role.equals(GUEST_ROLE);
    }

    // Method that checks if the user is a staff
    public boolean isStaff() {
        String role = sharedPreferences.getString(USER_ROLE, "" );
        return role.equals(STAFF_ROLE);
    }

    // Methods to get and set important user info for shared preferences;
    public String getUserRole() {
        return sharedPreferences.getString(USER_ROLE, "");
    }
    public String getUsername() {
        return sharedPreferences.getString(USER_NAME, "");
    }

    public String getUserEmail() {
        return sharedPreferences.getString(USER_EMAIL, "");
    }

    public Boolean getNotifsEnabled() {
        return sharedPreferences.getBoolean(NOTIFS_ENABLED, true);
    }

    public String getPhone() {
        return sharedPreferences.getString(USER_PHONE,"");
    }

    public Boolean isNotifPref(){
        return sharedPreferences.getBoolean(NOTIFS_ENABLED, true);
    }

    // Methods to update user information
    public void updateUserName(String newName) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(USER_NAME, newName);
        editor.apply();
    }

    public void updateUserEmail(String newEmail) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(USER_EMAIL, newEmail);
        editor.apply();
    }

    // Methods for checking & altering notifications
    public boolean areNotifsEnabled() {
        return sharedPreferences.getBoolean(NOTIFS_ENABLED, true);
    }

    public void setNotifsEnabled(boolean enabled) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean(NOTIFS_ENABLED, enabled);
        editor.apply();
    }

    // Get complete user details stored as user object for convenience
    public User getCurrentUser() {
        if(!isLoggedIn()) {
            return null;
        }

        User user = new User();
        user.setUsername(getUsername());
        user.setContact(getPhone());
        user.setEmail(getUserEmail());
        user.setUsertype(getUserRole());

        return user;
    }

}
