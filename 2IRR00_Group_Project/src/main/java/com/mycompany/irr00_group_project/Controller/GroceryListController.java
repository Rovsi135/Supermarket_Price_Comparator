package com.mycompany.irr00_group_project.Controller;
import com.mycompany.irr00_group_project.Model.StoreType;


import java.awt.Component;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

import javax.swing.JCheckBox;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class GroceryListController {


    // can be DELETED

    // logic for delete selected item button
    public static ActionListener deleteSelectedItemAction(JTable table, DefaultTableModel model, Component parent) {
        return e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow != -1) {
                model.removeRow(selectedRow);
            } else {
                JOptionPane.showMessageDialog(parent, "Please select an item to delete.");
            }
        };

    }

    // logic for save preferred stores to txt file
    public static ActionListener savePreferredStoresAction(
            JCheckBox store1, JCheckBox store2, JCheckBox store3, Component parent) {

        return e -> {
            try (FileWriter writer = new FileWriter("preferred_stores.txt")) {
                if (store1.isSelected()) {
                    writer.write("Jumbo\n");
                }
                if (store2.isSelected()) {
                    writer.write("Albert Heijn\n");
                }
                if (store3.isSelected()) {
                    writer.write("Plus\n");
                }
                JOptionPane.showMessageDialog(parent, "Preferences saved!");
            } catch (IOException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(parent, "Failed to save preferences.");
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

public static ActionListener savePreferredStoresForAlgorithm(
        JCheckBox store1, JCheckBox store2, JCheckBox store3, Component parent) {

    return e -> {
        // Create the set of selected stores
        Set<StoreType> selectedStores = new HashSet<>();

        if (store1.isSelected()) {
            selectedStores.add(StoreType.JUMBO);
        }
        if (store2.isSelected()) {
            selectedStores.add(StoreType.AH);
        }
        if (store3.isSelected()) {
            selectedStores.add(StoreType.PLUS);
        }

 // Placeholder for grocery list
        String notmadeGroceryList = "this will have the grocery items hashmap";

        // Call your comparison logic
        PriceComparisonEngine engine = new PriceComparisonEngine();
        engine.comparePrices(notmadeGroceryList, selectedStores);

        // Optional: feedback to user
        JOptionPane.showMessageDialog(parent, "Store selection passed to algorithm.");
    };
        }
        
    /**
    * action listener for calculate button. Converts grocery list to Hashmap
    * @param groceryTable JTable with the grocery list.
    * @return e
    */
    public static ActionListener convertGroceryListForAlgorithm(JTable groceryTable) {
        
        return e -> {
            Map<String, Integer> groceryList = new HashMap<>();
            var model = groceryTable.getModel();
            for (int i = 0; i < model.getRowCount(); i++) {
                String product = model.getValueAt(i, 0).toString();
                int quantity = (int) model.getValueAt(i, 1);
                groceryList.put(product, quantity);
            }
        };
    }

}
