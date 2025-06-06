package com.mycompany.irr00_group_project.UI;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

// TODO: Understand wtf this is
public class QuantityCellRenderer extends DefaultTableCellRenderer {
    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, 
    boolean isSelected, boolean hasFocus, int row, int column) {

        Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

         if (value instanceof Integer && (Integer) value < 5) {
            c.setForeground(Color.RED);
        } else {
            c.setForeground(Color.BLACK);
        }

        return c;
    }

    
}
