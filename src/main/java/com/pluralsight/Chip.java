package com.pluralsight;

public class Chip {
    private String type;

    // make a new bag
    public Chip(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    // chips are one price
    public double getPrice() {
        return 1.50;
    }
}
