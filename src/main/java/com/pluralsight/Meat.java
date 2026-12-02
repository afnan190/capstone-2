package com.pluralsight;

public class Meat {
    private MeatType meatType;
    private boolean extra;

    // make a new meat
    public Meat(MeatType meatType, boolean extra) {
        this.meatType = meatType;
        this.extra = extra;
    }

    public MeatType getMeatType() {
        return meatType;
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
                total += 1;
                if (this.extra) {
                    total += .5;
                }
            }
            case MEDIUM -> {
                total += 2;
                if (this.extra) {
                    total += 1;
                }
            }
            case LARGE -> {
                total += 3;
                if (this.extra) {
                    total += 1.5;
                }
            }
        }
        return total;
    }
}