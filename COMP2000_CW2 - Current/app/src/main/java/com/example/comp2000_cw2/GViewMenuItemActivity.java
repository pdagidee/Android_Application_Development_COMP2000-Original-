package com.example.comp2000_cw2;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class GViewMenuItemActivity extends AppCompatActivity {

    private MenuDao menuDao;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_view_menu_item);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.view_menu_guest), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        //Initialise Session Manager
        SessionManager sessionManager = SessionManager.getInstance(this);

        if(!sessionManager.isLoggedIn() || !sessionManager.isGuest()) {
            Log.d("Permission Error", "User does not have permission to view this file");
            redirectToLogin();
        }
        // Initialise database
        RestaurantDatabase db = RestaurantDatabase.getInstance(this);
        menuDao = db.menuDao();

        // Load individual menu item to screen
        LoadMenuItem();
    }

    // Method to load menu_item

    void LoadMenuItem() {
        String item_text ="";

        Bundle extras = getIntent().getExtras();
        Log.d("GViewMenuItemActivity", "Extras: " + extras);

        if (extras != null){
            item_text = extras.getString("title");
            final String Item_text = item_text;
            Thread thread = new Thread(() -> {
                MenuItem menuitem = menuDao.getMenuItemByTitle(Item_text);
                Log.d("MenuItemID:", String.valueOf(menuitem.getItem_id()));
                runOnUiThread(() -> {
                    LoadDisplay(menuitem);
                });
            });
            thread.start();
        }
    }
    // Method to display correct information
    void LoadDisplay(MenuItem item) {
        TextView titleView = findViewById(R.id.view_menu_title);
        TextView priceView = findViewById(R.id.price_text_vmi);
        TextView descView = findViewById(R.id.desc_view_menu);

        titleView.setText(item.getItem_title());
        priceView.setText(String.format("$%s", item.getItem_price()));
        descView.setText(item.getItem_description());

    }

    void redirectToLogin(){

        Intent redirintent = new Intent(this, SignInActivity.class);
        startActivity(redirintent);
        finish();

    }
}