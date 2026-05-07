package com.college.ecomapp.model;

import java.util.ArrayList;
import java.util.List;

public class Order {
    public static final String STATUS_PENDING = "Pending";
    public static final String STATUS_PROCESSING = "Processing";
    public static final String STATUS_DELIVERED = "Delivered";

    private final int id;
    private final String customerName;
    private final String phone;
    private final String address;
    private final List<CartItem> items;
    private final double total;
    private final String paymentMethod;
    private final String bkashScreenshotUri;
    private String status;

    public Order(
            int id,
            String customerName,
            String phone,
            String address,
            List<CartItem> items,
            double total,
            String paymentMethod,
            String bkashScreenshotUri
    ) {
        this.id = id;
        this.customerName = customerName;
        this.phone = phone;
        this.address = address;
        this.items = new ArrayList<>(items);
        this.total = total;
        this.paymentMethod = paymentMethod;
        this.bkashScreenshotUri = bkashScreenshotUri;
        this.status = STATUS_PENDING;
    }

    public int getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    public List<CartItem> getItems() {
        return items;
    }

    public double getTotal() {
        return total;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public String getBkashScreenshotUri() {
        return bkashScreenshotUri;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void cycleStatus() {
        if (STATUS_PENDING.equals(status)) {
            status = STATUS_PROCESSING;
        } else if (STATUS_PROCESSING.equals(status)) {
            status = STATUS_DELIVERED;
        } else {
            status = STATUS_PENDING;
        }
    }

    @Override
    public String toString() {
        return "#" + id + " | " + customerName + " | " + status + " | BDT " + total;
    }
}

