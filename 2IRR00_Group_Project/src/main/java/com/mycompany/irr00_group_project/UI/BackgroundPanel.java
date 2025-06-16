package com.mycompany.irr00_group_project.UI;

import javax.swing.*;
import java.awt.*;


public class BackgroundPanel extends JPanel {
    
    private final Image backgroundImage;

    public BackgroundPanel(String imagePath) {
        this.backgroundImage = new ImageIcon(imagePath).getImage();
        setLayout(null); 
        setPreferredSize(new Dimension(400, 750)); 
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
    }
}
