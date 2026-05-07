package com.college.ecomapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.college.ecomapp.data.StoreRepository;
import com.college.ecomapp.model.Product;

public class ProductDetailActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        int productId = getIntent().getIntExtra("productId", -1);
        Product product = StoreRepository.getProductById(productId);

        if (product == null) {
            Toast.makeText(this, "Product not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        TextView name = findViewById(R.id.textProductName);
        TextView category = findViewById(R.id.textProductCategory);
        TextView price = findViewById(R.id.textProductPrice);
        TextView description = findViewById(R.id.textProductDescription);
        TextView emoji = findViewById(R.id.textProductEmoji);
        Button addToCart = findViewById(R.id.btnAddToCart);

        name.setText(product.getName());
        category.setText(product.getCategory().toUpperCase());
        price.setText(String.format("৳ %.2f", product.getPrice()));
        description.setText(product.getDescription());
        
        String emojiChar = product.getCategory().equalsIgnoreCase("food") ? "🍔" : "👕";
        emoji.setText(emojiChar);

        addToCart.setOnClickListener(v -> {
            StoreRepository.addToCart(product);
            Toast.makeText(this, "Added to cart: " + product.getName(), Toast.LENGTH_SHORT).show();
        });
    }
}
