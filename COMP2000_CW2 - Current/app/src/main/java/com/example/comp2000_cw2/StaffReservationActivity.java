package com.example.comp2000_cw2;

import android.content.Intent;
import android.os.Bundle;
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

public class StaffReservationActivity extends AppCompatActivity {

    Button back_bttn;

    private RecyclerView recyclerView;

    private StaffResItemAdapter staffresadapter;
    private List<StaffResListItem> StaffResList;
    private ResDao resDao;
    String view_res_name;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_staff_reservations);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.staff_res_page), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        back_bttn = findViewById(R.id.back_bttn_staff_res);

        // Initialise session manager
        SessionManager sessionManager = SessionManager.getInstance(this);

        // Check if user is in appropriate page
        if (!sessionManager.isLoggedIn() || !sessionManager.isStaff()) {
            redirectToLogin();
            return;
        }

        // Initialise Database
        RestaurantDatabase db = RestaurantDatabase.getInstance(this);
        resDao = db.resDao();

        // Initialise RecyclerView
        recyclerView = findViewById(R.id.staff_res_recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Initialise data and adapter
        StaffResList = new ArrayList<>();
        // addTestData();


        staffresadapter = new StaffResItemAdapter(this, StaffResList, (OnItemClickListener<StaffResListItem>) item -> {
            view_res_name = item.res_name;
            Toast.makeText(this, "Clicked: " + item.res_name, Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(this, ViewResStaffActivity.class);
            intent.putExtra("res_name", view_res_name);
            startActivity(intent);
        });
        recyclerView.setAdapter(staffresadapter);
        loadData();

        Intent backintent = new Intent(this, StaffUserDashboard.class);
        back_bttn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(backintent);
            }
        });

    }

    private void addTestData() {
        new Thread(() -> {
            if (resDao.getAll().isEmpty()) {
                Reservation test_item1 = new Reservation(
                        "JeliJeli",
                        1,
                        "DANICA",
                        "24/09/2025",
                        "09:00 AM",
                        "Confirmed"
                );

                resDao.insert(test_item1);
            }
            runOnUiThread(() -> loadData());
        }).start();
    }

    private void loadData() {
        // Sample data for testing
        // Load from database instead of sample data
        new Thread(() -> {
            List<Reservation> resitems = resDao.getAll();  // Get all reservations

            // Convert MenuItem to MenuListItem
            List<StaffResListItem> displayList = new ArrayList<>();
            for (Reservation item : resitems) {
                displayList.add(new StaffResListItem(
                        item.getRes_status(),
                        item.getRes_name(),
                        item.getRes_date()
                ));
            }
            runOnUiThread(() -> {
                StaffResList.clear();
                StaffResList.addAll(displayList);
                staffresadapter.notifyDataSetChanged();  // Update display
            });
        }).start();
    }

    // method to redirect user back to login
    void redirectToLogin() {

        Intent redirintent = new Intent(this, SignInActivity.class);
        startActivity(redirintent);
        finish();
    }

}