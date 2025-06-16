package com.mycompany.irr00_group_project.Model;

import java.util.Map;
import java.util.Set;

/**
 * Represents a grocery item, encapsulating its name, per-store pricing,
 * and the quantity requested by the user.
 * <p>
 * Price data is stored in a map from {@link StoreType} to price, and
 * convenience methods allow querying for the cheapest store or price
 * among a subset of stores.
 */
public class Item {

    /** Unique name of this grocery item. */
    private final String name;

    /** Number of units requested; mutable via setter. */
    private int quantity;

    /** Map holding the price of this item at each available store. */
    private final Map<StoreType, Double> priceMap;

    /**
     * Constructs a new Item with the given name and pricing information.
     *
     * @param name     the product name
     * @param priceMap a mapping from each {@link StoreType} to this item's price
     */
    public Item(String name, Map<StoreType, Double> priceMap) {
        this.name = name;
        // Defensive copy or unmodifiable wrapper could be applied here if desired
        this.priceMap = priceMap;
        this.quantity = 0;
    }

    /**
     * Finds the store offering the lowest price for this item among the given set.
     *
     * @param storesSelected the subset of stores to consider
     * @return the {@link StoreType} where the price is minimal
     */
    public StoreType getCheapestStoreInSet(Set<StoreType> storesSelected) {
        // Initialize to +∞ so any real price is lower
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
     * Returns the lowest price for this item among the given subset of stores.
     *
     * @param storesSelected the subset of stores to consider
     * @return the minimal price found, or +∞ if the set is empty or no prices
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
     * Retrieves the price of this item at a specific store.
     *
     * @param store the {@link StoreType} to query
     * @return the price at that store, or null if not available
     */
    public Double getPriceAt(StoreType store) {
        return priceMap.get(store);
    }

    /**
     * Exposes the full map of store-to-price entries.
     *
     * @return map from {@link StoreType} to this item's price
     */
    public Map<StoreType, Double> getPriceMap() {
        return priceMap;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    /**
     * Sets the quantity requested for this item.
     *
     * @param quantity the desired quantity (must be non-negative)
     */
    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }
        this.quantity = quantity;
    }

    /**
     * Returns a string representation including name, quantity, and prices at each
     * store.
     *
     * @return formatted summary of this item
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(name)
                .append(" (qty: ").append(quantity).append(")");
        // Append each store's price
        priceMap.forEach((store, price) -> sb.append(" | ")
                .append(store)
                .append(": ")
                .append(String.format("€%.2f", price)));
        return sb.toString();
    }
}
