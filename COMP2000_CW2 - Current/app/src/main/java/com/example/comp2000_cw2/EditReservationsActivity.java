package com.example.comp2000_cw2;

import static java.lang.Integer.parseInt;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class EditReservationsActivity extends AppCompatActivity
        implements DatePickerFragment.DatePickerListener,
        TimePickerFragment.TimePickerListener {

    EditText guest_number_view;
    EditText res_name_view;
    EditText time_view;
    EditText date_view;
    Button back_btnn;

    Button save_bttn;

    Button cancel_bttn;

    ResDao resDao;

    Reservation existingRes;

    String current_res_name;

    AppNotificationHelper notificationHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_edit_reservations);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.edit_reservation), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        // Initialise the views
        back_btnn = findViewById(R.id.edit_res_back_bttn);
        save_bttn = findViewById(R.id.save_res_bttn);
        cancel_bttn = findViewById(R.id.cancel_res_bttn);
        guest_number_view = findViewById(R.id.guests_input);
        res_name_view = findViewById(R.id.res_name_input);
        date_view = findViewById(R.id.res_date_input);
        time_view = findViewById(R.id.res_time_input);

        // Declare the intents
        Intent previntent = new Intent(this, GuestUserDashboard.class);
        Intent saveintent = new Intent(this, GuestReservationsActivity.class);
        Intent cancelintent = new Intent(this, GuestReservationsActivity.class);
        // Initialise the sessionManager
        SessionManager sessionManager = SessionManager.getInstance(this);

        // Initialise notificationManager
        notificationHelper = new AppNotificationHelper(this);

        // Check if user is on appropriate screen
        if (!sessionManager.isLoggedIn() || !sessionManager.isGuest()) {
            redirectToLogin();
            return;
        }

        // Initialise the database
        RestaurantDatabase db = RestaurantDatabase.getInstance(this);
        resDao = db.resDao();

        // Get reservation ID from intent
        String res_name = getIntent().getStringExtra("res_name");
        if (res_name == null) {
            Toast.makeText(this, "Error loading reservation", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        
        current_res_name = res_name;

        // Load existing reservation data
        loadReservation();

        // Show date picker when the field is clicked
        date_view.setOnClickListener(v -> {
            DatePickerFragment datePickerFragment = new DatePickerFragment();
            datePickerFragment.show(getSupportFragmentManager(), "datePicker");
        });

        // Show the time picker when teh field is clicked
        time_view.setOnClickListener(v -> {
            TimePickerFragment timePickerFragment = new TimePickerFragment();
            timePickerFragment.show(getSupportFragmentManager(), "timePicker");
        });

        back_btnn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(previntent);

            }
        });

        save_bttn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                updateReservation(sessionManager);
                startActivity(saveintent);
                if (sessionManager.isNotifPref()) {
                    notificationHelper.notifyGuestConfirmed();
                }
            }
        });

        cancel_bttn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(cancelintent);
            }
        });

    }

    // Method to redirect to login
    void redirectToLogin() {

        Intent redirintent = new Intent(this, SignInActivity.class);
        startActivity(redirintent);
        finish();

    }

    // Method to load existing reservation
    void loadReservation() {
        new Thread(() -> {
            existingRes = resDao.getReservationByResName(current_res_name);

            runOnUiThread(() -> {
                if (existingRes != null) {
                    guest_number_view.setText(String.valueOf(existingRes.getGuest_no()));
                    res_name_view.setText(existingRes.getRes_name());
                    date_view.setText(existingRes.getRes_date());
                    time_view.setText(existingRes.getRes_time());
                } else {
                    Toast.makeText(this, "Reservation not found", Toast.LENGTH_SHORT).show();
                    finish();
                }
            });
        }).start();
    }

    // Method to update reservation
    void updateReservation(SessionManager sessionManager) {

        User resuser = new User();
        resuser = sessionManager.getCurrentUser();
        sessionManager.getCurrentUser();

        String guest_number = guest_number_view.getText().toString().trim();
        String res_name = res_name_view.getText().toString().trim();
        String date = date_view.getText().toString().trim();
        String time = time_view.getText().toString().trim();
        int guest_no = parseInt(guest_number);

        if (guest_number.isEmpty() || res_name.isEmpty() || date.isEmpty() || time.isEmpty()) {
            Toast.makeText(this, "Please enter your reservation details", Toast.LENGTH_SHORT).show();
            return;} else {
            existingRes.setGuest_no(guest_no);
            existingRes.setRes_name(res_name);
            existingRes.setRes_date(date);
            existingRes.setRes_time(time);
        }

        new Thread(() -> {
            resDao.update(existingRes);

            runOnUiThread(() -> {
                Toast.makeText(this, "Your reservation has been updated!", Toast.LENGTH_SHORT).show();
            });
        }).start();

    }

    @Override
    public void onDateSelected(int year, int month, int day) {
        String date = String.format("%02d/%02d/%d", day, month + 1, year);
        date_view.setText(date);
    }

    @Override
    public void onTimeSelected(int hour, int minute) {
        // Format and display the selected time
        String time = String.format("%02d:%02d", hour, minute);
        time_view.setText(time);


    }
}

