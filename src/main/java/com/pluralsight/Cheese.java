package com.pluralsight;

public class Cheese {
    private CheeseType cheeseType;
    private boolean extra;

    // make a new cheese
    public Cheese(CheeseType cheeseType, boolean extra) {
        this.cheeseType = cheeseType;
        this.extra = extra;
    }

    public CheeseType getCheeseType() {
        return cheeseType;
    }

    // true if extra portion
    public boolean isExtra() {
        return extra;
    }

    // price for this size
    public double getPrice(Size size) {
        double total = 0;
        switch (size) {
            case SMALL -> {
                total += .75;
                if (this.extra) {
                    total += .30;
                }
            }
            case MEDIUM -> {
                total += 1.50;
                if (this.extra) {
                    total += .60;
                }
            }
            case LARGE -> {
                total += 2.25;
                if (this.extra) {
                    total += .90;
                }
            }
        }
        return total;
    }
}