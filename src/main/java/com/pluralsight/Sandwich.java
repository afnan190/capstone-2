package com.pluralsight;

public class Sandwich {

    private Size size;

    // make a new sandwich
    public Sandwich(Size size) {
        this.size = size;
    }

    public Size getSize() {
        return size;
    }

    // price based on size
    public double getPrice() {
        double total = 0;

        // base price by size
        if (this.size == Size.SMALL) {
            total = 5.50;
        } else if (this.size == Size.MEDIUM) {
            total = 7;
        } else if (this.size == Size.LARGE) {
            total = 8.5;
        }

        return total;
    }
}