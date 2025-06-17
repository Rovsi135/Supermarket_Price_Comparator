package com.mycompany.irr00_group_project.UI;

import java.awt.Component;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.table.TableCellRenderer;

/**
 * Visual-only cell renderer for displaying quantity controls in a JTable cell.
 *
 * This renderer shows a quantity value flanked by minus ("-"), plus ("+"), and
 * delete ("x") buttons to create a consistent UI appearance with
 * {@link QuantityCellEditor},
 * but without allowing user interaction. The buttons here are purely
 * decorative.
 *
 * Implements {@link TableCellRenderer} to define how the cell is rendered.
 */
public class QuantityCellRenderer extends JPanel implements TableCellRenderer {

    // these components are there to show and visualize, but they are not actually
    // clickable
    private final JButton minus = new JButton("-");
    private final JLabel quantityLabel = new JLabel();
    private final JButton plus = new JButton("+");
    private final JButton delete = new JButton("x");

    /**
     * Constructs the QuantityCellRenderer with layout and visual elements.
     * Components are arranged horizontally with spacing, and the panel is set to be
     * opaque.
     */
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

