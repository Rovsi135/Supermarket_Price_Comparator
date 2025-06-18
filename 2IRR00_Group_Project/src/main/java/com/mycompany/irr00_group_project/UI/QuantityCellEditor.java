package com.mycompany.irr00_group_project.UI;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.Insets;

import javax.swing.AbstractCellEditor;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.table.TableCellEditor;

/**
 * QuantityCellEditor provides a custom interactive editor for table cells
 * representing item quantities in a JTable. Users can increase, decrease,
 * or delete items directly within the cell.
 */
public class QuantityCellEditor extends AbstractCellEditor implements TableCellEditor {

    // actually clickable components
    private final JPanel panel = new JPanel();
    private final JButton minus = new JButton("-");
    private final JButton plus = new JButton("+");
    private final JLabel quantityLabel = new JLabel();
    private final JButton delete = new JButton("x");

    private int quantity = 1;
    private int editingRow;
    private final JTable table;

    /**
     * Constructs a QuantityCellEditor for the given JTable.
     *
     * @param table the JTable to which this editor is attached
     */
    public QuantityCellEditor(JTable table) {
        this.table = table;

        // Button width is specifically reduced to make space in the pantry table
        int buttonWidth = 25;
        int buttonHeight = 20;

        Insets compactMargin = new Insets(1, 2, 1, 2);
        minus.setMargin(compactMargin);
        plus.setMargin(compactMargin);
        delete.setMargin(compactMargin);

        minus.setPreferredSize(new Dimension(buttonWidth, buttonHeight));
        plus.setPreferredSize(new Dimension(buttonWidth, buttonHeight));
        delete.setPreferredSize(new Dimension(buttonWidth, buttonHeight));

        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
        panel.add(minus);
        panel.add(quantityLabel);
        panel.add(plus);
        panel.add(Box.createHorizontalGlue());
        panel.add(delete);

        minus.addActionListener(e -> {
            if (quantity > 1) {
                quantity--;
                updateTable();
            }
        });

        plus.addActionListener(e -> {
            if (quantity < 99) {
                quantity++;
                updateTable();

            } else if (quantity == 99) {
                String quantityMaxNotify = "Maximum quantity reached";
                JOptionPane.showMessageDialog(panel, quantityMaxNotify);
            }
        });

        delete.addActionListener(e -> {
            fireEditingStopped(); 
            
            // this method is pulled from AbstractCellEditor
            int selectedRow = table.getSelectedRow();
            if (selectedRow != -1) {
                ((javax.swing.table.DefaultTableModel) table.getModel()).removeRow(editingRow);
                table.revalidate();
                table.repaint();

            } else {
                JOptionPane.showMessageDialog(panel, "Please select an item to delete.");
            }
        });

    }

    /** Updates the quantity back into the table model
    * the 1 is for column index 1 (quantity column).
    */ 
    private void updateTable() {
        quantityLabel.setText(" " + quantity + " ");
        table.setValueAt(quantity, editingRow, 1);
    }

    // Called when editing stops
    @Override
    public Object getCellEditorValue() {
        return quantity;
    }

    // this method gets called when the quantity cell is getting edited
    @Override
    public Component getTableCellEditorComponent(JTable table, Object value,
            boolean isSelected, int row, int column) {

        // Table stores cell values as Object so we turn it to int to be able to do math
        this.quantity = (int) value;
        this.editingRow = row;
        quantityLabel.setText(" " + quantity + " ");
        return panel;
    }
}
