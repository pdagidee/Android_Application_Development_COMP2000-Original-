package com.example.comp2000_cw2;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.switchmaterial.SwitchMaterial;

public class EditNotificationsGuests extends AppCompatActivity {

    SwitchMaterial yes_switch;
    SwitchMaterial no_switch;

    Button back_button;
    Button save_button;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_guest_notification_settings);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.guests_notification_settings), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialise the views with colors
        back_button = findViewById(R.id.guests_back_bttn_notif_setts);
        save_button = findViewById(R.id.save_bttn_notifs_guests);
        yes_switch = findViewById(R.id.guests_settings_notifs_true);
        no_switch = findViewById(R.id.guest_settings_notifs_false);
        yes_switch.setUseMaterialThemeColors(true);
        no_switch.setUseMaterialThemeColors(true);

        //Defining intents
        Intent backtosetsintent = new Intent(this, GuestSettingsActivity.class);

        // Initialise session manager for usage
        SessionManager sessionManager = SessionManager.getInstance(this);

        // Check the current user
        if(!sessionManager.isLoggedIn() || !sessionManager.isGuest()){
            redirectToLogin();
            return;
        }

        // Enable notifications
        yes_switch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if(isChecked){
                sessionManager.setNotifsEnabled(true);
                String notifs = sessionManager.isNotifPref().toString();
                Toast.makeText(this, "Notifications are now enabled", Toast.LENGTH_SHORT).show();
                Log.d("User Notifications", notifs);

            }
        });

        // Disable notifications
        no_switch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if(isChecked){
                sessionManager.setNotifsEnabled(false);
                String notifs = sessionManager.isNotifPref().toString();
                Toast.makeText(this, "Notifications are no longer enabled", Toast.LENGTH_SHORT).show();
                Log.d("User Notifications", notifs);
            }
        });

        // Back button
        back_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(backtosetsintent);

            }
        });

        // Save button
        save_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(EditNotificationsGuests.this, "Preferences saved", Toast.LENGTH_SHORT).show();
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