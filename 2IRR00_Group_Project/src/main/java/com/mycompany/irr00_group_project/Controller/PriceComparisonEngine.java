package com.mycompany.irr00_group_project.Controller;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

//class to compare item prices across preferred stores
public class PriceComparisonEngine {

    private HashMap<String, Integer> itemQuantities; // store item names and quantities
    private List<String> preferredStores; // store user preferred stores
    private HashMap<String, Double> priceMap; // map to store prices

    public PriceComparisonEngine(HashMap<String, Integer> itemQuantities, List<String> preferredStores) {

        this.itemQuantities = itemQuantities;
        this.preferredStores = preferredStores;
        this.priceMap = new HashMap<>();
        loadPricesFromCSV("2IRR00_Group_Project/groceryAPI.csv"); // fetch prices from csv file

    }

    // method to read prices from csv and store in priceMap
    private void loadPricesFromCSV(String groceryAPI) {
        try (BufferedReader br = new BufferedReader(new FileReader(groceryAPI))) {
            String line;

            br.readLine(); // skip the description line in CSV

            // read from csv until no more items are left to read
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");

                // if line doesn't have exactly 4 parts, skip it
                if (parts.length != 4)
                    continue;

                String productName = parts[0]; // product name
                String priceString = parts[2]; // price as text
                String store = parts[3]; // store name
                double price;

                try {
                    // convert price from text to number
                    price = Double.parseDouble(priceString);
                } catch (NumberFormatException e) {
                    // if price is invalid, skip this line
                    continue;
                }

                // create a key like "AH:Loaf White Bread"
                String key = store + ":" + productName;

                // store price in priceMap
                priceMap.put(key, price);
            }
        } catch (IOException e) {
            System.out.println("Error reading price file: " + e.getMessage());
        }
        System.out.println(priceMap);
    }

    // method to find a store, just returns first one for now
    public String findCheapestStore() {
        String cheapestStore = null;
        double lowestTotal = Double.MAX_VALUE; // start with a big number

        // loop through preferred stores
        for (String store : preferredStores) {
            double total = 0.0; // total cost for this store
            boolean allItemsFound = true; // assume for now that all items can be found in stores

            // loop through grocery list
            for (String item : itemQuantities.keySet()) {
                String key = store + ":" + item;
                Double price = priceMap.get(key); // try to get the price

                if (price == null) {
                    allItemsFound = false; // store doesn't have this item
                    break;
                }

                int quantity = itemQuantities.get(item);
                total += price * quantity; // add price * quantity to toal
            }

            // keep store with the lowest total so far
            if (allItemsFound && total < lowestTotal) { // if store has all items and cheaper than previous cheapest
                lowestTotal = total;
                cheapestStore = store;
            }
        }

        return cheapestStore;
    }

}
