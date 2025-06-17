package com.mycompany.irr00_group_project.UI;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

import javax.swing.JButton;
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

public class InventoryUI extends BackgroundPanel implements ActionListener {

    private int screenWidth;
    private int screenHeight;
    
    private RoundedButton signOutButton = new RoundedButton("Sign Out", "#004e54", "#f3fffb"); 
    private RoundedButton addItemButton = new RoundedButton("Add Item", "#004e54", "#f3fffb");

    private JTable jtable;
    private DefaultTableModel tableModel;

    public InventoryUI() {

        super("2IRR00_Group_Project\\src\\main\\java\\com\\resources\\bg3.PNG");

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
        String[] columnNames = { "Item", "Quantity", "Expiration Date", "Near Expiry" };
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 1; // Make it so only "Quantity" column is editable
            }
        };

        jtable = new JTable(tableModel);
        
        // Add buttons to GUI
        add(signOutButton);
        add(addItemButton);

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

        // Create and render add/subtract/delete buttons for items
        jtable.getColumnModel().getColumn(1).setCellRenderer(new QuantityCellRenderer());
        jtable.getColumnModel().getColumn(1).setCellEditor(new QuantityCellEditor(jtable));

        // Set column widths so all buttons/text in the columns have space to appear
        TableColumn quantityColumn = jtable.getColumnModel().getColumn(1);
        quantityColumn.setPreferredWidth(134);
        quantityColumn.setMinWidth(134);

        TableColumn expirationDateColumn = jtable.getColumnModel().getColumn(2);
        expirationDateColumn.setPreferredWidth(96);
        expirationDateColumn.setMinWidth(96);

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
            LocalDate expDate = selectedDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            
            if (!itemName.isEmpty()) {
                addItem(itemName, expDate);
            }
        }
    }

    public void addItem(String itemName, LocalDate expirationDate) {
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
                : (!expirationDate.isAfter(expirationDate.plusDays(5)) ? "⚠ NEAR EXPIRY ⚠" : "No");

        if (!found || differentDates) {
            tableModel.addRow(new Object[] { itemName, 1, expirationDate, nearExpiryStatus });

        }
    }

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
     * @return table model
     */
    public DefaultTableModel getTableModel() {
        return this.tableModel;
    }

}
