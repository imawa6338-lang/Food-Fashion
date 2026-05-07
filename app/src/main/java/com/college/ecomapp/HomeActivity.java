package com.college.ecomapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.college.ecomapp.data.SessionManager;

public class HomeActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        TextView welcome = findViewById(R.id.textWelcome);
        welcome.setText("Hello, " + SessionManager.getName());

        View foodBtn = findViewById(R.id.btnFood);
        View clothingBtn = findViewById(R.id.btnClothing);
        View cartBtn = findViewById(R.id.btnCart);
        View myOrdersBtn = findViewById(R.id.btnMyOrders);
        View adminBtn = findViewById(R.id.btnAdmin);

        foodBtn.setOnClickListener(v -> openCategory("food"));
        clothingBtn.setOnClickListener(v -> openCategory("clothing"));
        cartBtn.setOnClickListener(v -> startActivity(new Intent(this, CartActivity.class)));
        myOrdersBtn.setOnClickListener(v -> startActivity(new Intent(this, MyOrdersActivity.class)));
        adminBtn.setOnClickListener(v -> startActivity(new Intent(this, AdminActivity.class)));
    }

    private void openCategory(String category) {
        Intent intent = new Intent(this, ProductListActivity.class);
        intent.putExtra("category", category);
        startActivity(intent);
    }
}

