package com.captainrex.groceryapp;

import java.io.Serializable;

public class GroceryItem implements Serializable {
    private String name;
    private int imageResId;
    private double pricePerKg;
    private double quantity;

    public GroceryItem(String name, int imageResId, double pricePerKg) {
        this.name = name;
        this.imageResId = imageResId;
        this.pricePerKg = pricePerKg;
        this.quantity = 0;
    }

    public String getName() {
        return name;
    }

    public int getImageResId() {
        return imageResId;
    }

    public double getPricePerKg() {
        return pricePerKg;
    }

    public double getQuantity() {
        return quantity;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }
}