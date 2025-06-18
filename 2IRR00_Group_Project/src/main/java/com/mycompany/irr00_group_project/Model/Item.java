package com.mycompany.irr00_group_project.Model;

import java.util.Map;
import java.util.Set;

/**
 * Represents a grocery item with a name, prices per store, and quantity.
 */
public class Item {

    private final String name;
    private int quantity;
    private final Map<StoreType, Double> priceMap;

    /**
     * Creates a new Item with the given name and store prices.
     *
     * @param name the item's name
     * @param priceMap map of stores and their prices for this item
     */
    public Item(String name, Map<StoreType, Double> priceMap) {
        this.name = name;
        this.priceMap = priceMap;
        this.quantity = 0;
    }

    /**
     * Returns the store with the lowest price from the given set.
     *
     * @param storesSelected stores to check
     * @return the cheapest store, or null if none are found
     */
    public StoreType getCheapestStoreInSet(Set<StoreType> storesSelected) {
        double cheapestPrice = Double.POSITIVE_INFINITY;
        StoreType cheapestStore = null;

        for (StoreType store : storesSelected) {
            Double currPrice = priceMap.get(store);
            if (currPrice != null && currPrice < cheapestPrice) {
                cheapestPrice = currPrice;
                cheapestStore = store;
            }
        }
        return cheapestStore;
    }

    /**
     * Returns the cheapest price among the selected stores.
     *
     * @param storesSelected stores to check
     * @return the lowest price found, or Double.POSITIVE_INFINITY
     */
    public double getCheapestPriceInSet(Set<StoreType> storesSelected) {
        double cheapestPrice = Double.POSITIVE_INFINITY;

        for (StoreType store : storesSelected) {
            Double currPrice = priceMap.get(store);
            if (currPrice != null && currPrice < cheapestPrice) {
                cheapestPrice = currPrice;
            }
        }
        return cheapestPrice;
    }

    /**
     * Returns the price of this item at a specific store.
     *
     * @param store the store to look up
     * @return the price at that store, or null if not available
     */
    public Double getPriceAt(StoreType store) {
        return priceMap.get(store);
    }

    /**
     * Returns the full store-to-price map.
     *
     * @return the price map
     */
    public Map<StoreType, Double> getPriceMap() {
        return priceMap;
    }

    /**
     * Returns the name of the item.
     *
     * @return item name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the quantity requested.
     *
     * @return quantity
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Sets the quantity requested.
     *
     * @param quantity must be non-negative
     */
    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }
        this.quantity = quantity;
    }

    /**
     * Returns a string showing name, quantity, and store prices.
     *
     * @return formatted string
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(name)
                .append(" (qty: ").append(quantity).append(")");
        priceMap.forEach((store, price) -> sb.append(" | ")
                .append(store)
                .append(": ")
                .append(String.format("€%.2f", price)));
        return sb.toString();
    }
}
