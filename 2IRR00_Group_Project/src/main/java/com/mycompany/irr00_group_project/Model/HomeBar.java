package com.mycompany.irr00_group_project.Model;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JPanel;

import com.mycompany.irr00_group_project.App;
import com.mycompany.irr00_group_project.UI.RoundedButton;

public class HomeBar extends JPanel {

    public HomeBar() {

        setLayout(new FlowLayout(FlowLayout.CENTER, 30, 10));
        setPreferredSize(new Dimension(400, 50));
        setBackground(Color.decode("#004e54"));


        // // Added for testing
        // RoundedButton loginButton = new RoundedButton("Login", "#6cceac");
        // loginButton.setForeground(Color.decode("#002C36"));
        // loginButton.setPreferredSize(new Dimension(110, 30));

        RoundedButton groceryButton = new RoundedButton("Groceries", "#6cceac", "#002c36");
        groceryButton.setForeground(Color.decode("#002C36"));
        groceryButton.setPreferredSize(new Dimension(150, 30));

        RoundedButton pantryButton = new RoundedButton("Pantry", "#6cceac", "#002c36");
        pantryButton.setForeground(Color.decode("#002C36"));
        pantryButton.setPreferredSize(new Dimension(150, 30));

        // add(oginButton);
        add(groceryButton);
        add(pantryButton);

        groceryButton.addActionListener(e -> App.loadGroceryListPage());

        // For testing
        // loginButton.addActionListener(e -> App.loadLoginPage());

        pantryButton.addActionListener(e -> App.loadPantryPage());

    }

}