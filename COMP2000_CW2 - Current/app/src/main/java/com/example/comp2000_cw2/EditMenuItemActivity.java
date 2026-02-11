package com.example.comp2000_cw2;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class EditMenuItemActivity extends AppCompatActivity {

    Button back_bttn;
    Button save_bttn;
    Button cancel_bttn;
    Button edit_image;

    MenuDao menuDao;

    EditText menutitle;
    EditText price;
    EditText desc;

    ImageView edit_img;

    private MenuItem currentMenuItem;

    boolean imaged_changed = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_edit_menu_item);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.edit_menu_item_pg), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialise the Views
        back_bttn=findViewById(R.id.edit_menu_back_bttn);
        save_bttn = findViewById(R.id.save_menu_changes);
        cancel_bttn = findViewById(R.id.cancel_menu_changes);
        edit_image = findViewById(R.id.change_image_bttn);

        menutitle = findViewById(R.id.editmenu_title_input);
        price = findViewById(R.id.price_tag_input);
        desc = findViewById(R.id.edit_description_input);
        edit_img = findViewById(R.id.edit_menu_food_icon);

        // Initialise the sessionManager
        SessionManager sessionManager = SessionManager.getInstance(this);

        // Check if the user is the appropriate role
        if(!sessionManager.isLoggedIn() || !sessionManager.isStaff()){
            redirectToLogin();
        }

        // Initialise restaurant database
        RestaurantDatabase db = RestaurantDatabase.getInstance(this);
        menuDao = db.menuDao();

        Intent get = getIntent();
        String current_menu_title = get.getStringExtra("menu_item_title");
        Log.d("EditStaffMenu", "Extras: " + current_menu_title);

        loadMenuItem(current_menu_title);

        // Declare intents
        Intent saveintent = new Intent(this, StaffMenuActivity.class);
        Intent cancelintent = new Intent(this, StaffMenuActivity.class);
        Intent backintent = new Intent(this, StaffMenuActivity.class);

        save_bttn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                editMenu();
                startActivity(saveintent);
            }
        });

        back_bttn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(backintent);
            }
        });

        cancel_bttn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(cancelintent);
            }
        });

        edit_image.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                edit_img.setImageResource(R.drawable.lasagna);
                imaged_changed = true;
            }
        });
    }

    // Method to redirect back to login
    void redirectToLogin(){
        Intent redirintent = new Intent(this, SignInActivity.class);
        startActivity(redirintent);
        finish();
    }

    // Get Menu Item from intent and database
    void loadMenuItem(String menu_title) {

        if (menu_title != null) {
            new Thread(() -> {
                currentMenuItem = menuDao.getMenuItemByTitle(menu_title);
                runOnUiThread(() -> {
                    menutitle.setText(currentMenuItem.getItem_title());
                    price.setText(String.valueOf(currentMenuItem.getItem_price()));
                    desc.setText(currentMenuItem.getItem_description());
                });
            }).start();
        }
    }

    // method to save menu changes
    void editMenu() {

        int correct_img = 0;

        if (imaged_changed) {
            correct_img = R.drawable.lasagna;
        } else {
             correct_img =  R.drawable.menu_book_2_29dp_000000_fill0_wght400_grad0_opsz24;
        }
        String newmenutitle = menutitle.getText().toString();
        String newprice = price.getText().toString();
        String newdesc = desc.getText().toString();


        if (newmenutitle.isEmpty()|| newprice.isEmpty()|| newdesc.isEmpty()) {
            Toast.makeText(this, "Please enter all fields", Toast.LENGTH_SHORT).show();
            return;} else {
            double new_price = Double.parseDouble(newprice);
            currentMenuItem.setItem_title(newmenutitle);
            currentMenuItem.setItem_image(correct_img);
            currentMenuItem.setItem_price(new_price);
            currentMenuItem.setItem_description(newdesc);
            new Thread(() -> {
                menuDao.update(currentMenuItem);
                runOnUiThread(() -> {
                    Toast.makeText(this, "Your edit was successfull", Toast.LENGTH_SHORT).show();
                });
            }).start();

        }

        }

        // method to get item by title from database
    void getItem (String current_title, MenuItem item) {

        new Thread( () -> {
           MenuItem temp = menuDao.getMenuItemByTitle(current_title);
            runOnUiThread(() -> {
                Log.d("Menu_Item", "The menu item is: " + current_title);
            });
        }).start();
    }
        }


