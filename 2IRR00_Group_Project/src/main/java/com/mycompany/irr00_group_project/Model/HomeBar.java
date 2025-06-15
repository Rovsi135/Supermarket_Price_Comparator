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

        JButton groceryButton = new JButton("Grocery Page");

        // Does not have action listener yet
        JButton pantryButton = new JButton("Pantry Page");

        // Added for testing
        JButton loginButton = new JButton("Login");

        add(groceryButton);
        add(pantryButton);
        add(loginButton);

        groceryButton.addActionListener(e -> App.loadGroceryListPage());

        // For testing
        loginButton.addActionListener(e -> App.loadLoginPage());

    }

}
