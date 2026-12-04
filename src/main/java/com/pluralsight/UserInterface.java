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
            System.out.println("1) Add Sandwich");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Chips");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");
            System.out.print("Choose: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> System.out.println("Add Sandwich coming soon.");
                case "2" -> System.out.println("Add Drink coming soon.");
                case "3" -> System.out.println("Add Chips coming soon.");
                case "4" -> System.out.println("Checkout coming soon.");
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
}