package com.college.ecomapp;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.college.ecomapp.data.StoreRepository;
import com.college.ecomapp.model.Order;

import java.util.ArrayList;
import java.util.List;

public class AdminActivity extends AppCompatActivity {
    private final List<String> orderLines = new ArrayList<>();
    private final List<Order> orderObjects = new ArrayList<>();
    private ArrayAdapter<String> orderAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        EditText nameInput = findViewById(R.id.editProductName);
        EditText priceInput = findViewById(R.id.editProductPrice);
        EditText descriptionInput = findViewById(R.id.editProductDescription);
        Spinner categorySpinner = findViewById(R.id.spinnerCategory);
        Button addBtn = findViewById(R.id.btnAddProduct);
        ListView listOrders = findViewById(R.id.listAdminOrders);

        ArrayAdapter<String> categoryAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                new String[]{"food", "clothing"}
        );
        categorySpinner.setAdapter(categoryAdapter);

        orderAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, orderLines);
        listOrders.setAdapter(orderAdapter);

        addBtn.setOnClickListener(v -> {
            String name = nameInput.getText().toString().trim();
            String priceText = priceInput.getText().toString().trim();
            String description = descriptionInput.getText().toString().trim();
            String category = categorySpinner.getSelectedItem().toString();

            if (name.isEmpty() || priceText.isEmpty() || description.isEmpty()) {
                Toast.makeText(this, "Please fill all product fields", Toast.LENGTH_SHORT).show();
                return;
            }

            double price;
            try {
                price = Double.parseDouble(priceText);
            } catch (NumberFormatException ex) {
                Toast.makeText(this, "Price must be a number", Toast.LENGTH_SHORT).show();
                return;
            }

            StoreRepository.addProduct(name, category, price, description);
            Toast.makeText(this, "Product added", Toast.LENGTH_SHORT).show();
            nameInput.setText("");
            priceInput.setText("");
            descriptionInput.setText("");
        });

        listOrders.setOnItemClickListener((parent, view, position, id) -> {
            Order selected = orderObjects.get(position);
            selected.cycleStatus();
            refreshOrders();
            Toast.makeText(this, "Order #" + selected.getId() + " -> " + selected.getStatus(), Toast.LENGTH_SHORT).show();
        });

        refreshOrders();
    }

    private void refreshOrders() {
        orderLines.clear();
        orderObjects.clear();
        orderObjects.addAll(StoreRepository.getOrders());

        for (Order order : orderObjects) {
            orderLines.add("#" + order.getId() + " | " + order.getCustomerName() + " | " + order.getStatus() + " | BDT " + order.getTotal());
        }

        if (orderLines.isEmpty()) {
            orderLines.add("No orders yet");
        }

        orderAdapter.notifyDataSetChanged();
    }
}

