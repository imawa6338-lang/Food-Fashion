package com.college.ecomapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.college.ecomapp.data.StoreRepository;
import com.college.ecomapp.model.Order;

public class CheckoutActivity extends AppCompatActivity {
    private String screenshotUri = "";

    private final ActivityResultLauncher<String> imagePicker =
            registerForActivityResult(new ActivityResultContracts.GetContent(), uri -> {
                if (uri != null) {
                    screenshotUri = uri.toString();
                    Toast.makeText(this, "Screenshot selected", Toast.LENGTH_SHORT).show();
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

        EditText addressInput = findViewById(R.id.editAddress);
        RadioButton cod = findViewById(R.id.radioCod);
        RadioButton bkash = findViewById(R.id.radioBkash);
        Button uploadBtn = findViewById(R.id.btnUploadScreenshot);
        Button placeOrderBtn = findViewById(R.id.btnPlaceOrder);

        uploadBtn.setOnClickListener(v -> imagePicker.launch("image/*"));

        placeOrderBtn.setOnClickListener(v -> {
            String address = addressInput.getText().toString().trim();
            if (address.isEmpty()) {
                Toast.makeText(this, "Please enter address", Toast.LENGTH_SHORT).show();
                return;
            }

            String method = cod.isChecked() ? "Cash on Delivery" : "bKash Screenshot";
            if (bkash.isChecked() && screenshotUri.isEmpty()) {
                Toast.makeText(this, "Please upload bKash screenshot", Toast.LENGTH_SHORT).show();
                return;
            }

            Order order = StoreRepository.placeOrder(address, method, screenshotUri);
            Intent intent = new Intent(this, OrderConfirmationActivity.class);
            intent.putExtra("orderId", order.getId());
            startActivity(intent);
            finish();
        });
    }
}

