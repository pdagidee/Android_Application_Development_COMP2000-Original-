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

public class GuestSettingsActivity extends AppCompatActivity {

    Button back_bttn;
    Button guest_edit_notifs;

    Button guest_edit_profile;

    Button guest_logout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_guest_settings);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.guest_settings), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialise SessionManager
        SessionManager sessionManager = SessionManager.getInstance(this);

        // Check if appropriate user
        if(!sessionManager.isLoggedIn() || !sessionManager.isGuest()){
            redirectToLogin();
            return;
        }

        back_bttn = findViewById(R.id.settings_back_button_guests);
        guest_edit_notifs = findViewById(R.id.edit_notif_settings_guests_bttn);
        guest_edit_profile = findViewById(R.id.edit_profile_guests_bttn);
        guest_logout = findViewById(R.id.guests_logout_bttn);

        Intent previntent = new Intent(this, GuestUserDashboard.class);
        Intent notifintent = new Intent(this, EditNotificationsGuests.class);
        Intent logoutintent = new Intent(this, SignInActivity.class);

        back_bttn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(previntent);
            }
        });

        guest_edit_notifs.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(notifintent);
            }
        });

        guest_logout.setOnClickListener(new View.OnClickListener() {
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
