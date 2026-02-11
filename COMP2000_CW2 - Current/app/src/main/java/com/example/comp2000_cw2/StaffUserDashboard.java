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

public class StaffUserDashboard extends AppCompatActivity {

    TextView welcomeSign;
    Button view_res_staff_bttn;

    Button settings_staff_bttn;

    Button menu_staff_bttn;

    User current_staff_user;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_staff_dashboard_page);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.staff_dash_page), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        // Initialise views
        welcomeSign = findViewById(R.id.welcome_dashboard_text_2);
        view_res_staff_bttn = findViewById(R.id.view_res_staff_bttn);
        settings_staff_bttn = findViewById(R.id.staff_settings_bttn);
        menu_staff_bttn = findViewById(R.id.staff_men_bttn);

        // Declaring intents
        Intent viewresintent = new Intent(this, StaffReservationActivity.class);
        Intent settingsintent = new Intent(this, StaffSettingsActivity.class);
        Intent menuintent = new Intent(this, StaffMenuActivity.class);

        //Initialise session manager Sinlgeton instance
        SessionManager sessionManager = SessionManager.getInstance(this);

        // Check if the user is the appropriate user
        if(!sessionManager.isLoggedIn() || !sessionManager.isStaff()){
            Log.d("Permission Error", "User does not have permission to view this file");
            redirectBacktologin();
        } else{
            displayName(current_staff_user, sessionManager);
        }

        // Intent to take user to reservations page

        view_res_staff_bttn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                startActivity(viewresintent);

            }
        });

        //Intent to take user to settings page

        settings_staff_bttn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                startActivity(settingsintent);

            }
        });

        // Intent to take user to menu page

        menu_staff_bttn.setOnClickListener(new View.OnClickListener() {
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

        welcomeSign.setText(String.format(" Hi %s", current_user.getUsername()));


    }

}