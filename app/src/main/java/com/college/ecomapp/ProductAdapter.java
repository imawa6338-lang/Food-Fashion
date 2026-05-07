package com.college.ecomapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.college.ecomapp.data.StoreRepository;
import com.college.ecomapp.model.Product;

import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolder> {

    private final List<Product> products;
    private final OnProductClickListener listener;

    public interface OnProductClickListener {
        void onProductClick(Product product);
    }

    public ProductAdapter(List<Product> products, OnProductClickListener listener) {
        this.products = products;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_product, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Product product = products.get(position);
        holder.textName.setText(product.getName());
        holder.textPrice.setText(String.format("৳ %.2f", product.getPrice()));
        
        String emoji = product.getCategory().equalsIgnoreCase("food") ? "🍔" : "👕";
        holder.textEmoji.setText(emoji);

        holder.itemView.setOnClickListener(v -> listener.onProductClick(product));
        
        holder.btnAddToCart.setOnClickListener(v -> {
            StoreRepository.addToCart(product);
            Toast.makeText(v.getContext(), "Added to cart: " + product.getName(), Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return products.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView textName, textPrice, textEmoji;
        View btnAddToCart;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            textName = itemView.findViewById(R.id.textProductName);
            textPrice = itemView.findViewById(R.id.textProductPrice);
            textEmoji = itemView.findViewById(R.id.textProductEmoji);
            btnAddToCart = itemView.findViewById(R.id.btnAddToCart);
        }
    }
}
