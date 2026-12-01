package com.pluralsight;

public class Drink {
    private Size size;
    private String flavor;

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
}
