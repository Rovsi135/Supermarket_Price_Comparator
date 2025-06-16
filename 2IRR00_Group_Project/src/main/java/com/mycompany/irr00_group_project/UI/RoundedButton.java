package com.mycompany.irr00_group_project.UI;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class RoundedButton extends JButton {
    private Color backgroundColor;

    public RoundedButton(String text, String color) {
        super(text);

        // Convert hex string to Color
        this.backgroundColor = Color.decode(color);

        // Font (Montserrat or fallback)
        setFont(customFont().deriveFont(Font.BOLD, 13f));

        // Style
        setForeground(Color.WHITE);
        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setOpaque(false);
        setPreferredSize(new Dimension(200, 45));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(backgroundColor);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), getHeight(), getHeight());

        super.paintComponent(g2);
        g2.dispose();
    }

    private static Font customFont() {
        try {
            return Font.createFont(Font.TRUETYPE_FONT, new File(
                "2IRR00_Group_Project\\src\\main\\java\\com\\resources\\MontserratAlternates-Medium.ttf"));
        } catch (Exception e) {
            return new Font("SansSerif", Font.BOLD, 12); // fallback
        }
    }
}
