package com.example.comp2000_cw2;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class StaffViewMenuItemActivity extends AppCompatActivity {

    private MenuDao menuDao;

    TextView titleView;

    TextView priceView;

    TextView descView;

    Button edit_bttn;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.view_menu_staff_activity);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.view_menu_staff), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //Initalising Views
        titleView = findViewById(R.id.view_menu_title_staff);
        priceView = findViewById(R.id.view_menu_staff_price);
        descView = findViewById(R.id.view_menu_staff_desc_placeholder);
        edit_bttn = findViewById(R.id.view_menu_staff_edit_bttn);

        // Declare intents
        Intent editintent = new Intent(this, EditMenuItemActivity.class);

        // Initialise database
        RestaurantDatabase db = RestaurantDatabase.getInstance(this);
        menuDao = db.menuDao();

        // Load individual menu item to screen
        LoadMenuItem();



        edit_bttn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String menu_title = titleView.getText().toString();
                editintent.putExtra("menu_item_title", menu_title);
                startActivity(editintent);
            }
        });
    }

    // Method to load menu_item

    void LoadMenuItem() {
        String item_text ="";

        Bundle extras = getIntent().getExtras();
        Log.d("StaffMenuActivity", "Extras: " + extras);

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

        titleView.setText(item.getItem_title());
        priceView.setText(String.format("$%s", item.getItem_price()));
        descView.setText(item.getItem_description());

    }
}
