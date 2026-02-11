package com.example.comp2000_cw2;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class GuestUserDashboard extends AppCompatActivity {

    Button create_res_page_bttn;
    Button view_res_bttn;

    Button settings_bttn;

    Button menu_bttn;

    TextView welcomeSign;

    User current_user;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_guest_user_dashboard_page);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.user_dash_page), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //Initialise views
        welcomeSign = findViewById(R.id.welcome_guests_dashboard_text);
        create_res_page_bttn = findViewById(R.id.create_res_bttn);
        view_res_bttn = findViewById(R.id.view_res_bttn);
        settings_bttn = findViewById(R.id.settings_bttn);
        menu_bttn = findViewById(R.id.guest_dashboard_menu_bttn);

        // Initialise SessionManager
        SessionManager sessionManager = SessionManager.getInstance(this);

        // Check if the user has logged in
        if(!sessionManager.isLoggedIn() || !sessionManager.isGuest()) {
            Log.d("Permission Error", "User does not have permission to view this file");
            redirectBacktologin();
            return;
        } else {
            displayName(current_user, sessionManager);
        }


        // Intent to take user to create reservations page
        Intent createresintent = new Intent(this, CreateReservationActivity.class);
        create_res_page_bttn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                startActivity(createresintent);

            }
        });

        // Intent to take user to reservations page
        Intent resintent = new Intent(this, GuestReservationsActivity.class);
        // Button to direct guest to reservations page
        view_res_bttn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(resintent);
            }
        });

        Intent settingsintent = new Intent(this, GuestSettingsActivity.class);
        // Button to direct guest to settings page
        settings_bttn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(settingsintent);
            }
        });
        // Intent to take guest to menu page
        Intent menuintent = new Intent(this, GuestMenuActivity.class);
        // Button to direct user to menu page
        menu_bttn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(menuintent);
            }
        });

        if (Build.VERSION.SDK_INT>= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this,
                    android.Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this,
                        new String[]{android.Manifest.permission.POST_NOTIFICATIONS}, 101);
            }
        }
    }

    // method to redirect back to login
    void redirectBacktologin() {

        Toast.makeText(this, "You do not have permission to view this page", Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(this, SignInActivity.class);
        startActivity(intent);
        finish();
    }

    // Method to display user's name for welcome sign
    void displayName(User current_user, SessionManager sessionManager){

        sessionManager = SessionManager.getInstance(this);

        current_user = sessionManager.getCurrentUser();
        Log.d("Username", current_user.getUsername());

        welcomeSign.setText(String.format("Hi, %s", current_user.getUsername()));


    }


}

