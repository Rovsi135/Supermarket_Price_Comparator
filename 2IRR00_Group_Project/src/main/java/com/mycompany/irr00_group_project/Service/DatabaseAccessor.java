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
 * DatabaseAccessor is a service class that manages grocery data from CSV files.
 * It implements the ItemRepository interface to provide access to grocery items
 * and their prices across different stores.
 *
 * <p>
 * The class reads data from a CSV file with the following format:
 * <ul>
 * <li>First line: Headers including store names (e.g.,
 * "Product,Quantity,Price_AH,Price_Plus,Price_Jumbo")</li>
 * <li>Subsequent lines: Product data with prices for each store</li>
 * <li>Prices marked as "x" indicate the product is not available in that
 * store</li>
 * </ul>
 *
 * <p>
 * Example usage:
 * 
 * <pre>
 * DatabaseAccessor db = new DatabaseAccessor();
 * db.printGroceryItems();
 * Set&lt;StoreType&gt; stores = db.getAvailableStores();
 * Map&lt;String, Item&gt; items = db.getAllItemsByName();
 * </pre>
 *
 * @author Group 25
 * @version 1.0
 * @see Item
 * @see StoreType
 * @see ItemRepository
 */

public class DatabaseAccessor implements ItemRepository {
    /**
     * Map storing product names as keys and their corresponding Item objects as
     * values.
     * Each Item contains the product's prices across different stores.
     */
    private final Map<String, Item> stringToItemMap;
    
    // fallback path
    private String databasePath = "default-database.csv"; 

    /**
     * Set of available store types in the system.
     * Populated from the CSV file headers.
     */
    private final Set<StoreType> storeTypes;

    /**
     * Constructs a new DatabaseAccessor instance.
     * Initializes the data structures and loads grocery data from the CSV file.
     * The CSV file should be located at "2IRR00_Group_Project/groceryAPI.csv".
     *
     * @throws RuntimeException if there is an error reading the CSV file
     */
    public DatabaseAccessor() {
        this.stringToItemMap = new HashMap<>();
        this.storeTypes = new LinkedHashSet<>();
        loadGroceryData();
    }

    /**
     * Constuctor that makes testing with temporary file possible.
     * @param filePath for temporary file.
     */
    public DatabaseAccessor(String filePath) {
        this.stringToItemMap = new HashMap<>();
        this.storeTypes = new LinkedHashSet<>();
        loadGroceryData(filePath);  // Use the file path passed in
    }

    /**
     * Loads grocery data from the CSV file.
     * Reads store types from the header line and product data from subsequent
     * lines.
     * Handles "x" values in the CSV as unavailable products in specific stores.
     *
     * <p>
     * The method:
     * <ul>
     * <li>Reads the header line to identify available stores</li>
     * <li>Processes each data line to extract product information</li>
     * <li>Creates Item objects with prices for available stores</li>
     * <li>Skips prices marked as "x" in the CSV</li>
     * </ul>
     *
     * @throws IOException if there is an error reading the CSV file
     */
    private void loadGroceryData() {
        try (BufferedReader br = new BufferedReader(
                new FileReader(
                    "2IRR00_Group_Project/src/main/resources/groceryAPI.csv"
                    ))) {
            String line;
            // Read header line to get store types
            String header = br.readLine();
            if (header != null) {
                String[] headers = header.split(",");
                // Extract store types from price columns (Price_AH, Price_Plus, Price_Jumbo)
                for (int i = 2; i < headers.length; i++) {
                    // Convert header token to StoreType enum
                    String key = headers[i].replace("Price_", "").trim();
                    StoreType storeType = StoreType.valueOf(key);
                    storeTypes.add(storeType);
                }
            }

            // Read data lines
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == storeTypes.size() + 2) { 
                    // Product Name + Quantity + number of stores
                    String productName = parts[0].trim();
                    String quantity = parts[1].trim();

                    // Use EnumMap for efficient enum-keyed map
                    EnumMap<StoreType, Double> storePrices = new EnumMap<>(StoreType.class);

                    // Add prices for each store
                    int i = 2;
                    for (StoreType store : storeTypes) {
                        String priceStr = parts[i++].trim();
                        if (!priceStr.equalsIgnoreCase("x")) {
                            double price = Double.parseDouble(priceStr);
                            storePrices.put(store, price);
                        }
                    }

                    // Store the product with its prices
                    stringToItemMap.put(productName, new Item(productName, storePrices));
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading grocery data: " + e.getMessage());
        }
    }

    private void loadGroceryData(String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            String header = br.readLine();
            if (header != null) {
                String[] headers = header.split(",");
                for (int i = 2; i < headers.length; i++) {
                    String key = headers[i].replace("Price_", "").trim().toUpperCase();
                    StoreType storeType = StoreType.valueOf(key);
                    storeTypes.add(storeType);
                }
            }

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == storeTypes.size() + 2) {
                    String productName = parts[0].trim();
                    String quantity = parts[1].trim();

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
     * Prints all grocery items with their prices across different stores.
     * The output is formatted as follows:
     * 
     * <pre>
     * Product Prices Across Stores:
     * ----------------------------
     * Product Name:
     *   Store1: price1
     *   Store2: price2
     *   ...
     * </pre>
     * 
     * Only stores where the product is available (price is not "x") are shown.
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
     * Returns the set of available store types in the system.
     * These store types are extracted from the CSV file headers.
     *
     * @return a Set of StoreType enum values representing available stores
     */
    @Override
    public Set<StoreType> getAvailableStores() {
        return storeTypes;
    }

    /**
     * Returns a map of all grocery items, with product names as keys
     * and their corresponding Item objects as values.
     *
     * @return a Map containing all grocery items, where:
     *         - Key: product name (String)
     *         - Value: Item object containing product details and prices
     */
    @Override
    public Map<String, Item> getAllItemsByName() {
        return stringToItemMap;
    }

    public Map<String, Item> getNameToItemMap() {
        return stringToItemMap;
    }
    
    // Call this during tests to override the path
    public void setDatabasePath(String path) {
        this.databasePath = path;
    }
}
