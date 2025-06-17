package com.mycompany.irr00_group_project.UI;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import com.mycompany.irr00_group_project.App;
import com.mycompany.irr00_group_project.Controller.GroceryListController;
import com.mycompany.irr00_group_project.Model.HomeBar;
import com.mycompany.irr00_group_project.Model.StoreType;

/**
 * Class to design the Grocery list feature.
 */
public class GroceryListUI extends BackgroundPanel implements ActionListener {

    // setting up JTable for selected items
    private DefaultTableModel tableModel;
    private JTable groceryTable;
    private Map<StoreType, JCheckBox> storeCheckboxes;
    private JPanel checkboxPanel;
    private JComboBox<String> itemDropdown;

    private RoundedButton signOutButton = new RoundedButton("Sign Out", "#004e54", "#f3fffb");

    /**
     * Constructor for the grocery list input panel.
     */
    public GroceryListUI() {
        super("2IRR00_Group_Project\\src\\main\\java\\com\\resources\\bg1.PNG");
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(400, 750));
        setOpaque(false);

        // Add homebar menu
        HomeBar homeBar = new HomeBar();
        add(homeBar, BorderLayout.SOUTH);

        signOutButton.setBounds(280, 20, 100, 35);
        signOutButton.addActionListener(this);
        add(signOutButton);

        setupStoreSelector();

        setupTable();

        // read grocery list from csv logic
        Set<String> groceryItemsSet = GroceryListController
                .loadUniqueProductNames(
                        "2IRR00_Group_Project\\src\\main\\java\\com\\resources\\groceryAPI.csv");

