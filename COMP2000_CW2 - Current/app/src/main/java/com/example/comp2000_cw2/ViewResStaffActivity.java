package com.example.comp2000_cw2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ViewResStaffActivity extends AppCompatActivity {

    TextView res_name_title;
    TextView res_name;
    TextView res_date;
    TextView res_time;
    TextView res_status;

    ResDao resDao;

    Button back_bttn;
    Button cancel_bttn;

    private Reservation reservation;

    String view_res_name;

    AppNotificationHelper notificationHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_view_res_staff); // Changed to match XML
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.view_res_staff), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialise the text views - mapped to XML IDs
        res_name_title = findViewById(R.id.customer_res);
        res_name = findViewById(R.id.view_res_name_text);
        res_date = findViewById(R.id.view_res_date_text);
        res_time = findViewById(R.id.view_res_time_text);
        res_status = findViewById(R.id.staff_view_res_title);
        back_bttn = findViewById(R.id.back_bttn_view_res_staff);
        cancel_bttn = findViewById(R.id.cancel_view_res_staff);

        // Initialise session manager
        SessionManager sessionManager = SessionManager.getInstance(this);

        // Check if user is appropriate role
         if (!sessionManager.isLoggedIn() || !sessionManager.isStaff()) {
            redirectToLogin();
            return;
        }

        //Initialise Notification Helper
        AppNotificationHelper appNotificationHelper = new AppNotificationHelper(this);

        // Get extras from intent
        Intent intent = getIntent();
        view_res_name = intent.getStringExtra("res_name");

        // Initialise database
        RestaurantDatabase db = RestaurantDatabase.getInstance(this);
        resDao = db.resDao();

        // Display res
        getResItem(view_res_name);

        // Declare intents
        Intent backintent = new Intent(this, StaffReservationActivity.class);
        // Back button listener
        back_bttn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(backintent);

            }
        });

        cancel_bttn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                cancel_res(view_res_name);
                if (sessionManager.isNotifPref()){
                    notificationHelper.notifyStaffCancel();

                }
            }
        });

    }


    // Method to redirect to login
    void redirectToLogin() {
        Intent redirintent = new Intent(this, SignInActivity.class);
        startActivity(redirintent);
        finish();
    }

    // Method to get res_item from database
    void getResItem(String resfromintent) {
        new Thread(() -> {
            Reservation res = resDao.getReservationByResName(resfromintent);
            runOnUiThread(() -> {
                res_name.setText(res.getRes_name());
                res_date.setText(res.getRes_date());
                res_time.setText(res.getRes_time());
                res_status.setText(res.getRes_status());
            });
        }).start();


    }

    // Method to cancel reservation
    void cancel_res(String resfromintent) {
        new Thread(() -> {
            reservation = resDao.getReservationByResName(resfromintent);
            reservation.setRes_status("cancelled");
            resDao.update(reservation);
            runOnUiThread(() -> {
                Toast.makeText(this, "The user's reservation has been modified", Toast.LENGTH_SHORT).show();
            });
        }).start();
    }
    }

