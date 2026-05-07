package com.college.ecomapp;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.college.ecomapp.data.SessionManager;
import com.college.ecomapp.data.StoreRepository;
import com.college.ecomapp.model.Order;

import java.util.ArrayList;
import java.util.List;

public class MyOrdersActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_orders);

        TextView emptyText = findViewById(R.id.textNoOrders);
        ListView listOrders = findViewById(R.id.listMyOrders);

        List<Order> orders = StoreRepository.getOrdersByPhone(SessionManager.getPhone());
        List<String> lines = new ArrayList<>();
        for (Order order : orders) {
            lines.add("#" + order.getId() + " | " + order.getStatus() + " | BDT " + order.getTotal());
        }

        if (lines.isEmpty()) {
            emptyText.setText("No orders yet.");
        }

        listOrders.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, lines));
    }
}

