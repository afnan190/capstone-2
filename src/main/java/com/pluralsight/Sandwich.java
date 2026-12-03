package com.pluralsight;

import java.util.ArrayList;

public class Sandwich {

    private Size size;
    private BreadType breadType;
    private ArrayList<Meat> meats = new ArrayList<>();
    private ArrayList<RegularTopping> regularToppings = new ArrayList<>();

    // make a new sandwich
    public Sandwich(Size size, BreadType breadType) {
        this.size = size;
        this.breadType = breadType;
    }

    // add meat, no infinitie meat situation !
    public void addMeat(Meat meat) {
        for (Meat m : this.meats) {
            // same meat already on it
            if (m.getMeatType() == meat.getMeatType()) {
                System.err.println("You already added: " + meat.getMeatType());
                return;
            }
        }
        this.meats.add(meat);
    }

    // add topping, no repeats
    public void addRegularTopping(RegularTopping regularTopping) {
        // no infinite lettuce
        if (!this.regularToppings.contains(regularTopping)) {
            this.regularToppings.add(regularTopping);
        } else {
            System.err.println("You already added: " + regularTopping);
        }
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

        // each meat price we retrieve, loop goes through every meat and adds its price
        for (Meat m : this.meats) {
            total += m.getPrice(this.size);
        }

        return total;
    }
}