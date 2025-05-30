package com.mycompany.irr00_group_project.UI;

import java.awt.Component;

import javax.swing.AbstractCellEditor;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.table.TableCellEditor;

//this class takes over when cell is being edited
//it is what lets the user actually interact with what is being shown
//when the user clicks the quantity cell, the renderer is replaced with the editor

// AbstractCellEditor gives default logic for stopping and cancelling editing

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

    // We keep a reference to the JTable so that when the user clicks "+" or "-",
    // we can immediately update the quantity value in the correct row of the table
    // model.
    // Without this reference, we wouldn't know which table or which row to update.
    public QuantityCellEditor(JTable table) {
        this.table = table;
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
            fireEditingStopped(); // without this the quantity panel is still visible
            // this method is pulled from AbstractCellEditor
            int selectedRow = table.getSelectedRow();
            if (selectedRow != -1) {
                ((javax.swing.table.DefaultTableModel) table.getModel()).removeRow(editingRow);
                table.revalidate(); // force "refresh"
                table.repaint();

            } else {
                JOptionPane.showMessageDialog(panel, "Please select an item to delete.");
            }
        });

    }

    // updates the quantity back into the table model
    // the 1 is for column index 1 (quantity column)
    private void updateTable() {
        quantityLabel.setText(" " + quantity + " ");
        table.setValueAt(quantity, editingRow, 1);
    }

    // called when editing stops
    @Override
    public Object getCellEditorValue() {
        return quantity;
    }

    // this method gets called when the quantity cell is getting edited

    @Override
    public Component getTableCellEditorComponent(JTable table, Object value,
            boolean isSelected, int row, int column) {

        // table stores cell values as Object so we turn it to int to be able to do math
        this.quantity = (int) value;
        this.editingRow = row;
        quantityLabel.setText(" " + quantity + " ");
        return panel;
    }
}
