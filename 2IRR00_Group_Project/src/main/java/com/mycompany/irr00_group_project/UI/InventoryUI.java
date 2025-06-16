package com.mycompany.irr00_group_project.UI;

import java.awt.Color;
import java.awt.Dimension;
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
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableColumn;

import com.mycompany.irr00_group_project.App;

public class InventoryUI extends JPanel implements ActionListener {

   private int screenWidth;
   private int screenHeight;
    
    private JButton signOutButton = new JButton(); // To go to login page
    private JButton addItemButton = new JButton();

    private JTable jtable;
    private DefaultTableModel tableModel;


    public InventoryUI() {
        setPreferredSize(new Dimension(768, 576));
        setBackground(Color.WHITE);
        setFocusable(true); // Only needed if keyboard inputs are going to be used
        setLayout(null);

       

        // Table column names
        String[] columnNames = {"Item", "Quantity", "Expiration Date", "Near Expiry"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 1; // Make it so only "Quantity" column is editable
            }
        };

        jtable = new JTable(tableModel);

        // Create a center-aligned cell renderer
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);

        // Center-align all columns except for quantity
        // For some reason doesn't work inside setComponents()
        jtable.getColumnModel().getColumn(0).setCellRenderer(centerRenderer); 
        jtable.getColumnModel().getColumn(2).setCellRenderer(centerRenderer); 
        jtable.getColumnModel().getColumn(3).setCellRenderer(centerRenderer); 
        
        screenWidth = 768;
        screenHeight = 576;

        // Add buttons to GUI
        add(signOutButton);
        add(addItemButton);

        // Set components after screenWidth and screenHeight are defined
        setComponents();

        addItemButton.addActionListener(e -> showAddItemDialog());
        signOutButton.addActionListener(e -> App.loadLoginPage());
    }

    private void setComponents() {

        // JTable
        jtable.setPreferredScrollableViewportSize(new Dimension(400, 400));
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
        scrollPane.setBounds(50, 100, 400, 300); // Adjust as needed
        add(scrollPane);

        // signOutButton
        signOutButton.setBounds(screenWidth / 3, 0, screenWidth / 4, screenHeight / 7);
        signOutButton.setText("Sign Out"); 
        signOutButton.setVisible(true);

        //addItemButton
        addItemButton.setBounds(500, 100, 120, 30);
        addItemButton.setText("Add Item");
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

            if (!itemName.isEmpty()) {
                
                boolean found = false;
                int foundLine = 0;
                boolean differentDates = false;

                Date selectedDate = (Date) dateSpinner.getValue();

                // Convert java.util.Date to java.time.LocalDate for access to date comparison methods
                LocalDate expDate = selectedDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
                LocalDate today = LocalDate.now();

                // Check if the item is already in the table by iterating through rows
                for (int i = 0; i < tableModel.getRowCount(); i++) {
                    String existingItem = tableModel.getValueAt(i, 0).toString().trim();
                    if (existingItem.equalsIgnoreCase(itemName)) {
                        found = true;
                        foundLine = i;

                        // If item exists, increase quantity by 1 (Max 99) instead of adding a new row if the exp dates are equal
                        // If not, don't increase quantity, add a new row later

                        // Compare expiration dates of existing and new item
                        LocalDate dateAtTable = (LocalDate) tableModel.getValueAt(foundLine, 2);
                        differentDates = !(expDate.equals(dateAtTable));
                       
                        if (!differentDates) {
                            int currentQty = (int) tableModel.getValueAt(i, 1);
                            tableModel.setValueAt(Math.min(currentQty + 1, 99), i, 1);
                        }
                        break;
                    }
                }

                // "Near expiry" if expiration date is closer than 5 days
                String nearExpiryStatus = expDate.isBefore(today) ? "⚠ EXPIRED ⚠" :
                         (!expDate.isAfter(today.plusDays(5)) ? "⚠ NEAR EXPIRY ⚠" : "No");

                if (!found || differentDates) {
                    tableModel.addRow(new Object[]{ itemName, 1, expDate, nearExpiryStatus }); 
                    
                   
                        
                    
                }
            }
        }
    }



    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == signOutButton) {
            // sign out, go back to login/signup
            // TODO: add double check pop up: "Are you sure you want to sign out?"
            App.loadLoginPage();
        }
    }
}
