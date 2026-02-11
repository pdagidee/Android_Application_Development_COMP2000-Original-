package com.example.comp2000_cw2;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Objects;

public class CreateAccountActivity extends AppCompatActivity {

    // Setting button for creating account
    Button create_acc_bttn2;
    EditText username;
    EditText password;
    EditText firstname;
    EditText lastname;
    EditText email;
    EditText contact;

    User user;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_create_account);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.create_account), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialise Session Manager for this instance
        SessionManager sessionManager = SessionManager.getInstance(this);

        user = new User();
        // Bring Intent extras
        Intent intent = getIntent();
        String role = intent.getStringExtra("User");

        // Check which role the user picked
        CheckUserRole(role);


        username = findViewById(R.id.create_acc_username);
        password = findViewById(R.id.create_acc_password);
        firstname = findViewById(R.id.create_acc_fname);
        lastname = findViewById(R.id.create_acc_lastname);
        email = findViewById(R.id.create_acc_email_address);
        contact = findViewById(R.id.create_acc_phone);

        create_acc_bttn2 = findViewById(R.id.create_acc);

        create_acc_bttn2.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v){

                handleSignIn(sessionManager, role, user);
                /*Intent intent = new Intent (getApplicationContext(), SignInActivity.class);
                startActivity(intent);*/
            }
        });
    }

    void CheckUserRole(String string) {
        String guest = "guest";
        if (Objects.equals(string, guest)) {
            Log.d("User Role info: ", "User picked guest");
        } else {
            Log.d("User Role Info: ", "User picked staff");
        }
    }

    void handleSignIn(SessionManager sessionManager, String string, User createUser){

        String user_name = username.getText().toString().trim();
        String user_password = password.getText().toString().trim();
        String user_firstname = firstname.getText().toString().trim();
        String user_lastname = lastname.getText().toString().trim();
        String user_email = email.getText().toString().trim();
        String user_contact = contact.getText().toString().trim();
        String message_user = "Welcome new user!";

        Context ctx = CreateAccountActivity.this;

        if (user_name.isEmpty() || user_password.isEmpty()
                || user_firstname.isEmpty()
                || user_lastname.isEmpty()
                || user_email.isEmpty()
                || user_contact.isEmpty()) {
            Toast.makeText(ctx, "Please enter your credentials", Toast.LENGTH_SHORT).show();
            return;
        } else {
            createUser.setUsername(user_name);
            createUser.setPassword(user_password);
            createUser.setFirstname(user_firstname);
            createUser.setLastname(user_lastname);
            createUser.setEmail(user_email);
            createUser.setContact(user_contact);
            createUser.setUsertype(string);

            // Running Network Calls in a thread

            UserService.addUser(ctx, createUser, new UserService.OperationCallback() {
                @Override
                public void onSuccess(String message) {
                    Toast.makeText(getApplicationContext(), message_user, Toast.LENGTH_SHORT).show();
                    Log.d("User creation success", "Successfully created new user" + createUser.getFirstname());
                    directToLogin(sessionManager, createUser);
                }

                @Override
                public void onError(String error) {
                    Log.d("User creation error", "Failed to create new user");

                }
            });
        }
    }

    void directToLogin(SessionManager sessionManager, User user){
        // Saved Prefs
        sessionManager.login(user);

        if (sessionManager.isGuest()) {
            Intent newintent = new Intent(this, GuestUserDashboard.class);
            startActivity(newintent);
        } else {
            Intent newintent = new Intent(this, StaffUserDashboard.class);
            startActivity(newintent);
        }

    }

}
