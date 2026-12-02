package com.pluralsight;

import java.util.ArrayList;

public class Order {
    private ArrayList<Sandwich> sandwiches = new ArrayList<>();
    private ArrayList<Drink> drinks = new ArrayList<>();
    private ArrayList<Chip> chips = new ArrayList<>();

    // put sandwich in order
    public void addSandwich(Sandwich sandwich) {
        this.sandwiches.add(sandwich);
    }

    // put drink in order
    public void addDrink(Drink drink) {
        this.drinks.add(drink);
    }

    // put chips in order
    public void addChip(Chip chip) {
        this.chips.add(chip);
    }

    // add up everything
    public double getTotal() {
        double total = 0;

        // loop each sandwich
        for (Sandwich s : this.sandwiches) {
            total += s.getPrice();
        }

        // loop each drink
        for (Drink d : this.drinks) {
            total += d.getPrice();
        }

        // loop each bag
        for (Chip c : this.chips) {
            total += c.getPrice();
        }

        return total;
    }
}