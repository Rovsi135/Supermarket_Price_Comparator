package com.mycompany.irr00_group_project.UI;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class HomePageUI extends JPanel implements ActionListener {

    private JButton groceryUIButton;
    private JButton inventoryUIButton;
    private JLabel title;

    private int screenWidth;
    private int screenHeight;

    public HomePageUI(int screenWidthRec, int screenHeightRec) {
        this.screenHeight = screenHeightRec;
        this.screenWidth = screenWidthRec;
        setComponents();
    }

    private void setComponents() {
        // GroceryUIButton:
        groceryUIButton.setBounds(screenWidth * (1 / 3), screenWidth * (4 / 5),
                screenWidth * (1 / 3), screenWidth * (1 / 5));
        groceryUIButton.setText("Create Optimal Grocery List");
        groceryUIButton.setVisible(true);

        // inventoryUIButton:
        inventoryUIButton.setBounds(screenWidth * (1 / 3), screenWidth * (2 / 5),
                screenWidth * (1 / 3), screenWidth * (1 / 5));
        inventoryUIButton.setText("Create Optimal Grocery List");
        inventoryUIButton.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }
}
