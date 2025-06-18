package com.mycompany.irr00_group_project.UI;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SpinnerDateModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

import com.mycompany.irr00_group_project.App;
import com.mycompany.irr00_group_project.Model.HomeBar;

/**
 * Class which handles the "Pantry" side of the app, also called Inventory.
 * users can enter what foods they currently store along with their expiration dates, 
 * and the app puts this data in a table format which helps keep track of expiration dates easier.
 * 
 * This class is mainly centered around adding and editing rows added to the jtable
 * that displays user data
 */
public class InventoryUI extends BackgroundPanel implements ActionListener {

    private int screenWidth;
    private int screenHeight;
    
    private RoundedButton signOutButton = new RoundedButton("Sign Out", "#004e54", "#f3fffb"); 
    private RoundedButton addItemButton = new RoundedButton("Add Item", "#004e54", "#f3fffb");

    private JTable jtable;
    private DefaultTableModel tableModel;
    DefaultTableCellRenderer centerRenderer;

    // To prevent saving table to text file upon loading
    boolean loading = false; 

    private String userID;

    /**
     * Constructor for InventoryUI.
     * Sets up and adds GUI components
     */
    public InventoryUI(String userID) {
        super("2IRR00_Group_Project/src/main/resources/bg3.PNG");

        this.userID = userID;

        screenWidth = 400;
        screenHeight = 750;

        setPreferredSize(new Dimension(screenWidth, screenHeight));
        setBackground(Color.WHITE);
        setFocusable(true); // Only needed if keyboard inputs are going to be used
        setLayout(null);

        HomeBar homeBar = new HomeBar();
        homeBar.setBounds(0, 700, 400, 60);
        add(homeBar);

        // Table column names
        String[] columnNames = { "Item", "Quantity", "Expiration Date", "Near Expiry?" };
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 1; // Make it so only "Quantity" column is editable
            }
        };

        // Action listener that saves any changes in the table to Inventory.txt
        tableModel.addTableModelListener(e -> {
            if (!loading) {
                saveToFile("2IRR00_Group_Project/src/main/resources/Inventory.txt", userID);
            } 
        });
             

        jtable = new JTable(tableModel);

        loadFromFile("2IRR00_Group_Project/src/main/resources/Inventory.txt", userID);
        
        // Add buttons to GUI
        add(signOutButton);
        add(addItemButton);

        // Create a center-aligned cell renderer
        centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);

        // Set components after screenWidth and screenHeight are defined
        setComponents();

        addItemButton.addActionListener(e -> {
            showAddItemDialog(); });

        signOutButton.addActionListener(this);
    }

    private void setComponents() {

        // JTable
        jtable.setPreferredScrollableViewportSize(new Dimension(360, 300));
        jtable.setFillsViewportHeight(true);

        // Create and render add/subtract/delete buttons for quantity column
        jtable.getColumnModel().getColumn(1).setCellRenderer(new QuantityCellRenderer());
        jtable.getColumnModel().getColumn(1).setCellEditor(new QuantityCellEditor(jtable));

        // Center-align the other columns
        jtable.getColumnModel().getColumn(0).setCellRenderer(centerRenderer); 
        jtable.getColumnModel().getColumn(2).setCellRenderer(centerRenderer); 
        jtable.getColumnModel().getColumn(3).setCellRenderer(centerRenderer); 

        // Set column widths so all buttons/text in the columns have space to appear
        TableColumn quantityColumn = jtable.getColumnModel().getColumn(1);
        quantityColumn.setPreferredWidth(52);
        quantityColumn.setMinWidth(52);
        

        TableColumn expirationDateColumn = jtable.getColumnModel().getColumn(2);
        expirationDateColumn.setPreferredWidth(82);
        expirationDateColumn.setMinWidth(82);

        TableColumn nearExpiryColumn = jtable.getColumnModel().getColumn(3);
        nearExpiryColumn.setPreferredWidth(110);
        nearExpiryColumn.setMinWidth(110);

        // Wrap jtable in JScrollPane
        JScrollPane scrollPane = new JScrollPane(jtable);
        scrollPane.setBounds(20, 80, 360, 300); // Adjust as needed
        add(scrollPane);


        // signOutButton
        signOutButton.setBounds(280, 20, 100, 35); // Top right position
        signOutButton.setVisible(true);

        //addItemButton
        addItemButton.setBounds(120, 400, 160, 40);
        //addItemButton.setText("Add Item");
        addItemButton.setVisible(true);    
    }

    // Create popup menu asking for item name and expiration date
    private void showAddItemDialog() {
        JTextField itemNameField = new JTextField(10);

        // Date picker using JSpinner
        SpinnerDateModel dateModel = new SpinnerDateModel();
        JSpinner dateSpinner = new JSpinner(dateModel);
        JSpinner.DateEditor dateEditor = new JSpinner.DateEditor(dateSpinner, "yyyy-MM-dd");
        dateSpinner.setEditor(dateEditor);

        // Temporary popup panel
        JPanel panel = new JPanel();
        panel.add(new JLabel("Item Name:"));
        panel.add(itemNameField);
        panel.add(new JLabel("Expiration Date:"));
        panel.add(dateSpinner);

        // "Ok" / "Cancel" buttons
        int result = JOptionPane.showConfirmDialog(null, panel,
                "Add Inventory Item", JOptionPane.OK_CANCEL_OPTION);

        // Ok pressed-> set item name
        if (result == JOptionPane.OK_OPTION) {
            String itemName = itemNameField.getText().trim();

            Date selectedDate = (Date) dateSpinner.getValue();

            // Convert java.util.Date to java.time.LocalDate for access to date comparison methods
            LocalDate expDate = 
                selectedDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            
            if (!itemName.isEmpty()) {
                addItem(itemName, expDate, userID);
            }
        }
    }

    /**
     * Adds a row with 4 columns: item name, quantity (default 1),
     * expirationDate, and expiry status to the table model.
     * @param itemName name of item added (e.g. "milk")
     * @param expirationDate expiration date of item added, down to day
     */
    public void addItem(String itemName, LocalDate expirationDate, String currentUserID) {
        boolean found = false;
        int foundLine = 0;
        boolean differentDates = false;

        LocalDate today = LocalDate.now();

        // Check if the item is already in the table by iterating through rows
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            String existingItem = tableModel.getValueAt(i, 0).toString().trim();
            if (existingItem.equalsIgnoreCase(itemName)) {
                found = true;
                foundLine = i;

                // If item exists, increase quantity by 1 (Max 99) 
                // instead of adding a new row if the exp dates are equal
                // If not, don't increase quantity, add a new row later

                // Compare expiration dates of existing and new item
                LocalDate dateAtTable = (LocalDate) tableModel.getValueAt(foundLine, 2);
                differentDates = !(expirationDate.equals(dateAtTable));

                if (!differentDates) {
                    int currentQty = (int) tableModel.getValueAt(i, 1);
                    tableModel.setValueAt(Math.min(currentQty + 1, 99), i, 1);
                }
                break;
            }
        }

        // "Near expiry" if expiration date is closer than 5 days
        String nearExpiryStatus = expirationDate.isBefore(today) ? "⚠ EXPIRED ⚠"
                : (!expirationDate.isAfter(today.plusDays(5)) ? "⚠ NEAR EXPIRY ⚠" : "No");

        if (!found || differentDates) {
            tableModel.addRow(new Object[] { itemName, 1, expirationDate, nearExpiryStatus });
        }
    }

    /**
     * Load saved table data from Inventory.txt.
     * Every line in Inventory.txt is a row on the table.
     * Data in the file is formatted to split column data with commas.
     * @param relFilePath relative path of file read/loaded from.
     * @param currentUserID userID of currently logged in user
     * file path parameter allows different files than Inventory.txt to be used for testing.
     */
    private void loadFromFile(String relFilePath, String currentUserID) {
        loading = true;
        try (BufferedReader reader = new BufferedReader(new FileReader(relFilePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Split different columns' data with commas
                // Also add userID at the start of each line
                String[] parts = line.split(",", -1);
                if (parts.length == 5 && parts[0].equals(currentUserID)) {
                    String itemName = parts[1];
                    int quantity = Integer.parseInt(parts[2]);
                    LocalDate expirationDate = LocalDate.parse(parts[3]);
                    String nearExpiry = parts[4]; 

                    // Add this row to the table
                    tableModel.addRow(new Object[]{itemName, quantity, expirationDate, nearExpiry});
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        loading = false;
    }

    /**
     * Save data from the tableModel into Inventory.txt.
     * Every line in Inventory.txt is a row on the table.
     * Data in the file is formatted to split column data with commas.
     * @param relFilePath relative path of file written/saved to.
     * @param currentUserID userID of currently logged in user
     * file path parameter allows different files than Inventory.txt to be used for testing.
     */
    private void saveToFile(String relFilePath, String currentUserID) {
        List<String> updatedLines = new ArrayList<>();
            
        try (BufferedReader reader = new BufferedReader(new FileReader(relFilePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Add to list only other users' lines / erroneous lines
                String[] parts = line.split(",", -1);
                if (parts.length != 5 || !parts[0].equals(currentUserID)) {
                    updatedLines.add(line);
                }
            }
        } catch (IOException e)  {
            e.printStackTrace();
        }
            
        // Also add current user's updated inventory lines to list by iterating
        // through rows of the table and adding each row formatted with commas into list
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            String itemName = tableModel.getValueAt(i, 0).toString();
            int quantity = (int) tableModel.getValueAt(i, 1);
            String expirationDate = tableModel.getValueAt(i, 2).toString();
            String nearExpiry = tableModel.getValueAt(i, 3).toString();
            updatedLines.add(currentUserID + "," + itemName + ","
                 + quantity + "," + expirationDate + "," 
                + nearExpiry);
        }

        // Now overrite the file with everything in updatedLines
        // So the only change is current user's old lines are replaced with the updated ones,
        // other users' data is removed and readded without change.
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(relFilePath))) {
            for (String line : updatedLines) {
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Allows manually adding rows to the jtable from outside the class,
     * by adding the row to Inventory.txt before the next loadFromFile.
     * @param itemName name of the item to be added
     * @param quantity quantity of item to be added
     * @param relFilePath relative path of the file which lines are added to.
     * file path parameter allows different files than Inventory.txt to be used for testing.
     *  */ 
    public static synchronized void addItemToFile(String itemName, int quantity, String relFilePath, String currentUserID) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(relFilePath, true))) {
            // Allows adding a row to pantry from outside InventoryUI
            // Use today as a placeholder expiration date since groceryList doesnt have exp dates
            writer.write(currentUserID + "," + itemName + "," + quantity + "," 
                + LocalDate.now() + "," + "No date given"); 
            // would be nice if date column was editable after adding, but no time
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * When signout button is pressed, a popup menu asks for confirmation.
     * If confirmed, loadLoginPage is called, user is sent back to login.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == signOutButton) { 
            int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to sign out?",
                "Confirm Action",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
            );

            if (choice == JOptionPane.YES_OPTION) {
                App.loadLoginPage();
            }
        }
    }

    /**
     * Gets table model of inventoryUI object.
     * for testing
     * @return table model of this instance
     */
    public DefaultTableModel getTableModel() {
        return this.tableModel;
    }

    public void clearInventory() {
        tableModel.setRowCount(0);
    }
}


