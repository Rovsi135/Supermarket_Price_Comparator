package com.mycompany.irr00_group_project.UI;

<<<<<<< HEAD
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileWriter;
import java.io.IOException;

public class InventoryUI extends JPanel implements ActionListener {

    public InventoryUI() {

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        
    }
=======
import java.awt.Color;
import java.awt.Dimension;
>>>>>>> Pantry

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class InventoryUI extends JPanel implements ActionListener {



   private int screenWidth;
   private int screenHeight;
    
    private JButton homeButton = new JButton(); // To go to home page
    private JButton increaseButton = new JButton(); // To increase item quantity
    private JButton decreaseButton = new JButton(); // To decrease item quantity
    private JButton newItemButton = new JButton(); // To add a new item to pantry
    private JButton deleteButton = new JButton(); // To remove item from pantry


    public InventoryUI() {
        setPreferredSize(new Dimension(768, 576));
        setBackground(Color.WHITE);
        setFocusable(true); // Only needed if keyboard inputs are going to be used
        setLayout(null);

        screenWidth = 768;
        screenHeight = 576;

        // Add buttons to GUI
        add(homeButton);
        add(increaseButton);
        add(decreaseButton);
        add(newItemButton);
        add(deleteButton);

        // Set components after screenWidth and screenHeight are defined
        setComponents();

    }

    private void setComponents() {

        // homeButton:
        homeButton.setBounds(screenWidth / 3, 0,
            screenWidth / 3, screenHeight / 5);
        homeButton.setText("Home"); // TODO: Should be no text, add house icon
        homeButton.setVisible(true);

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

        if (e.getSource() == homeButton) {
            // Go home
        }
    }
}
