package com.example.comp2000_cw2;

import static com.google.gson.JsonParser.parseString;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ViewResGuestActivity extends AppCompatActivity {

    TextView res_name_title;
    TextView res_name;
    TextView guest_number;
    TextView res_date;
    TextView res_time;

    TextView res_status;

    ResDao resDao;

    Button edit_bttn;

    Reservation reservation;

    String view_res_name;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_view_res_guest);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.view_res_guest), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialise the text views
        res_name_title = findViewById(R.id.view_res_guest_title);
        res_name = findViewById(R.id.view_guest_res_name);
        guest_number = findViewById(R.id.view_guest_res_guest_num);
        res_date = findViewById(R.id.view_guest_res_date_placeholder);
        res_time = findViewById(R.id.view_guest_res_time_placeholder);
        res_status = findViewById(R.id.view_guest_res_status_default);
        edit_bttn = findViewById(R.id.view_res_guest_save);

        // Initialise session manager
        SessionManager sessionManager = SessionManager.getInstance(this);

        // Check if user is appropriate role
        if(!sessionManager.isLoggedIn() || !sessionManager.isGuest()){
            redirectToLogin();
            return;
        }

        // Get extras from intent
        Intent intent = getIntent();
        view_res_name = intent.getStringExtra("res_name");

        // Initialise database
        RestaurantDatabase db = RestaurantDatabase.getInstance(this);
        resDao = db.resDao();

        // Display res
        getResItem(view_res_name);



        // Declare new intents
        Intent editintent = new Intent(this, EditReservationsActivity.class);
        Intent delintent = new Intent(this, GuestReservationsActivity.class);

        edit_bttn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                editintent.putExtra("res name", view_res_name);
                startActivity(editintent);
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

        new Thread (() -> {
        Reservation res = resDao.getReservationByResName(resfromintent);
        runOnUiThread(() -> {
            res_name_title.setText(res.getRes_name());
            guest_number.setText(String.valueOf(res.getGuest_no()));
            res_date.setText(res.getRes_date());
            res_time.setText(res.getRes_time());
            res_status.setText(res.getRes_status());
        });
    }).start();
    }
}
