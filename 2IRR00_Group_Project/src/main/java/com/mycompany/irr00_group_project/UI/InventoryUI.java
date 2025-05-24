package com.mycompany.irr00_group_project.UI;

import java.awt.Color;
import java.awt.Dimension;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class InventoryUI extends JPanel implements ActionListener {

   
    
    // TODO: add buttons to see item details/interact with items

    public InventoryUI() {
        this.setPreferredSize(new Dimension(768, 576));
        this.setBackground(Color.WHITE);
        this.setFocusable(true); // Only needed if keyboard inputs are going to be used
        this.setLayout(null);
        
    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }
}
