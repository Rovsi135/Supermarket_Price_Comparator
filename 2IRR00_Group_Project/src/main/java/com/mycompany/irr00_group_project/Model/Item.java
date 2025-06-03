package com.mycompany.irr00_group_project.Model;
//package model;

/**
 * Represents a grocery item which contains the name, quantity , and price.
 */
public class Item {

    private String name;
    private int quantity;
    private double priceAH;
    private double priceJumbo;
    private double pricePLUS;

    /* Internal constructor used to create Item instances from CSV data. */
    public Item(String name, double priceAH, double priceJumbo, double pricePLUS) {
        this.name = name;
        this.priceAH = priceAH;
        this.priceJumbo = priceJumbo;
        this.pricePLUS = pricePLUS;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;

    }

    public double getPriceAH() {
        return priceAH;
    }

    public double getPriceJumbo() {
        return priceJumbo;
    }

    public double getPricePLUS() {
        return pricePLUS;
    }

    /*
     * Returns a formatted string representation of the item
     * Example output: Eggs (2)
     */
    @Override
    public String toString() {
        return name + " (" + quantity + ") - " + String.format("%.2f", priceAH) + " EUR AH - "
                + String.format("%.2f", priceJumbo) + " EUR Jumbo - " + String.format("%.2f", pricePLUS) + " EUR Jumbo";
    }
}
