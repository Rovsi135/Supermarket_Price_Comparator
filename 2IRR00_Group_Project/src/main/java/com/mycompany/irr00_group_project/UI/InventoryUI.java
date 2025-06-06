package com.mycompany.irr00_group_project.UI;
import com.mycompany.irr00_group_project.App;

import java.awt.Color;
import java.awt.Dimension;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class InventoryUI extends JPanel implements ActionListener {



   private int screenWidth;
   private int screenHeight;
    
    private JButton signOutButton = new JButton(); // To go to login page
    private JButton increaseButton = new JButton(); // To increase item quantity
    private JButton decreaseButton = new JButton(); // To decrease item quantity
    private JButton newItemButton = new JButton(); // To add a new item to pantry
    private JButton deleteButton = new JButton(); // To remove item from pantry

    private JTable jtable;
    private DefaultTableModel tableModel;


    public InventoryUI() {
        setPreferredSize(new Dimension(768, 576));
        setBackground(Color.WHITE);
        setFocusable(true); // Only needed if keyboard inputs are going to be used
        setLayout(null);

        // Table column names
        String[] columnNames = {"Item", "Quantity"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 1; // Make it so only "Quantity" column is editable
            }
        };

        jtable = new JTable(tableModel);
        

        



        screenWidth = 768;
        screenHeight = 576;

        // Add buttons to GUI
        add(signOutButton);
        add(increaseButton);
        add(decreaseButton);
        add(newItemButton);
        add(deleteButton);

        // Set components after screenWidth and screenHeight are defined
        setComponents();

    }

    private void setComponents() {

        // JTable
        jtable.setPreferredScrollableViewportSize(new Dimension(300, 400));
        jtable.setFillsViewportHeight(true);

        jtable.getColumnModel().getColumn(1).setCellRenderer(new QuantityCellRenderer());
        // jtable.getColumnModel().getColumn(1).setCellEditor(new QuantityCellEditor(jtable));

        // signOutButton:
        signOutButton.setBounds(screenWidth / 3, 0,
            screenWidth / 3, screenHeight / 5);
        signOutButton.setText("Sign Out"); // TODO: Should be no text, backward arrow icon
        signOutButton.setVisible(true);

        // increaseButton:
        increaseButton.setBounds(screenWidth / 3, screenHeight / 5,
                screenWidth / 3, screenHeight / 5);
        increaseButton.setText("+");
        increaseButton.setVisible(true);

        // decreaseButton:
        decreaseButton.setBounds(screenWidth / 3, (screenHeight / 5) * 2,
               screenWidth / 3, screenHeight / 5);
        decreaseButton.setText("-");
        decreaseButton.setVisible(true);

        // newItemButton:
        newItemButton.setBounds(screenWidth / 3, (screenHeight / 5) * 3,
                screenWidth / 3, screenHeight / 5);
        newItemButton.setText("New");
        newItemButton.setVisible(true);

        // deleteButton:
        deleteButton.setBounds(screenWidth / 3, (screenHeight / 5) * 4,
                screenWidth / 3, screenHeight / 5);
        deleteButton.setText("X");
        deleteButton.setVisible(true);
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == increaseButton) {
            // Get item that is increased, increase counter
        }

        if (e.getSource() == decreaseButton) {
            // Get item that is decreased, decrease counter
        }

        if (e.getSource() == newItemButton) {
            // Add new item to table (inventory)
        }

        if (e.getSource() == deleteButton) {
            // Remove item
        }

        if (e.getSource() == signOutButton) {
            // sign out, go back to login/signup
            // TODO: add double check pop up: "Are you sure you want to sign out?"
            App.loadLoginPage();
        }
    }
}
