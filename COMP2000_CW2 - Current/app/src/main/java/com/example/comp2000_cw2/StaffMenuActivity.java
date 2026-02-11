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

public class StaffMenuActivity extends AppCompatActivity {
    Button back_bttn;

    Button add_bttn;
    private RecyclerView recyclerView;
    private StaffMenuItemAdapter staffMenuItemAdapter;
    private List<StaffMenuListItem> MenuList;
    private MenuDao menuDao;
    String item_title;

    boolean menu = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_staff_menu);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.staff_menu), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        back_bttn = findViewById(R.id.staff_menu_back_bttn);
        add_bttn = findViewById(R.id.add_menu_item_bttn);
        // Initialise Database
        RestaurantDatabase db = RestaurantDatabase.getInstance(this);
        menuDao = db.menuDao();

        // Initialise RecyclerView
        recyclerView = findViewById(R.id.staff_menu_recycler);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Initialise data and adapter
        MenuList = new ArrayList<>();
        addTestData();
        loadData();
        staffMenuItemAdapter = new StaffMenuItemAdapter(this, MenuList, (OnItemClickListener<StaffMenuListItem>) item -> {
            item_title = item.menu_title;
            Toast.makeText(this, "Clicked: " + item.menu_title, Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(getApplicationContext(), StaffViewMenuItemActivity.class);
            intent.putExtra("title", item_title);
            startActivity(intent);

        });
        recyclerView.setAdapter(staffMenuItemAdapter);

        Intent backintent = new Intent (this,  StaffUserDashboard.class);
        back_bttn.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v){

                startActivity(backintent);
                Log.d("Back button log", "Successfully departed from Guest_Menu");
            }
        });
        Intent addintent = new Intent(this, AddMenuItemActivity.class);
        add_bttn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(addintent);

            }
        });

    }

    private void addTestData() {
        new Thread(() ->{
            if (menuDao.getAllMenuItems().isEmpty()) {
               MenuItem test_item1 = new MenuItem(
                        "Lasagna",
                        R.drawable.menu_book_2_29dp_000000_fill0_wght400_grad0_opsz24,
                        8.99,
                        "This delicious lasagna is half off on Wednesdays!");

                MenuItem test_item2 = new MenuItem(
                        "Pizza",
                        R.drawable.pizza,
                        12.99,
                        "This pepperoni goes hard with some drinks!");
                MenuItem test_item3 = new MenuItem (
                       "Spaghetti",
                        R.drawable.spaghetti,
                        7.99,
                        "This spaghetti tastes like heaven!"
                );

                menuDao.insert(test_item1);
                menuDao.insert(test_item2);
                menuDao.insert(test_item3);
            }
            runOnUiThread( () -> loadData());
        }).start();
    }
    private void loadData() {
        // Sample data for testing
        // Load from database instead of sample data
        new Thread(() -> {
            List<MenuItem> menuitems = menuDao.getAllMenuItems();  // Get all reservations

            // Convert MenuItem to MenuListItem
            List<StaffMenuListItem> displayList = new ArrayList<>();
            for(MenuItem item: menuitems) {
                displayList.add(new StaffMenuListItem(
                        item.getItem_image(),
                        item.getItem_title(),
                        "$" + item.getItem_price()
                ));
            }
            runOnUiThread(() -> {
                MenuList.clear();
                MenuList.addAll(displayList);
                staffMenuItemAdapter.notifyDataSetChanged();  // Update display
            });
        }).start();
    }
}
