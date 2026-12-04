package com.pluralsight;

import java.util.Scanner;

public class UserInterface {
    private Scanner scanner = new Scanner(System.in);
    private Order order;

    // home screen loop
    public void display() {
        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("=== HOME ===");
            System.out.println("1) New Order");
            System.out.println("0) Exit");
            System.out.print("Choose: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> {
                    // start a fresh order
                    order = new Order();
                    orderScreen();
                }
                case "0" -> {
                    System.out.println("Goodbye!");
                    running = false;
                }
                default -> System.out.println("Please pick 1 or 0.");
            }
        }
    }

    // order screen loop
    private void orderScreen() {
        boolean ordering = true;

        while (ordering) {
            System.out.println();
            System.out.println("=== ORDER ===");

            // show items, newest last
            if (order.getItems().size() == 0) {
                System.out.println("(nothing yet)");
            } else {
                for (OrderItem item : order.getItems()) {
                    System.out.println(item.getDescription());
                }
            }

            System.out.println();
            System.out.println("1) Add Sandwich");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Chips");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");
            System.out.print("Choose: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> System.out.println("Add Sandwich coming soon.");
                case "2" -> addDrink();
                case "3" -> addChips();
                case "4" -> {
                    // need at least one item
                    if (!order.isValid()) {
                        System.out.println("Add a sandwich, drink or chips first.");
                    } else {
                        System.out.println("Checkout coming soon.");
                    }
                }
                case "0" -> {
                    // throw the order away
                    order = null;
                    System.out.println("Order cancelled.");
                    ordering = false;
                }
                default -> System.out.println("Please pick 0 to 4.");
            }
        }
    }

    // drink size and flavor
    private void addDrink() {
        System.out.println();
        System.out.println("=== ADD DRINK ===");
        System.out.println("Drink size:");
        System.out.println("1) Small");
        System.out.println("2) Medium");
        System.out.println("3) Large");
        System.out.print("Choose: ");
        String sizeChoice = scanner.nextLine().trim();

        Size size;
        switch (sizeChoice) {
            case "1" -> size = Size.SMALL;
            case "2" -> size = Size.MEDIUM;
            case "3" -> size = Size.LARGE;
            default -> {
                System.out.println("Not a size, drink not added.");
                return;
            }
        }

        System.out.println("Drink flavor:");
        System.out.println("1) Lemonade");
        System.out.println("2) Iced Tea");
        System.out.println("3) Cola");
        System.out.println("4) Water");
        System.out.print("Choose: ");
        String flavorChoice = scanner.nextLine().trim();

        String flavor;
        switch (flavorChoice) {
            case "1" -> flavor = "Lemonade";
            case "2" -> flavor = "Iced Tea";
            case "3" -> flavor = "Cola";
            case "4" -> flavor = "Water";
            default -> {
                System.out.println("Not a flavor, drink not added.");
                return;
            }
        }

        // make it, add it
        Drink drink = new Drink(size, flavor);
        order.addItem(drink);
        System.out.println("Added: " + drink.getDescription());
    }

    // pick a chip type
    private void addChips() {
        System.out.println();
        System.out.println("=== ADD CHIPS ===");
        System.out.println("Chip type:");
        System.out.println("1) Classic");
        System.out.println("2) BBQ");
        System.out.println("3) Salt and Vinegar");
        System.out.println("4) Sour Cream and Onion");
        System.out.print("Choose: ");
        String chipChoice = scanner.nextLine().trim();

        String type;
        switch (chipChoice) {
            case "1" -> type = "Classic";
            case "2" -> type = "BBQ";
            case "3" -> type = "Salt and Vinegar";
            case "4" -> type = "Sour Cream and Onion";
            default -> {
                System.out.println("Not a chip type, chips not added.");
                return;
            }
        }

        // make it, add it
        Chip chip = new Chip(type);
        order.addItem(chip);
        System.out.println("Added: " + chip.getDescription());
    }
}