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


        // Set components after screenWidth and screenHeight are defined
        setComponents();

    }

    private void setComponents() {

        // JTable
        jtable.setPreferredScrollableViewportSize(new Dimension(300, 400));
        jtable.setFillsViewportHeight(true);

        jtable.getColumnModel().getColumn(1).setCellRenderer(new QuantityCellRenderer());
        jtable.getColumnModel().getColumn(1).setCellEditor(new QuantityCellEditor(jtable));

        // signOutButton:
        signOutButton.setBounds(screenWidth / 3, 0,
            screenWidth / 3, screenHeight / 5);
        signOutButton.setText("Sign Out"); // TODO: Should be no text, backward arrow icon
        signOutButton.setVisible(true);

        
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
