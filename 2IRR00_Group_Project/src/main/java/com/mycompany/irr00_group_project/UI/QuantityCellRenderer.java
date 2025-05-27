// Step 1: QuantityCellRenderer.java
package com.mycompany.irr00_group_project.UI;

import java.awt.Component;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.table.TableCellRenderer;

//this class is for visual only

public class QuantityCellRenderer extends JPanel implements TableCellRenderer {

    // these components are there to show and visualize, but they are not actually
    // clickable
    private final JButton minus = new JButton("-");
    private final JLabel quantityLabel = new JLabel();
    private final JButton plus = new JButton("+");
    private final JButton delete = new JButton("x");

    // this is the constructor
    // ensures that the buttons and quantity appear side by side
    // setOpaque is for background
    public QuantityCellRenderer() {
        setLayout(new BoxLayout(this, BoxLayout.X_AXIS));
        add(minus);
        add(quantityLabel);
        add(plus);
        add(Box.createHorizontalGlue());
        add(delete);

        setOpaque(true);
    }

    // called for each row in the quantity column
    // it is given the quantity value and displays it

    // Object value: the actual quantity data of the cell
    // boolean isSelected: the row is selected
    // boolean hasFocus: the specific cell is focused

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,
            boolean isSelected, boolean hasFocus,
            int row, int column) {
        quantityLabel.setText(" " + value.toString() + " ");
        return this;
    }
}
