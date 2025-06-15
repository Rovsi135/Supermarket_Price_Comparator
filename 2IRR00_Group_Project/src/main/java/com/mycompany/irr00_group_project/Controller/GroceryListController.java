package com.mycompany.irr00_group_project.Controller;

import java.awt.Component;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import javax.swing.JCheckBox;
import javax.swing.JOptionPane;
import javax.swing.JTable;

import com.mycompany.irr00_group_project.App;
import com.mycompany.irr00_group_project.Model.Item;
import com.mycompany.irr00_group_project.Model.StoreType;
import com.mycompany.irr00_group_project.Service.DatabaseAccessor;
import com.mycompany.irr00_group_project.Service.ItemRepository;

public class GroceryListController {

    // logic for save preferred stores to txt file
    public static ActionListener savePreferredStoresAction(
            Map<StoreType, JCheckBox> checkboxes, Component parent) {

        return e -> {
            // collect selected checkboxes
            Set<StoreType> selectedStores = checkboxes.entrySet().stream()
                    .filter(entry -> entry.getValue().isSelected())
                    .map(Map.Entry::getKey)
                    .collect(Collectors.toSet());

            if (App.loggedInUserID == null || App.loggedInUserID.isBlank()) {
                JOptionPane.showMessageDialog(parent, "Error: no user is logged in.");
                return;
            }

            try {
                String filePath = "2IRR00_Group_Project/src/main/java/com/mycompany/irr00_group_project/Service/IDandPasswords.txt";
                List<String> lines = new ArrayList<>();
                // read and modify the IDandPasswords.txt
                BufferedReader reader = new BufferedReader(new FileReader(filePath));
                String line;

                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split(" ");
                    // if parts[0] == current username, then the preferredStores field is updated
                    // preferred stores are saved as ex. JUMBO, AH
                    if (parts.length >= 2 && parts[0].equals(App.loggedInUserID)) {
                        String updatedLine = parts[0] + " " + parts[1];
                        if (!selectedStores.isEmpty()) {
                            String storeList = selectedStores.stream()
                                    .map(Enum::name)
                                    .collect(Collectors.joining(","));
                            updatedLine += " " + storeList;
                        } else {
                            updatedLine += " ";
                        }
                        lines.add(updatedLine);
                    } else {
                        lines.add(line);
                    }
                }
                reader.close();

                // rewrites the whole file and only replaces the updated user's line
                FileWriter writer = new FileWriter(filePath, false); // overwrite
                for (String updated : lines) {
                    writer.write(updated + "\n");
                }
                writer.close();

                // updates the preferred stores for the UI so it can be loaded pre-checked
                App.preferredStoreLine = selectedStores.stream()
                        .map(Enum::name)
                        .collect(Collectors.joining(","));

                JOptionPane.showMessageDialog(parent, "Preferred stores saved!");

            } catch (IOException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(parent, "Failed to update store preferences.");
            }
        };
    }

    // grocery item list read from csv, adds selected item
    // uses set to ensure only unique names are added
    public static Set<String> loadUniqueProductNames(String filepath) {
        Set<String> items = new LinkedHashSet<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filepath))) {
            String line;
            boolean skipHeader = true;
            while ((line = reader.readLine()) != null) {
                if (skipHeader) {
                    skipHeader = false;
                    continue;
                }
                String[] parts = line.split(",");
                if (parts.length >= 1) {
                    items.add(parts[0].trim());
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return items;
    }

    /**
     * Action listener for calculate button, prepares the inputs for price
     * comparison algorithm.
     * Converts grocery list to Hashmap.
     * Stores the checkboxed grocery stores data via setting enums.
     * 
     * @param groceryTable JTable with the grocery list.
     * @return e
     * @return selectedStores
     * @return groceryList
     */
    public static ActionListener savePreferredStoresForAlgorithm(
            Map<StoreType, JCheckBox> checkboxes,
            JTable groceryTable, Component parent) {

        return e -> {
            // Get selected store types
            Set<StoreType> selectedStores = checkboxes.entrySet().stream()
                    .filter(entry -> entry.getValue().isSelected())
                    .map(Map.Entry::getKey)
                    .collect(Collectors.toSet());

            // Build the grocery list from the table
            Map<String, Integer> groceryList = new HashMap<>();
            var model = groceryTable.getModel();
            for (int i = 0; i < model.getRowCount(); i++) {
                String product = model.getValueAt(i, 0).toString();
                int quantity = (int) model.getValueAt(i, 1);
                groceryList.put(product, quantity);
            }

            // Pass to price comparison
            // PriceComparisonEngine engine = new PriceComparisonEngine();
            // engine.comparePrices(groceryList, selectedStores);

            JOptionPane.showMessageDialog(parent, "Data passed to price comparison.");

            ItemRepository repo = new DatabaseAccessor();
            PriceComparisonEngine engine = new PriceComparisonEngine(repo);
            Map<StoreType, Map<Item, Integer>> byStore = engine.distributeAmongStores(selectedStores, groceryList);

            App.loadGroceryOutput(byStore);
        };
    }

}
