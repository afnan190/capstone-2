package com.pluralsight;

public class Chip implements OrderItem {
    private String type;

    // make a new bag
    public Chip(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    // chips are one price
    @Override
    public double getPrice() {
        return 1.50;
    }

    // chips text for screen
    @Override
    public String getDescription() {
        return "Chips: " + type;
    }
}