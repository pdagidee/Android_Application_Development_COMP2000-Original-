package com.example.comp2000_cw2;

import android.content.Intent;
import android.os.Bundle;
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

public class AddMenuItemActivity extends AppCompatActivity {

    Button back_bttn;
    Button save_bttn;
    Button cancel_bttn;
    Button choose_image;

    MenuDao menuDao;

    EditText menutitle;
    EditText price;
    EditText desc;

    ImageView menu_img;

    boolean image_changed = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_menu_item); // Changed to match XML
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.add_menu), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialise the Views - mapped to XML IDs
        back_bttn = findViewById(R.id.button);
        save_bttn = findViewById(R.id.save_button_add_menu);
        cancel_bttn = findViewById(R.id.button8);
        choose_image = findViewById(R.id.choose_image);

        menutitle = findViewById(R.id.addmenu_title_input);
        price = findViewById(R.id.add_menu_price_input);
        desc = findViewById(R.id.editTextTextMultiLine);
        menu_img = findViewById(R.id.imageView7);

        // Initialise the sessionManager
        SessionManager sessionManager = SessionManager.getInstance(this);

        // Check if the user is the appropriate role
        if(!sessionManager.isLoggedIn() || !sessionManager.isStaff()){
            redirectToLogin();
        }

        // Initialise restaurant database
        RestaurantDatabase db = RestaurantDatabase.getInstance(this);
        menuDao = db.menuDao();

        // Declare intents
        Intent saveintent = new Intent(this, StaffMenuActivity.class);
        Intent cancelintent = new Intent(this, StaffMenuActivity.class);
        Intent backintent = new Intent(this, StaffMenuActivity.class);

        save_bttn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addMenuItem();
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

        choose_image.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                menu_img.setImageResource(R.drawable.pasta);
                image_changed = true;
            }
        });
    }

    // Method to redirect back to login
    void redirectToLogin(){
        Intent redirintent = new Intent(this, SignInActivity.class);
        startActivity(redirintent);
        finish();
    }

    // Method to add new menu item
    void addMenuItem() {

        int menu_image = 0;

        if (image_changed) {
            menu_image = R.drawable.pasta;
        } else {
            menu_image = R.drawable.menu_book_2_29dp_000000_fill0_wght400_grad0_opsz24;
        }

        String newmenutitle = menutitle.getText().toString();
        String newprice = price.getText().toString();
        String newdesc = desc.getText().toString();

        if (newmenutitle.isEmpty() || newprice.isEmpty() || newdesc.isEmpty()) {
            Toast.makeText(this, "Please enter all fields", Toast.LENGTH_SHORT).show();
            return;
        } else {
            double new_price = Double.parseDouble(newprice);

            // Create new MenuItem
            MenuItem newMenuItem = new MenuItem(newmenutitle, menu_image, new_price, newdesc);

            new Thread(() -> {
                menuDao.insert(newMenuItem);
                runOnUiThread(() -> {
                    Toast.makeText(this, "Menu item added successfully", Toast.LENGTH_SHORT).show();
                });
            }).start();
        }
    }




}
