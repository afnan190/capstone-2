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
            System.out.println("=================================");
            System.out.println("   SIDE QUEST SUBS  -  NYC");
            System.out.println("   Every lunch is a side quest.");
            System.out.println("=================================");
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
                    System.out.println("Logging off. See you next quest!");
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
                case "1" -> addSandwich();
                case "2" -> addDrink();
                case "3" -> addChips();
                case "4" -> {
                    // need at least one item
                    if (!order.isValid()) {
                        System.out.println("Add a sandwich, drink or chips first.");
                    } else {
                        boolean done = checkout();
                        if (done) {
                            ordering = false;
                        }
                    }
                }
                case "0" -> {
                    // throw the order away
                    order = null;
                    System.out.println("Quest abandoned. Order cancelled.");
                    ordering = false;
                }
                default -> System.out.println("Please pick 0 to 4.");
            }
        }
    }

    // build one sandwich
    private void addSandwich() {
        System.out.println();
        System.out.println("=== ADD SANDWICH ===");

        // pick the bread
        System.out.println("Select your bread:");
        System.out.println("1) White");
        System.out.println("2) Wheat");
        System.out.println("3) Rye");
        System.out.println("4) Wrap");
        System.out.print("Choose: ");
        String breadChoice = scanner.nextLine().trim();

        BreadType breadType;
        switch (breadChoice) {
            case "1" -> breadType = BreadType.WHITE;
            case "2" -> breadType = BreadType.WHEAT;
            case "3" -> breadType = BreadType.RYE;
            case "4" -> breadType = BreadType.WRAP;
            default -> {
                System.out.println("Not a bread, sandwich not added.");
                return;
            }
        }

        // pick the size
        System.out.println("Sandwich size:");
        System.out.println("1) 4\" Side Quest");
        System.out.println("2) 8\" Main Quest");
        System.out.println("3) 12\" Final Boss");
        System.out.print("Choose: ");
        String sizeChoice = scanner.nextLine().trim();

        Size size;
        switch (sizeChoice) {
            case "1" -> size = Size.SMALL;
            case "2" -> size = Size.MEDIUM;
            case "3" -> size = Size.LARGE;
            default -> {
                System.out.println("Not a size, sandwich not added.");
                return;
            }
        }

        Sandwich sandwich = new Sandwich(size, breadType);

        // add meats until 0
        boolean addingMeat = true;
        while (addingMeat) {
            System.out.println("Meat (0 when done):");
            System.out.println("1) Steak");
            System.out.println("2) Ham");
            System.out.println("3) Salami");
            System.out.println("4) Roast Beef");
            System.out.println("5) Chicken");
            System.out.println("6) Bacon");
            System.out.println("0) Done");
            System.out.print("Choose: ");
            String meatChoice = scanner.nextLine().trim();

            MeatType meatType = null;
            switch (meatChoice) {
                case "1" -> meatType = MeatType.STEAK;
                case "2" -> meatType = MeatType.HAM;
                case "3" -> meatType = MeatType.SALAMI;
                case "4" -> meatType = MeatType.ROAST_BEEF;
                case "5" -> meatType = MeatType.CHICKEN;
                case "6" -> meatType = MeatType.BACON;
                case "0" -> addingMeat = false;
                default -> System.out.println("Please pick 0 to 6.");
            }

            // a meat was picked
            if (meatType != null) {
                System.out.print("Extra " + meatType + "? (y/n): ");
                String extraAnswer = scanner.nextLine().trim();
                boolean extra = extraAnswer.equalsIgnoreCase("y");
                sandwich.addMeat(new Meat(meatType, extra));
            }
        }

        // add cheeses until 0
        boolean addingCheese = true;
        while (addingCheese) {
            System.out.println("Cheese (0 when done):");
            System.out.println("1) American");
            System.out.println("2) Provolone");
            System.out.println("3) Cheddar");
            System.out.println("4) Swiss");
            System.out.println("0) Done");
            System.out.print("Choose: ");
            String cheeseChoice = scanner.nextLine().trim();

            CheeseType cheeseType = null;
            switch (cheeseChoice) {
                case "1" -> cheeseType = CheeseType.AMERICAN;
                case "2" -> cheeseType = CheeseType.PROVOLONE;
                case "3" -> cheeseType = CheeseType.CHEDDAR;
                case "4" -> cheeseType = CheeseType.SWISS;
                case "0" -> addingCheese = false;
                default -> System.out.println("Please pick 0 to 4.");
            }

            // a cheese was picked
            if (cheeseType != null) {
                System.out.print("Extra " + cheeseType + "? (y/n): ");
                String extraAnswer = scanner.nextLine().trim();
                boolean extra = extraAnswer.equalsIgnoreCase("y");
                sandwich.addCheese(new Cheese(cheeseType, extra));
            }
        }

        // add toppings until 0
        boolean addingTopping = true;
        while (addingTopping) {
            System.out.println("Other toppings (0 when done):");
            System.out.println("1) Lettuce");
            System.out.println("2) Peppers");
            System.out.println("3) Onions");
            System.out.println("4) Tomatoes");
            System.out.println("5) Jalapenos");
            System.out.println("6) Cucumbers");
            System.out.println("7) Pickles");
            System.out.println("8) Guacamole");
            System.out.println("9) Mushrooms");
            System.out.println("0) Done");
            System.out.print("Choose: ");
            String toppingChoice = scanner.nextLine().trim();

            switch (toppingChoice) {
                case "1" -> sandwich.addRegularTopping(RegularTopping.LETTUCE);
                case "2" -> sandwich.addRegularTopping(RegularTopping.PEPPERS);
                case "3" -> sandwich.addRegularTopping(RegularTopping.ONIONS);
                case "4" -> sandwich.addRegularTopping(RegularTopping.TOMATOES);
                case "5" -> sandwich.addRegularTopping(RegularTopping.JALAPENOS);
                case "6" -> sandwich.addRegularTopping(RegularTopping.CUCUMBERS);
                case "7" -> sandwich.addRegularTopping(RegularTopping.PICKLES);
                case "8" -> sandwich.addRegularTopping(RegularTopping.GUACAMOLE);
                case "9" -> sandwich.addRegularTopping(RegularTopping.MUSHROOMS);
                case "0" -> addingTopping = false;
                default -> System.out.println("Please pick 0 to 9.");
            }
        }

        // add sauces until 0
        boolean addingSauce = true;
        while (addingSauce) {
            System.out.println("Select sauces (0 when done):");
            System.out.println("1) Mayo");
            System.out.println("2) Mustard");
            System.out.println("3) Ketchup");
            System.out.println("4) Italian");
            System.out.println("5) Thousand Island");
            System.out.println("6) Vinaigrette");
            System.out.println("0) Done");
            System.out.print("Choose: ");
            String sauceChoice = scanner.nextLine().trim();

            switch (sauceChoice) {
                case "1" -> sandwich.addSauce(Sauce.MAYO);
                case "2" -> sandwich.addSauce(Sauce.MUSTARD);
                case "3" -> sandwich.addSauce(Sauce.KETCHUP);
                case "4" -> sandwich.addSauce(Sauce.ITALIAN);
                case "5" -> sandwich.addSauce(Sauce.THOUSAND_ISLAND);
                case "6" -> sandwich.addSauce(Sauce.VINAIGRETTE);
                case "0" -> addingSauce = false;
                default -> System.out.println("Please pick 0 to 6.");
            }
        }

        // add sides until 0
        boolean addingSide = true;
        while (addingSide) {
            System.out.println("Sides (0 when done):");
            System.out.println("1) Au Jus");
            System.out.println("2) Sauce");
            System.out.println("0) Done");
            System.out.print("Choose: ");
            String sideChoice = scanner.nextLine().trim();

            switch (sideChoice) {
                case "1" -> sandwich.addSide(Side.AU_JUS);
                case "2" -> sandwich.addSide(Side.SAUCE);
                case "0" -> addingSide = false;
                default -> System.out.println("Please pick 0 to 2.");
            }
        }

        // toasted or not
        System.out.print("Power-up: would you like it toasted? (y/n): ");
        String toastAnswer = scanner.nextLine().trim();
        sandwich.setToasted(toastAnswer.equalsIgnoreCase("y"));

        // put it in the order
        order.addItem(sandwich);
        System.out.println("Added: " + sandwich.getDescription());
    }

    // show order, confirm or cancel
    private boolean checkout() {
        System.out.println();
        System.out.println("=== CHECKOUT ===");
        System.out.println(order.getOrderDetails());
        System.out.println();
        System.out.println("1) Confirm");
        System.out.println("0) Cancel");
        System.out.print("Choose: ");
        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1" -> {
                // save the receipt file
                ReceiptWriter receiptWriter = new ReceiptWriter();
                receiptWriter.saveReceipt(order);
                System.out.println("QUEST COMPLETE. Enjoy your food!");
                order = null;
                return true;
            }
            case "0" -> {
                System.out.println("Order cancelled.");
                order = null;
                return true;
            }
            default -> {
                System.out.println("Please pick 1 or 0.");
                return false;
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
        System.out.println("1) Egg Cream");
        System.out.println("2) Bodega Iced Tea");
        System.out.println("3) Dirty Soda");
        System.out.println("4) Matcha Lemonade");
        System.out.print("Choose: ");
        String flavorChoice = scanner.nextLine().trim();

        String flavor;
        switch (flavorChoice) {
            case "1" -> flavor = "Egg Cream";
            case "2" -> flavor = "Bodega Iced Tea";
            case "3" -> flavor = "Dirty Soda";
            case "4" -> flavor = "Matcha Lemonade";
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
        System.out.println("1) Hot Honey");
        System.out.println("2) Everything Bagel");
        System.out.println("3) Dill Pickle");
        System.out.println("4) Salt and Vinegar");
        System.out.print("Choose: ");
        String chipChoice = scanner.nextLine().trim();

        String type;
        switch (chipChoice) {
            case "1" -> type = "Hot Honey";
            case "2" -> type = "Everything Bagel";
            case "3" -> type = "Dill Pickle";
            case "4" -> type = "Salt and Vinegar";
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