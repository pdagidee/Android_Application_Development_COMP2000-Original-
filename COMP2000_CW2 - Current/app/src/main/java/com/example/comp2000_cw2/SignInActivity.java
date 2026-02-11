package com.example.comp2000_cw2;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Objects;

public class SignInActivity extends AppCompatActivity {

    Button login_bttn, create_acc_bttn;
    EditText username;
    EditText password;
    UserService userService;
    User user;

    String temp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sign_in_page);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.sign_in), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialise session manager
        SessionManager sessionManager = SessionManager.getInstance(this);

        // Bring intent extras
        Intent intent = getIntent();
        String role = intent.getStringExtra("User");

        // Check which role the user picked
        CheckUserRole(role);

        //Get info from fields
        username = findViewById(R.id.cred_username);
        password = findViewById(R.id.cred_password);
        login_bttn = findViewById(R.id.login_submit);
        create_acc_bttn = findViewById(R.id.create_acc_link);


        //


        login_bttn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handlelogin();
            }
        });

        Intent newintent = new Intent(this, CreateAccountActivity.class);
        newintent.putExtra("User", role);

        create_acc_bttn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(newintent);
                Log.d("User Role: ", "The role the user belongs to is: " + role);
            }
        });

    }

    // Method to check user role to pass onto create account if needed
    void CheckUserRole(String string) {
        String guest = "guest";
        if (Objects.equals(string, guest)) {
            Log.d("User Role info: ", "User picked guest");
        } else {
            Log.d("User Role Info: ", "User picked staff");
        }
    }

    // Method to check if user fields are null

    // Method to validate user_credentials
    void handlelogin() {

        String user_name = username.getText().toString();
        String user_password = password.getText().toString();

        if (user_name.isEmpty() || user_password.isEmpty()) {
            Toast.makeText(this, "Please enter your credentials", Toast.LENGTH_SHORT).show();
        return;
        }

        User loginUser = new User();
        loginUser.setUsername(user_name);
        loginUser.setPassword(user_password);
        String message = "Welcome back" + loginUser.getUsername()
        ;
         UserService.getUserByUserName(this, loginUser, new UserService.UserCallback() {

                @Override
                public void onSuccess(User user) {
                    Log.d("User found!", "User was found");
                    if (Objects.equals(user.getPassword() , user_password) ) {
                        Toast.makeText(getApplicationContext(), message, Toast.LENGTH_SHORT).show();
                        directOnRole(user);
                        finish();

                    }
                }

                @Override
                public void onError(String error) {

                    Log.d("User not found!", "Failed to find user");

                    Log.d("Login", "User not found");
                    Toast.makeText(SignInActivity.this, "Invalid credentials", Toast.LENGTH_SHORT).show();


                }
            });
        }

        // method to direct user to appropriate dashboard page based on user role
        void directOnRole(User user){

        // Call Session Manager and save SharedPrefs
            SessionManager.getInstance(this).login(user);

            if(SessionManager.getInstance(this).isGuest()){
                Intent intent = new Intent(getApplicationContext(), GuestUserDashboard.class);
                startActivity(intent);
                finish();
            } else {
                Intent intent = new Intent(getApplicationContext(), StaffUserDashboard.class);
                startActivity(intent);
                finish();
            }
        }
    }



