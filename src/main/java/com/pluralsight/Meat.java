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
}