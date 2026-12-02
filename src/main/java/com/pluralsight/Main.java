package com.pluralsight;

public class Main {
    public static void main(String[] args) {

        Order order = new Order();

        // test a medium drink
        Drink m = new Drink(Size.MEDIUM, "Lemonade");
        order.addDrink(m);
        System.out.println(m.getPrice());

        // test a large drink
        Drink l = new Drink(Size.LARGE, "Coke Zero");
        order.addDrink(l);
        System.out.println(l.getPrice());

        // test a bag of chips
        Chip chip = new Chip("BBQ");
        order.addChip(chip);
        System.out.println(chip.getPrice());

        // test a medium sandwich
        Sandwich sandwich = new Sandwich(Size.MEDIUM, BreadType.WHITE);
        order.addSandwich(sandwich);
        System.out.println(sandwich.getPrice());

        // whole order total
        System.out.println("Total: " + order.getTotal());
    }
}