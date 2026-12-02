package com.pluralsight;

import java.util.ArrayList;

public class Sandwich {

    private Size size;
    private BreadType breadType;
    private ArrayList<RegularTopping> regularToppings = new ArrayList<>();

    // make a new sandwich
    public Sandwich(Size size, BreadType breadType) {
        this.size = size;
        this.breadType = breadType;
    }

    // put topping on sandwich
    public void addRegularTopping(RegularTopping regularTopping) {
        this.regularToppings.add(regularTopping);
    }

    public Size getSize() {
        return size;
    }

    public BreadType getBreadType() {
        return breadType;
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