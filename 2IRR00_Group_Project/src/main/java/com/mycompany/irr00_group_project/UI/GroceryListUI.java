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
import javax.swing.JTextArea;

/**
 * Class to design the Grocery list feature.
 */
public class GroceryListUI extends JPanel {

    /**
     * Constructor for the preferred store layouts.
     */
    public GroceryListUI() {
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(400, 300));

        // Example UI Components
        JLabel title = new JLabel("Select Your Preferred Stores");
        title.setHorizontalAlignment(JLabel.CENTER);
        title.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0)); // Padding
        add(title, BorderLayout.NORTH);

        // Panel with checkboxes
        JPanel checkboxPanel = new JPanel();
        checkboxPanel.setLayout(new BoxLayout(checkboxPanel, BoxLayout.Y_AXIS));
        checkboxPanel.setBorder(BorderFactory.createEmptyBorder(10,
                20, 10, 20)); // Margin around content

        JCheckBox store1 = new JCheckBox("Jumbo");
        JCheckBox store2 = new JCheckBox("Albert Heijn");
        JCheckBox store3 = new JCheckBox("Plus");

        checkboxPanel.add(store1);
        checkboxPanel.add(Box.createVerticalStrut(10)); //for spacing
        checkboxPanel.add(store2);
        checkboxPanel.add(Box.createVerticalStrut(10));
        checkboxPanel.add(store3);
        checkboxPanel.add(Box.createVerticalStrut(20));

        JButton saveStores = new JButton("Save your store preferences");

    

        checkboxPanel.add(saveStores);

        add(title, BorderLayout.NORTH);
        add(checkboxPanel, BorderLayout.CENTER);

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

        // grocery item list read from csv, adds each item wit
 
        Set<String> groceryItemsSet = new LinkedHashSet<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(
                "2IRR00_Group_Project/groceryAPI.csv"))) {
            String line;
            boolean skipHeader = true;
            while ((line = reader.readLine()) != null) {
                if (skipHeader) {
                    skipHeader = false;
                    continue;
                }

                String[] parts = line.split(",");
                if (parts.length >= 1) {
                    String productName = parts[0].trim();
                    groceryItemsSet.add(productName); // add unique item
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println("Loaded items:");
        for (String item : groceryItemsSet) {
            System.out.println(item);
        }

        // creating dropdown combobox
        JComboBox<String> itemDropdown = new JComboBox<>(groceryItemsSet.toArray(String[]::new));

        // Create list to store selected items
        List<String> selectedItems = new ArrayList<>();

        // Create arrea to put the items in that you selected
        JTextArea selectedListArea = new JTextArea(5, 20);
        selectedListArea.setEditable(false);
        selectedListArea.setLineWrap(true);
        selectedListArea.setWrapStyleWord(true);
        checkboxPanel.add(Box.createVerticalStrut(10));
        checkboxPanel.add(new JLabel("Selected Items:"));
        checkboxPanel.add(selectedListArea);

        // Add an ActionListener to track selections
        itemDropdown.addActionListener(e -> {
            String selectedItem = (String) itemDropdown.getSelectedItem();
            if (selectedItem != null && !selectedItems.contains(selectedItem)) {
                selectedItems.add(selectedItem);
                selectedListArea.setText(String.join(", ", selectedItems)); // Update displayed list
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
