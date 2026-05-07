package com.college.ecomapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.college.ecomapp.data.StoreRepository;
import com.college.ecomapp.model.CartItem;

import java.util.ArrayList;
import java.util.List;

public class CartActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        ListView cartList = findViewById(R.id.listCart);
        TextView totalText = findViewById(R.id.textTotal);
        Button checkoutBtn = findViewById(R.id.btnCheckout);

        List<String> lines = new ArrayList<>();
        for (CartItem item : StoreRepository.getCart()) {
            lines.add(item.getProduct().getName() + " x" + item.getQuantity() + " = BDT " + item.getLineTotal());
        }

        cartList.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, lines));
        totalText.setText("Total: BDT " + StoreRepository.getCartTotal());

        checkoutBtn.setOnClickListener(v -> {
            if (!StoreRepository.hasCartItems()) {
                Toast.makeText(this, "Cart is empty", Toast.LENGTH_SHORT).show();
                return;
            }
            startActivity(new Intent(this, CheckoutActivity.class));
        });
    }
}

