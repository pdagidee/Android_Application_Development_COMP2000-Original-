package com.example.comp2000_cw2;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Test extends AppCompatActivity {

    TextView t;
    Button b;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_test_ui);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.test_ui_activity), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        t = findViewById(R.id.text1);
// Get all employees
// EmployeeService.getAllEmployees(this);

// Get employee by ID
        UserService.getAllUsers(this);

        User user = new User();
        user.setUsername("servio_caepio");

        UserService.getUserByUserName(this, user, new UserService.UserCallback() {
            @Override
            public void onSuccess(User user) {
                String username = String.valueOf(user.getUsername());
                String displayText = "Username: " + username + "\nEmail: " + user.getEmail() + "\nPassword: " + user.getPassword() + "\nUserID: " + user.get_id();
                t.setText(displayText);
            }

            @Override
            public void onError(String error) {
                t.setText("Error: " + error);
            }

            User allUser = new User();


        });

        User Bubbauser = new User();
        Bubbauser.setUsername("serena_vdw");
        Bubbauser.setPassword("loveisalive");
        Bubbauser.setFirstname("Serena");
        Bubbauser.setLastname("Van der Woodsen");
        Bubbauser.setEmail("serenavdw@hotmail.com");
        Bubbauser.setContact("555-0129");
        Bubbauser.setUsertype("guest");

         UserService.addUser(this, Bubbauser, new UserService.OperationCallback() {

            @Override
            public void onSuccess(String message) {
                t.setText("Message: " + message);
            }

            @Override
            public void onError(String error) {
                t.setText("Error: " + error);
            }
        });

 /*       Bubbauser.setLastname("Warldorf");
        UserService.updateUser(this, Bubbauser, new UserService.OperationCallback() {
            @Override
            public void onSuccess(String message) {
                Log.d("Update message: ", message);
            }

            @Override
            public void onError(String error) {
                Log.d("Update Error: ", error);

            }
        }); */

        /* UserService.deleteUser(this, Bubbauser, new UserService.OperationCallback() {
            @Override
            public void onSuccess(String message) {
                t.setText("Message: " + message);
            }

            @Override
            public void onError(String error) {
                t.setText("Error:" + error);
            }
        });*/
    }
}
