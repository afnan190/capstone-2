package com.pluralsight;

// anything you can buy
public interface OrderItem {

    // how much it costs
    double getPrice();

    // text for the screen
    String getDescription();
}