package com.college.ecomapp.data;

import com.college.ecomapp.model.CartItem;
import com.college.ecomapp.model.Order;
import com.college.ecomapp.model.Product;

import java.util.ArrayList;
import java.util.List;

public class StoreRepository {
    private static final List<Product> products = new ArrayList<>();
    private static final List<CartItem> cart = new ArrayList<>();
    private static final List<Order> orders = new ArrayList<>();
    private static int nextProductId = 1;
    private static int nextOrderId = 1;

    static {
        seedProducts();
    }

    private StoreRepository() {
    }

    private static void seedProducts() {
        addProduct("Chicken Burger", "food", 180, "Fresh burger with sauce and veggies", null);
        addProduct("Beef Pizza", "food", 450, "Medium size pizza with extra cheese", null);
        addProduct("Pasta Bastard", "food", 250, "Spicy Italian style pasta", null);
        addProduct("Coke 500ml", "food", 40, "Chilled soft drink", null);
        addProduct("T-Shirt", "clothing", 350, "100% cotton premium t-shirt", null);
        addProduct("Jeans Pant", "clothing", 900, "Comfort fit blue denim jeans", null);
        addProduct("Panjabi", "clothing", 1200, "Traditional cotton panjabi for men", null);
        addProduct("Saree", "clothing", 2500, "Silk saree with elegant design", null);
    }

    public static List<Product> getProductsByCategory(String category) {
        List<Product> filtered = new ArrayList<>();
        for (Product product : products) {
            if (product.getCategory().equalsIgnoreCase(category)) {
                filtered.add(product);
            }
        }
        return filtered;
    }

    public static List<Product> getAllProducts() {
        return new ArrayList<>(products);
    }

    public static Product getProductById(int id) {
        for (Product product : products) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null;
    }

    public static void addProduct(String name, String category, double price, String description, String imageUri) {
        products.add(new Product(nextProductId++, name, category.toLowerCase(), price, description, imageUri));
    }

    public static void addToCart(Product product) {
        for (CartItem item : cart) {
            if (item.getProduct().getId() == product.getId()) {
                item.increaseQuantity(1);
                return;
            }
        }
        cart.add(new CartItem(product, 1));
    }

    public static List<CartItem> getCart() {
        return cart;
    }

    public static double getCartTotal() {
        double total = 0;
        for (CartItem item : cart) {
            total += item.getLineTotal();
        }
        return total;
    }

    public static boolean hasCartItems() {
        return !cart.isEmpty();
    }

    public static Order placeOrder(String address, String paymentMethod, String screenshotUri) {
        Order order = new Order(
                nextOrderId++,
                SessionManager.getName(),
                SessionManager.getPhone(),
                address,
                cloneCartItems(),
                getCartTotal(),
                paymentMethod,
                screenshotUri
        );
        orders.add(order);
        cart.clear();
        return order;
    }

    private static List<CartItem> cloneCartItems() {
        List<CartItem> clone = new ArrayList<>();
        for (CartItem item : cart) {
            clone.add(new CartItem(item.getProduct(), item.getQuantity()));
        }
        return clone;
    }

    public static List<Order> getOrders() {
        return orders;
    }

    public static List<Order> getOrdersByPhone(String phone) {
        List<Order> userOrders = new ArrayList<>();
        for (Order order : orders) {
            if (order.getPhone().equals(phone)) {
                userOrders.add(order);
            }
        }
        return userOrders;
    }
}
