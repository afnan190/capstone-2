package com.pluralsight;

public class Drink implements OrderItem {
    private Size size;
    private String flavor;

    // make a new drink
    public Drink(Size size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    public Size getSize() {
        return size;
    }

    public String getFlavor() {
        return flavor;
    }

    // price based on size
    @Override
    public double getPrice() {
        if (this.size == Size.SMALL)
            return 2.00;
        else if (this.size == Size.MEDIUM)
            return 2.50;

        // only large is left
        return 3.00;
    }

    // drink text for screen
    @Override
    public String getDescription() {
        return "Drink: " + size + " " + flavor;
    }
}