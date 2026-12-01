package com.pluralsight;

public class Main {
    public static void main(String[] args) {

        // test a medium drink
        Drink m = new Drink(Size.MEDIUM, "Lemonade");
        System.out.println(m.getPrice());

        // test a large drink
        Drink l = new Drink(Size.LARGE, "Coke Zero");
        System.out.println(l.getPrice());
    }
}
