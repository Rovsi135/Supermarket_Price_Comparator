package com.mycompany.irr00_group_project.Model;
//package model;

import java.util.Map;

/**
 * Represents a grocery item which contains the name, quantity , and price.
 */
public class Item {

    private String name;
    private int quantity;
    private double priceAH;
    private double priceJumbo;
    private double pricePLUS;
    private Map<StoreType, Double> priceMap;

    /* Internal constructor used to create Item instances from CSV data. */
    public Item(String name, double priceAH, double priceJumbo, double pricePLUS) {
        this.name = name;
        this.priceAH = priceAH;
        this.priceJumbo = priceJumbo;
        this.pricePLUS = pricePLUS;
    }

    public Item(String name, Map<StoreType, Double> priceMap){
        this.name = name;
        this.priceMap = priceMap;
    }

    public Map<StoreType, Double> getPriceMap(){
        return this.priceMap;
    }

    public String getName() {
        return this.name;
    }

    public int getQuantity() {
        return this.quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;

    }

    public double getPriceAH() {
        return this.priceAH;
    }

    public double getPriceJumbo() {
        return this.priceJumbo;
    }

    public double getPricePLUS() {
        return this.pricePLUS;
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
