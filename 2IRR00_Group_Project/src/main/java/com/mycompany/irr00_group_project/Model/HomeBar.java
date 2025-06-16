package com.mycompany.irr00_group_project.Model;

import java.awt.Dimension;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JPanel;

import com.mycompany.irr00_group_project.App;

public class HomeBar extends JPanel {

    public HomeBar() {

        setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));
        setPreferredSize(new Dimension(400, 50));

        // Added for testing
        JButton loginButton = new JButton("Login");

        JButton groceryButton = new JButton("Grocery List");

        // Does not have action listener yet
        JButton pantryButton = new JButton("Pantry Page");

        add(loginButton);
        add(groceryButton);
        add(pantryButton);

        groceryButton.addActionListener(e -> App.loadGroceryListPage());

        // For testing
        loginButton.addActionListener(e -> App.loadLoginPage());

        pantryButton.addActionListener(e -> App.loadPantryPage());

    }

}
