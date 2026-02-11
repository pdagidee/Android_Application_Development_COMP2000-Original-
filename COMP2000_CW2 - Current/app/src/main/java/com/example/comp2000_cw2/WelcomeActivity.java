// This is the class for the login page for both Guest and Staff users

package com.example.comp2000_cw2;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class WelcomeActivity extends AppCompatActivity {

    Button guest_bttn, staff_bttn;

    SessionManager sessionManager;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_welcome);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.login), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        sessionManager = SessionManager.getInstance(this);
          // Check if user has already logged in and direct them
        CheckLogin();

        guest_bttn = findViewById(R.id.guest_user_bttn);
        staff_bttn = findViewById(R.id.staff_user_bttn);

        // Intent to take user to login activity
        Intent loginintent = new Intent (this, SignInActivity.class);
        // Setting onclick method to take user to designated-role activity dashboard
        guest_bttn.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v){

                loginintent.putExtra("User", "guest");
                startActivity(loginintent);
                Log.d("User Role: ", "The user picked a guest role");

            }
        });
        // Intent to take user to signinactivity via staff button
        Intent loginintent2 = new Intent (WelcomeActivity.this, SignInActivity.class);
        staff_bttn.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v){
                loginintent2.putExtra("User", "staff");
                startActivity(loginintent2);
                Log.d("User Role: ", "The user picked a staff role");
            }
        });
    }

    void CheckLogin(){
        if(sessionManager.isLoggedIn() && sessionManager.isGuest()){
            Intent intent = new Intent(this, GuestUserDashboard.class);
            startActivity(intent);
            Log.d("User Login: ", "The user is a guest");
        } else if (sessionManager.isLoggedIn() && sessionManager.isStaff()) {
            Intent intent = new Intent(this, StaffUserDashboard.class);
            startActivity(intent);
            Log.d("User Login: ", "The user is a staff");
        } else {
            Log.d("User Login: ", "The user is not logged in");
        }
    }

    }