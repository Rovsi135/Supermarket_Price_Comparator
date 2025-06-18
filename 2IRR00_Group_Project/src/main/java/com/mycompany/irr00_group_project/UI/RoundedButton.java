package com.mycompany.irr00_group_project.UI;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.io.File;

import javax.swing.JButton;

public class RoundedButton extends JButton {
    private Color backgroundColor;
    private Color normalColor;  
    private Color hoverColor = Color.decode("#009065");              

    public RoundedButton(String text, String color, String textColor) {
        super(text);

        this.backgroundColor = Color.decode(color);
        this.normalColor = Color.decode(textColor);


        // Font (Montserrat or fallback)
        setFont(customFont().deriveFont(Font.BOLD, 13f));

        // Style
        setForeground(Color.WHITE);
        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setOpaque(false);
        setPreferredSize(new Dimension(200, 45));
        setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(backgroundColor);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), getHeight(), getHeight());

        if (getModel().isRollover()) {
            setForeground(hoverColor);
        } else {
            setForeground(normalColor);
        }


        super.paintComponent(g2);
        g2.dispose();
    }

    public static Font customFont() {
        try {
            return Font.createFont(Font.TRUETYPE_FONT, new File(
        "2IRR00_Group_Project/src/main/resources/MontserratAlternates-Medium.ttf"));
        } catch (Exception e) {
            return new Font("SansSerif", Font.BOLD, 12); // fallback
        }
    }
}
