package com.mycompany.irr00_group_project.Service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

import com.mycompany.irr00_group_project.Model.Item;
import com.mycompany.irr00_group_project.Model.StoreType;

/**
 * Service class that loads grocery data from a CSV and provides access to it.
 */
public class DatabaseAccessor implements ItemRepository {

    private final Map<String, Item> stringToItemMap;
    private final Set<StoreType> storeTypes;

    /**
     * Creates a new DatabaseAccessor instance. Loads data from the default CSV file path.
     */
    public DatabaseAccessor() {
        this.stringToItemMap = new HashMap<>();
        this.storeTypes = new LinkedHashSet<>();
        loadGroceryData();
    }

    /**
     * Creates a DatabaseAccessor with a custom file path. Useful for testing.
     * 
     * @param filePath Path to CSV file.
     */
    public DatabaseAccessor(String filePath) {
        this.stringToItemMap = new HashMap<>();
        this.storeTypes = new LinkedHashSet<>();
        loadGroceryData(filePath);
    }

    /**
     * Loads grocery data from the default CSV file.
     */
    private void loadGroceryData() {
        try (BufferedReader br = new BufferedReader(
                new FileReader("2IRR00_Group_Project/src/main/resources/groceryAPI.csv"))) {

            String line;
            String header = br.readLine();

            // Parse store types from header
            if (header != null) {
                String[] headers = header.split(",");
                for (int i = 2; i < headers.length; i++) {
                    String key = headers[i].replace("Price_", "").trim();
                    StoreType storeType = StoreType.valueOf(key);
                    storeTypes.add(storeType);
                }
            }

            // Parse product data
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == storeTypes.size() + 2) {
                    String productName = parts[0].trim();
                    EnumMap<StoreType, Double> storePrices = new EnumMap<>(StoreType.class);
                    int i = 2;
                    for (StoreType store : storeTypes) {
                        String priceStr = parts[i++].trim();
                        if (!priceStr.equalsIgnoreCase("x")) {
                            double price = Double.parseDouble(priceStr);
                            storePrices.put(store, price);
                        }
                    }
                    stringToItemMap.put(productName, new Item(productName, storePrices));
                }
            }

        } catch (IOException e) {
            System.err.println("Error reading grocery data: " + e.getMessage());
        }
    }

    /**
     * Loads grocery data from the specified CSV file path.
     * 
     * @param filePath Path to CSV file.
     */
    private void loadGroceryData(String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String line;
            String header = br.readLine();

            // Parse store types from header
            if (header != null) {
                String[] headers = header.split(",");
                for (int i = 2; i < headers.length; i++) {
                    String key = headers[i].replace("Price_", "").trim().toUpperCase();
                    StoreType storeType = StoreType.valueOf(key);
                    storeTypes.add(storeType);
                }
            }

            // Parse product data
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == storeTypes.size() + 2) {
                    String productName = parts[0].trim();
                    EnumMap<StoreType, Double> storePrices = new EnumMap<>(StoreType.class);
                    int i = 2;
                    for (StoreType store : storeTypes) {
                        String priceStr = parts[i++].trim();
                        if (!priceStr.equalsIgnoreCase("x")) {
                            double price = Double.parseDouble(priceStr);
                            storePrices.put(store, price);
                        }
                    }
                    stringToItemMap.put(productName, new Item(productName, storePrices));
                }
            }

        } catch (IOException e) {
            System.err.println("Error reading grocery data: " + e.getMessage());
        }
    }

    /**
     * Prints all items and their prices for each available store.
     */
    public void printGroceryItems() {
        System.out.println("\nProduct Prices Across Stores:");
        System.out.println("----------------------------");
        for (Map.Entry<String, Item> entry : stringToItemMap.entrySet()) {
            String productName = entry.getKey();
            Map<StoreType, Double> storePrices = entry.getValue().getPriceMap();
            System.out.printf("%s:%n", productName);
            for (StoreType storeType : storeTypes) {
                Double price = storePrices.get(storeType);
                if (price != null) {
                    System.out.printf("  %s: %.2f%n", storeType, price);
                }
            }
            System.out.println();
        }
    }

    /**
     * Gets the set of available store types parsed from the CSV.
     * 
     * @return Set of StoreType enums.
     */
    @Override
    public Set<StoreType> getAvailableStores() {
        return storeTypes;
    }

    /**
     * Gets a map of all grocery items by name.
     * 
     * @return Map with product name as key and Item as value.
     */
    @Override
    public Map<String, Item> getAllItemsByName() {
        return stringToItemMap;
    }

    /**
     * Gets the internal map of item names to Item objects.
     * 
     * @return Map of item names to Item instances.
     */
    public Map<String, Item> getNameToItemMap() {
        return stringToItemMap;
    }
}
