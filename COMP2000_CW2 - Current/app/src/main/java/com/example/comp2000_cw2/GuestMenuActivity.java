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

public class GuestMenuActivity extends AppCompatActivity {

    Button back_bttn;
    private RecyclerView recyclerView;
    private GuestMenuItemAdapter guestmadapter;
    private List<MenuListItem> MenuList;
    private MenuDao menuDao;
    String item_title;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_guests_menu);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.guest_menu), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialise sessionmanager
        SessionManager sessionManager = SessionManager.getInstance(this);

        // Check if user is in appropriate space
        if(!sessionManager.isLoggedIn() || !sessionManager.isGuest()){
            redirectToLogin();
            return;
        }

        // Initialise Database
        RestaurantDatabase db = RestaurantDatabase.getInstance(this);
        menuDao = db.menuDao();

        // Initialise RecyclerView
        recyclerView = findViewById(R.id.guest_menu_recyclerview);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Initialise data and adapter
        MenuList = new ArrayList<>();
        addTestData();
         loadData();
        guestmadapter = new GuestMenuItemAdapter(this, MenuList, (OnItemClickListener <MenuListItem>) item -> {
            item_title = item.menu_title;
            Toast.makeText(this, "Clicked: " + item.menu_title, Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(getApplicationContext(), GViewMenuItemActivity.class);
            intent.putExtra("title", item_title);
            startActivity(intent);

        });
        recyclerView.setAdapter(guestmadapter);



    }

    @Override
    protected void onStart(){
        super.onStart();

        back_bttn = findViewById(R.id.back_bttn_guest_menu);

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

    private void addTestData() {
        new Thread(() ->{
            if (menuDao.getAllMenuItems().isEmpty()) {
                MenuItem test_item1 = new MenuItem(
                        "Lasagna",
                        R.drawable.menu_book_2_29dp_000000_fill0_wght400_grad0_opsz24,
                        8.99,
                        "This delicious lasagna is half off on Wednesdays!");

                menuDao.insert(test_item1);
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
                List<MenuListItem> displayList = new ArrayList<>();
                for(MenuItem item: menuitems) {
                   displayList.add(new MenuListItem(
                           item.getItem_image(),
                      item.getItem_title(),
                      "$" + item.getItem_price()
                   ));
                }
                runOnUiThread(() -> {
                    MenuList.clear();
                    MenuList.addAll(displayList);
                    guestmadapter.notifyDataSetChanged();  // Update display
                });
            }).start();
    }

    void redirectToLogin(){

        Intent redirintent = new Intent(this, SignInActivity.class);
        startActivity(redirintent);
        finish();

    }

}
