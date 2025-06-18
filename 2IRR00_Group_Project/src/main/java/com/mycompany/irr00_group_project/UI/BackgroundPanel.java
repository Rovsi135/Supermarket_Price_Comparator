package com.mycompany.irr00_group_project.UI;

import javax.swing.*;
import java.awt.*;

/**
 * A custom JPanel that displays a background image used for styling app pages. 
 */
public class BackgroundPanel extends JPanel {
    
    private final Image backgroundImage;


    /**
     * Constructs a BackgroundPanel with a given image path.
     *
     * @param imagePath the path to the image file used as the background
     */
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
