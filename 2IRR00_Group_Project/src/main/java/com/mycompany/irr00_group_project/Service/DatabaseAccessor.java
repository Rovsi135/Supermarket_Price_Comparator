package com.mycompany.irr00_group_project.Service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.mycompany.irr00_group_project.Model.Item;

public class DatabaseAccessor {
    private List<Item> items;

    public DatabaseAccessor() {
        this.items = new ArrayList<>();
        loadGroceryData();
    }

    private void loadGroceryData() {
        try (BufferedReader br = new BufferedReader(new FileReader("2IRR00_Group_Project/groceryAPI.csv"))) {
            String line;
            br.readLine(); // Skip header line

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 5) { // Product Name, Quantity, Price_AH, Price_Plus, Price_Jumbo
                    String itemName = parts[0].trim();
                    // Parse quantity from the quantity string (e.g., "1.5L" -> 1)
                    String quantityStr = parts[1].trim();
                    int quantity = 1; // Default quantity
                    try {
                        // Try to extract the number from the quantity string
                        quantity = Integer.parseInt(quantityStr.split(" ")[0]);
                    } catch (NumberFormatException e) {
                        // If parsing fails, keep default quantity of 1
                    }

                    double priceAH = Double.parseDouble(parts[2].trim());
                    double pricePlus = Double.parseDouble(parts[3].trim());
                    double priceJumbo = Double.parseDouble(parts[4].trim());

                    Item item = new Item(itemName, priceAH, priceJumbo, pricePlus);
                    item.setQuantity(quantity);
                    items.add(item);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading grocery data: " + e.getMessage());
        }
    }

    public void printGroceryItems() {
        for (Item item : items) {
            System.out.println(item);
        }
    }

    // Getter for items
    public List<Item> getAllItemInfo() {
        return items;
    }

    // Main method to test the functionality
    public static void main(String[] args) {
        DatabaseAccessor db = new DatabaseAccessor();
        db.printGroceryItems();
    }
}