package com.mycompany.irr00_group_project.UI;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 * Class to design the Grocery list feature.
 */
public class GroceryListUI extends JPanel {

    // setting up JTable for selected items
    private DefaultTableModel tableModel;
    private JTable groceryTable;

    /**
     * Constructor for the preferred store layouts.
     */
    public GroceryListUI() {
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(400, 500));

        // Example UI Components
        JLabel title = new JLabel("Select Your Preferred Stores");
        title.setHorizontalAlignment(JLabel.CENTER);
        title.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0)); // Padding
        add(title, BorderLayout.NORTH);

        // Panel with store checkboxes
        JPanel checkboxPanel = new JPanel();
        checkboxPanel.setLayout(new BoxLayout(checkboxPanel, BoxLayout.Y_AXIS));
        checkboxPanel.setBorder(BorderFactory.createEmptyBorder(
                10, 20, 10, 20)); // Margin around content

        JCheckBox store1 = new JCheckBox("Jumbo");
        JCheckBox store2 = new JCheckBox("Albert Heijn");
        JCheckBox store3 = new JCheckBox("Plus");

        checkboxPanel.add(store1);
        checkboxPanel.add(Box.createVerticalStrut(10)); // for spacing
        checkboxPanel.add(store2);
        checkboxPanel.add(Box.createVerticalStrut(10));
        checkboxPanel.add(store3);
        checkboxPanel.add(Box.createVerticalStrut(20));

        JButton saveStores = new JButton("Save your store preferences");
        checkboxPanel.add(saveStores);

        // button to delete all selected items
        JButton clearAllButton = new JButton("Clear All Items");
        clearAllButton.addActionListener(e -> {
            tableModel.setRowCount(0); 
        });
        checkboxPanel.add(Box.createVerticalStrut(10));
        checkboxPanel.add(clearAllButton);

        // button to delete selected item
        JButton deleteSelectedButton = new JButton("Delete Selected Item");
        deleteSelectedButton.addActionListener(e -> {
            int selectedRow = groceryTable.getSelectedRow();
            if (selectedRow != -1) {
                tableModel.removeRow(selectedRow);
            } else {
                JOptionPane.showMessageDialog(this, "Please select an item to delete.");
            }
        });
        checkboxPanel.add(Box.createVerticalStrut(10));
        checkboxPanel.add(deleteSelectedButton);

        add(checkboxPanel, BorderLayout.CENTER);

        //save stores file writer
        saveStores.addActionListener(e -> {
            try {
                FileWriter writer = new FileWriter("preferred_stores.txt");
                if (store1.isSelected()) {
                    writer.write("Jumbo\n");
                }
                if (store2.isSelected()) {
                    writer.write("Albert Heijn\n");
                }
                if (store3.isSelected()) {
                    writer.write("Plus\n");
                }
                writer.close();
                JOptionPane.showMessageDialog(this, "Preferences saved!");
            } catch (IOException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Failed to save preferences.");
            }
        });

        // grocery item list read from csv, adds selected item
        // uses set to ensure only unique names are added
        Set<String> groceryItemsSet = new LinkedHashSet<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(
                "2IRR00_Group_Project/groceryAPI.csv"))) {
            String line;
            boolean skipHeader = true; // skips column names
            while ((line = reader.readLine()) != null) {
                if (skipHeader) {
                    skipHeader = false;
                    continue;
                }

                String[] parts = line.split(",");
                if (parts.length >= 1) {
                    String productName = parts[0].trim();
                    groceryItemsSet.add(productName); // add item
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // creating dropdown combobox
        JComboBox<String> itemDropdown = new JComboBox<>(groceryItemsSet.toArray(String[]::new));

        // Table column names
        String[] columnNames = { "Product Name", "Quantity" };
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 1; // Only Quantity col is editable
            }
        };

        groceryTable = new JTable(tableModel);
        groceryTable.setPreferredScrollableViewportSize(new Dimension(300, 100));
        groceryTable.setFillsViewportHeight(true);

        // Add to panel using a scroll pane
        JScrollPane scrollPane = new JScrollPane(groceryTable);
        checkboxPanel.add(Box.createVerticalStrut(10));
        checkboxPanel.add(new JLabel("Selected Items:"));
        checkboxPanel.add(scrollPane);

        // Create list to store selected items

        List<String> selectedItems = new ArrayList<>();

        //old code, changed from JTextArea to JTable

        // Create arrea to put the items in that you selected
        // JTextArea selectedListArea = new JTextArea(5, 20);
        // selectedListArea.setEditable(false);
        // selectedListArea.setLineWrap(true);
        // selectedListArea.setWrapStyleWord(true);
        // checkboxPanel.add(Box.createVerticalStrut(10));
        // checkboxPanel.add(new JLabel("Selected Items:"));
        // checkboxPanel.add(selectedListArea);

        // Add an ActionListener to track selections
        itemDropdown.addActionListener(e -> {
            String selectedItem = (String) itemDropdown.getSelectedItem();

            // Check if the item already exists in the table
            boolean found = false;
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                if (tableModel.getValueAt(i, 0).equals(selectedItem)) {
                    found = true;
                    // Optional: increment quantity by 1 (capped at 99)
                    int currentQty = (int) tableModel.getValueAt(i, 1);
                    if (currentQty < 99) {
                        tableModel.setValueAt(currentQty + 1, i, 1);
                    }
                    break;
                }
            }

            // If item is not already in the table, add it with quantity 1
            if (!found && selectedItem != null) {
                tableModel.addRow(new Object[] { selectedItem, 1 });
            }
        });

        // Size and alignment for dropdown menu
        Dimension dropdownSize = new Dimension(200, 25);
        itemDropdown.setMaximumSize(dropdownSize);
        itemDropdown.setPreferredSize(dropdownSize);
        itemDropdown.setAlignmentX(Component.LEFT_ALIGNMENT);

        // add the dropdown to the panel
        checkboxPanel.add(itemDropdown);
    }
}
