package com.pluralsight;

import java.util.ArrayList;

public class Sandwich implements OrderItem {

    private Size size;
    private BreadType breadType;
    private boolean toasted;
    private ArrayList<Meat> meats = new ArrayList<>();
    private ArrayList<Cheese> cheeses = new ArrayList<>();
    private ArrayList<RegularTopping> regularToppings = new ArrayList<>();
    private ArrayList<Sauce> sauces = new ArrayList<>();
    private ArrayList<Side> sides = new ArrayList<>();

    // make a new sandwich
    public Sandwich(Size size, BreadType breadType) {
        this.size = size;
        this.breadType = breadType;
    }

    // add meat, no repeats
    public void addMeat(Meat meat) {
        for (Meat m : this.meats) {
            // same meat already on it
            if (m.getMeatType() == meat.getMeatType()) {
                System.out.println("You already added: " + meat.getMeatType());
                return;
            }
        }
        this.meats.add(meat);
    }

    // add cheese, no repeats
    public void addCheese(Cheese cheese) {
        for (Cheese ch : this.cheeses) {
            // same cheese already on it
            if (ch.getCheeseType() == cheese.getCheeseType()) {
                System.out.println("You already added: " + cheese.getCheeseType());
                return;
            }
        }
        this.cheeses.add(cheese);
    }

    // add topping, no repeats
    public void addRegularTopping(RegularTopping regularTopping) {
        // no infinite lettuce
        if (!this.regularToppings.contains(regularTopping)) {
            this.regularToppings.add(regularTopping);
        } else {
            System.out.println("You already added: " + regularTopping);
        }
    }

    // add sauce, no repeats
    public void addSauce(Sauce sauce) {
        if (!this.sauces.contains(sauce)) {
            this.sauces.add(sauce);
        } else {
            System.out.println("You already added: " + sauce);
        }
    }

    // add side, no repeats
    public void addSide(Side side) {
        if (!this.sides.contains(side)) {
            this.sides.add(side);
        } else {
            System.out.println("You already added: " + side);
        }
    }

    // toasted yes or no
    public void setToasted(boolean toasted) {
        this.toasted = toasted;
    }

    public Size getSize() {
        return size;
    }

    public BreadType getBreadType() {
        return breadType;
    }

    public boolean isToasted() {
        return toasted;
    }

    // price based on size
    @Override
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

        // each meat prices itself
        for (Meat m : this.meats) {
            total += m.getPrice(this.size);
        }

        // each cheese prices itself
        for (Cheese ch : this.cheeses) {
            total += ch.getPrice(this.size);
        }

        return total;
    }

    // sandwich text for screen
    @Override
    public String getDescription() {
        String text = "Sandwich: " + size + " " + breadType;
        if (toasted) {
            text += " (toasted)";
        }

        // list every meat
        for (Meat m : meats) {
            text += "\n   meat: " + m.getMeatType();
            if (m.isExtra()) {
                text += " (extra)";
            }
        }

        // list every cheese
        for (Cheese ch : cheeses) {
            text += "\n   cheese: " + ch.getCheeseType();
            if (ch.isExtra()) {
                text += " (extra)";
            }
        }

        // list the free stuff
        for (RegularTopping r : regularToppings) {
            text += "\n   topping: " + r;
        }
        for (Sauce sa : sauces) {
            text += "\n   sauce: " + sa;
        }
        for (Side si : sides) {
            text += "\n   side: " + si;
        }

        return text;
    }
}