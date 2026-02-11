package com.example.comp2000_cw2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class StaffSettingsActivity extends AppCompatActivity {

    Button back_bttn;
    Button staff_edit_notifs;

    Button staff_edit_profile;

    Button staff_logout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_staff_settings_page);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.staff_settings), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialise SessionManager
        SessionManager sessionManager = SessionManager.getInstance(this);

        // Check if appropriate user
        if(!sessionManager.isLoggedIn() || !sessionManager.isStaff()){
            redirectToLogin();
        }

        back_bttn = findViewById(R.id.settings_back_button_staff);
        staff_edit_notifs = findViewById(R.id.edit_notif_settings_staff_bttn);
        staff_edit_profile = findViewById(R.id.edit_profile_staff_bttn);
        staff_logout = findViewById(R.id.staff_logout_bttn);

        Intent previntent = new Intent(this, StaffUserDashboard.class);
        Intent notifintent = new Intent(this, EditNotificationsStaff.class);
        Intent logoutintent = new Intent(this, SignInActivity.class);

        back_bttn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(previntent);
            }
        });

        staff_edit_notifs.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(notifintent);
            }
        });

        staff_logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(logoutintent);
                sessionManager.logout();
            }
        });
    }

    // method to redirect to login
    void redirectToLogin(){

        Intent redirintent = new Intent(this, SignInActivity.class);
        startActivity(redirintent);
        finish();

    }
}


