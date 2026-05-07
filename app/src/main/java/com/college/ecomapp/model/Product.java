package com.college.ecomapp.model;

public class Product {
    private final int id;
    private final String name;
    private final String category;
    private final double price;
    private final String description;
    private final String imageUri;

    public Product(int id, String name, String category, double price, String description, String imageUri) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.description = description;
        this.imageUri = imageUri;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public String getDescription() {
        return description;
    }

    public String getImageUri() {
        return imageUri;
    }

    @Override
    public String toString() {
        return name + " - BDT " + price;
    }
}
