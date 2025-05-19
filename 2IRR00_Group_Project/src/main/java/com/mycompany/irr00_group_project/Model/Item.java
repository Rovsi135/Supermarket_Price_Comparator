package com.mycompany.irr00_group_project.Model;

//package model;

/**
 * Represents a grocery item which contains the name, quantity , and price.
 */
public class Item {

    private String name;
    private String quantity;
    private double price;

    /* Internal constructor used to create Item instances from CSV data.*/
    public Item(String name, String quantity, double price) {
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public String getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    /* Returns a formatted string representation of the item
     * Example output: Jumbo Ei (6 pieces) - 2.69 EUR
     */
    @Override
    public String toString() {
        return name + " (" + quantity + ") - " + String.format("%.2f", price) + " EUR";
    }
}
