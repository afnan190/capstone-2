package com.pluralsight;

import java.util.ArrayList;

public class Order {
    private ArrayList<OrderItem> items = new ArrayList<>();

    // put item in order
    public void addItem(OrderItem item) {
        this.items.add(item);
    }

    // all items, newest last
    public ArrayList<OrderItem> getItems() {
        return items;
    }

    // empty orders not allowed
    public boolean isValid() {
        return items.size() > 0;
    }

    // add up everything
    public double getTotal() {
        double total = 0;

        // one loop for all
        for (OrderItem item : this.items) {
            total += item.getPrice();
        }

        return total;
    }
}