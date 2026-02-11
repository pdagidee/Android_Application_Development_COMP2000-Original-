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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class GuestReservationsActivity extends AppCompatActivity {

    Button back_bttn;
    private RecyclerView recyclerView;

    private GuestResItemAdapter guestresadapter;
    private List<ResListItem> ResList;
    private ResDao resDao;
    String view_res_name;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_guest_reservations);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.guest_res), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialise session manager
        SessionManager sessionManager = SessionManager.getInstance(this);

        // Check if user is in appropriate page
        if (!sessionManager.isLoggedIn() || !sessionManager.isGuest()) {
            redirectToLogin();
            return;
        }
        // Initialise Database
        RestaurantDatabase db = RestaurantDatabase.getInstance(this);
        resDao = db.resDao();

        // Initialise RecyclerView
        recyclerView = findViewById(R.id.guest_res_recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Initialise data and adapter
        ResList = new ArrayList<>();

        // Get current user and initialise list
        User current_user = sessionManager.getCurrentUser();
        // addTestData(current_user);


        guestresadapter = new GuestResItemAdapter(this, ResList, (OnItemClickListener<ResListItem>) item -> {
            view_res_name = item.res_name;
            Toast.makeText(this, "Clicked: " + item.res_name, Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(getApplicationContext(), ViewResGuestActivity.class);
            intent.putExtra("res_name", view_res_name);
            startActivity(intent);
        });
        recyclerView.setAdapter(guestresadapter);

        loadData(current_user);

        back_bttn = findViewById(R.id.back_bttn_guest_res);

        back_bttn.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v){
                Intent intent = new Intent (getApplicationContext(), GuestUserDashboard.class);
                startActivity(intent);
                Log.d("Back button log", "Successfully departed from Guest_Menu");
            }
        });
    }

    private void addTestData(User user) {
        new Thread(() ->{
            if (resDao.getAll().isEmpty()) {
                Reservation test_item1 = new Reservation(
                        "servio_caepio",
                        1,
                        "DANICA",
                        "24/09/2025",
                        "09:00 AM",
                        "Confirmed"
                        );

                resDao.insert(test_item1);
            }
            runOnUiThread( () -> loadData(user));
        }).start();
    }

    private void loadData(User current_user) {
        // Load from database instead of sample data
        new Thread(() -> {
            List<Reservation> resitems = resDao.getUserReservations(current_user.getUsername());  // Get all reservations
            Log.d("Current user is:", current_user.getUsername());
            Log.d("DB_COUNT", "Total rows: " + resDao.getAll().size());
            Log.d("RES_QUERY_SIZE", "Returned rows: " + resitems.size());

            // Convert MenuItem to MenuListItem
            List<ResListItem> displayList = new ArrayList<>();
            for(Reservation item: resitems) {
                displayList.add(new ResListItem(
                        item.getRes_status(),
                        item.getRes_name(),
                        item.getRes_date()
                ));
            }
            runOnUiThread(() -> {
                ResList.clear();
                ResList.addAll(displayList);
                guestresadapter.notifyDataSetChanged();  // Update display
            });
        }).start();
    }

    void redirectToLogin(){

        Intent redirintent = new Intent(this, SignInActivity.class);
        startActivity(redirintent);
        finish();

    }
    }