        // Add the method for item drop down menu
        setupItemDropdownMenu(groceryItemsSet);

    }

    private void setupTable() {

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

        groceryTable.getColumnModel().getColumn(1).setCellRenderer(new QuantityCellRenderer());
        groceryTable.getColumnModel().getColumn(1).setCellEditor(
                new QuantityCellEditor(groceryTable));

    }

    /**
     * Method for creating the store section of the UI panel.
     */
    private void setupStoreSelector() {

        // Select stores title text
        JLabel title = new JLabel("Select Your Preferred Stores:");
        title.setFont(RoundedButton.customFont().deriveFont(Font.BOLD, 16f));
        title.setHorizontalAlignment(JLabel.CENTER);
        title.setBorder(BorderFactory.createEmptyBorder(60, 10, 20, 120)); // Padding
        title.setForeground(new java.awt.Color(0, 78, 84));
        add(title, BorderLayout.NORTH);

        // Initialize panel with store checkboxes
        checkboxPanel = new JPanel();
        checkboxPanel.setLayout(new BoxLayout(checkboxPanel, BoxLayout.Y_AXIS));
        checkboxPanel.setBorder(BorderFactory.createEmptyBorder(
                10, 20, 10, 20)); // Margin around content
        // checkboxPanel.setBackground(new java.awt.Color(0, 78, 84));
        checkboxPanel.setOpaque(false);

        // Add checkboxes for stores using StoreType
        storeCheckboxes = new LinkedHashMap<>();
        storeCheckboxes.put(StoreType.JUMBO, new JCheckBox("Jumbo"));
        storeCheckboxes.put(StoreType.AH, new JCheckBox("Albert Heijn"));
        storeCheckboxes.put(StoreType.PLUS, new JCheckBox("Plus"));

        // Check previously saved preferences
        if (App.preferredStoreLine != null && !App.preferredStoreLine.isBlank()) {
            String[] saved = App.preferredStoreLine.split(",");
            for (String s : saved) {
                try {
                    StoreType type = StoreType.valueOf(s.trim().toUpperCase());
                    if (storeCheckboxes.containsKey(type)) {
                        storeCheckboxes.get(type).setSelected(true);
                    }
                } catch (IllegalArgumentException ex) {
                    System.err.println("Unknown store type in saved preferences: " + s.trim());
                }
            }
        }

        for (JCheckBox checkbox : storeCheckboxes.values()) {
            // checkbox.setBackground(new java.awt.Color(0, 78, 84));
            checkbox.setOpaque(false);
            checkbox.setForeground(new java.awt.Color(0, 78, 84));

            JPanel leftAlignedRow = new JPanel();
            leftAlignedRow.setLayout(new BoxLayout(leftAlignedRow, BoxLayout.X_AXIS));
            // leftAlignedRow.setBackground(new java.awt.Color(0, 78, 84));
            leftAlignedRow.setOpaque(false);

            leftAlignedRow.add(checkbox);
            leftAlignedRow.add(Box.createHorizontalGlue());

            checkboxPanel.add(leftAlignedRow);
            checkboxPanel.add(Box.createVerticalStrut(8));

        }

        // Save store preferences button
        RoundedButton saveStores = new RoundedButton(
                "Save your store preferences", "#6cceac", "#002c36");

        saveStores.addActionListener(GroceryListController.savePreferredStoresAction(
                storeCheckboxes, this));

        saveStores.setForeground(new java.awt.Color(0, 44, 54));
        saveStores.setPreferredSize(new Dimension(240, 30));
        JPanel leftAlignedSaveRow = new JPanel();
        leftAlignedSaveRow.setLayout(new BoxLayout(leftAlignedSaveRow, BoxLayout.X_AXIS));
        // leftAlignedSaveRow.setBackground(new java.awt.Color(0, 78, 84));
        leftAlignedSaveRow.setOpaque(false);

        leftAlignedSaveRow.add(saveStores);
        leftAlignedSaveRow.add(Box.createHorizontalGlue());

        checkboxPanel.add(leftAlignedSaveRow);
        checkboxPanel.add(Box.createVerticalStrut(10)); // spacing after button

        add(checkboxPanel, BorderLayout.CENTER);

    }

    // Method to create the dropdown item menu
    private void setupItemDropdownMenu(Set<String> groceryItemsSet) {

        itemDropdown = new JComboBox<>(groceryItemsSet.toArray(String[]::new));
        itemDropdown.setPreferredSize(new Dimension(200, 25));
        itemDropdown.setMaximumSize(new Dimension(200, 25));
        itemDropdown.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Add to panel using a scroll pane
        JScrollPane scrollPane = new JScrollPane(groceryTable);
        checkboxPanel.add(scrollPane);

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

        RoundedButton calculateButton = new RoundedButton("Calculate", "#6cceac", "#002c36");
        // calculate button
        calculateButton.addActionListener(
                GroceryListController.savePreferredStoresForAlgorithm(
                        storeCheckboxes, groceryTable, this));

        // Size and alignment for dropdown menu
        JPanel dropdownRow = new JPanel();
        dropdownRow.setLayout(new BoxLayout(dropdownRow, BoxLayout.X_AXIS));
        dropdownRow.setOpaque(false);
        dropdownRow.add(itemDropdown);
        dropdownRow.add(Box.createHorizontalStrut(25));
        dropdownRow.add(calculateButton);

        checkboxPanel.add(Box.createVerticalStrut(15));
        checkboxPanel.add(dropdownRow);
    }

    /**
     * Method to convert the grocery list to HashMap such that the algorithm can
     * work with it.
     * 
     * @return groceryMap as a HashMap
     */
    public Map<String, Integer> getGroceryListAsMap() {
        Map<String, Integer> groceryMap = new HashMap<>();

        for (int i = 0; i < tableModel.getRowCount(); i++) {
            String productName = tableModel.getValueAt(i, 0).toString();
            int quantity = (int) tableModel.getValueAt(i, 1);
            groceryMap.put(productName, quantity);
        }

        return groceryMap;
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == signOutButton) {
            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to sign out?",
                    "Confirm Action",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE);

            if (choice == JOptionPane.YES_OPTION) {
                App.loadLoginPage();
            }
        }
    }
}
