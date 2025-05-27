package com.mycompany.irr00_group_project.Controller;

import java.awt.Component;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.LinkedHashSet;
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
                if (store1.isSelected())
                    writer.write("Jumbo\n");
                if (store2.isSelected())
                    writer.write("Albert Heijn\n");
                if (store3.isSelected())
                    writer.write("Plus\n");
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
                if (parts.length >= 1)
                    items.add(parts[0].trim());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return items;
    }

}
