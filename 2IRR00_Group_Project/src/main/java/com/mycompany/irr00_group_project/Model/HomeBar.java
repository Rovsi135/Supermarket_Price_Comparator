package com.mycompany.irr00_group_project.Model;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;

import javax.swing.JPanel;

import com.mycompany.irr00_group_project.App;
import com.mycompany.irr00_group_project.UI.RoundedButton;

/**
 * HomeBar class is used in the grocery and pantry panels as a menu.
 * It allows users to switch between panels using buttons.
 */
public class HomeBar extends JPanel {

    /**
     * Constructs a HomeBar with buttons that navigate between the
     * Grocery and Pantry pages of the application.
     */
    public HomeBar() {

        // Set the layout to FlowLayout with centered alignment and spacing
        setLayout(new FlowLayout(FlowLayout.CENTER, 30, 10));

        // Set a fixed preferred size for the HomeBar
        setPreferredSize(new Dimension(400, 50));

        // Set the background color of the bar
        setBackground(Color.decode("#004e54"));

        // Create a "Groceries" button with custom colors and styling
        RoundedButton groceryButton = new RoundedButton("Groceries", "#6cceac", "#002c36");
        groceryButton.setForeground(Color.decode("#002C36")); // Text color
        groceryButton.setPreferredSize(new Dimension(150, 30)); // Size of the button

        // Create a "Pantry" button with the same styling
        RoundedButton pantryButton = new RoundedButton("Pantry", "#6cceac", "#002c36");
        pantryButton.setForeground(Color.decode("#002C36")); // Text color
        pantryButton.setPreferredSize(new Dimension(150, 30)); // Size of the button

        // Add the buttons to the panel
        add(groceryButton);
        add(pantryButton);

        // Define the action for the grocery button to load the Grocery List page
        groceryButton.addActionListener(e -> App.loadGroceryListPage());

        // Define the action for the pantry button to load the Pantry page
        pantryButton.addActionListener(e -> App.loadPantryPage());
    }
}
