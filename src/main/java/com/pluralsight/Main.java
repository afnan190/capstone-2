package com.pluralsight;

public class Main {
    public static void main(String[] args) {

        Order order = new Order();

        // test a medium drink
        Drink m = new Drink(Size.MEDIUM, "Lemonade");
        order.addItem(m);
        System.out.println(m.getPrice());

        // test a large drink
        Drink l = new Drink(Size.LARGE, "Coke Zero");
        order.addItem(l);
        System.out.println(l.getPrice());

        // test a bag of chips
        Chip chip = new Chip("BBQ");
        order.addItem(chip);
        System.out.println(chip.getPrice());

        // test a medium sandwich
        Sandwich sandwich = new Sandwich(Size.MEDIUM, BreadType.WHITE);
        order.addItem(sandwich);
        System.out.println(sandwich.getPrice());

        // whole order total
        System.out.println("Total: " + order.getTotal());

        // no infinite lettuce
        sandwich.addRegularTopping(RegularTopping.LETTUCE);
        sandwich.addRegularTopping(RegularTopping.LETTUCE);
        sandwich.addRegularTopping(RegularTopping.ONIONS);

        // instructor's 8" price table
        Sandwich plain = new Sandwich(Size.MEDIUM, BreadType.WHITE);
        System.out.println("No meat: " + plain.getPrice());

        Sandwich ham = new Sandwich(Size.MEDIUM, BreadType.WHITE);
        ham.addMeat(new Meat(MeatType.HAM, false));
        System.out.println("Ham: " + ham.getPrice());

        Sandwich extraHam = new Sandwich(Size.MEDIUM, BreadType.WHITE);
        extraHam.addMeat(new Meat(MeatType.HAM, true));
        System.out.println("Ham with extra ham: " + extraHam.getPrice());

        Sandwich hamBacon = new Sandwich(Size.MEDIUM, BreadType.WHITE);
        hamBacon.addMeat(new Meat(MeatType.HAM, false));
        hamBacon.addMeat(new Meat(MeatType.BACON, false));
        System.out.println("Ham and bacon: " + hamBacon.getPrice());

        // extra steak + salami
        Sandwich steak = new Sandwich(Size.MEDIUM, BreadType.WHEAT);
        steak.addMeat(new Meat(MeatType.STEAK, true));
        steak.addMeat(new Meat(MeatType.SALAMI, false));
        System.out.println("Extra steak and salami: " + steak.getPrice());

        // no infinite bacon (steak twice)
        steak.addMeat(new Meat(MeatType.STEAK, false));

        // add a cheese
        steak.addCheese(new Cheese(CheeseType.SWISS, false));
        System.out.println("With swiss: " + steak.getPrice());

        // add a sauce
        steak.addSauce(Sauce.MAYO);

        // add a side
        steak.addSide(Side.AU_JUS);

        // toast it
        steak.setToasted(true);
        System.out.println("Toasted? " + steak.isToasted());

        // print the whole order
        order.addItem(steak);
        System.out.println("--- ORDER ---");
        for (OrderItem item : order.getItems()) {
            System.out.println(item.getDescription());
        }
        System.out.println("Total: " + order.getTotal());
    }
}