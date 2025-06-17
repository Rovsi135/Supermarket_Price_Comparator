package com.mycompany.irr00_group_project.UI;

import java.awt.Dimension;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

import com.mycompany.irr00_group_project.Controller.PriceComparisonEngine;
import com.mycompany.irr00_group_project.Model.HomeBar;
import com.mycompany.irr00_group_project.Model.Item;
import com.mycompany.irr00_group_project.Model.StoreType;
import com.mycompany.irr00_group_project.Service.ItemRepository;

public class GroceryOutputUI extends JPanel {

    private final int screenWidth = 400;
    private final int screenHeight = 750;
    private int numberOfStores;
    private final List<StoreType> storeList;

    private DefaultTableModel tableModel;
    Map<StoreType, Map<Item, Integer>> byStore;

    public GroceryOutputUI(Set<StoreType> selectedStores, Map<String, Integer> selectedGroceryList,
            ItemRepository itemRepo, PriceComparisonEngine compEngine) {

        byStore = compEngine.distributeAmongStores(
                selectedStores,
                selectedGroceryList);

        Map<Item, Integer> selectedItemsAndQuantities = convertStringToIntegerMapToItemToIntegerMap(
                selectedGroceryList,
                itemRepo.getAllItemsByName());

        this.storeList = new ArrayList<>(selectedStores);

        numberOfStores = selectedStores.size();

        setLayout(null);
        setPreferredSize(new Dimension(400, 750));
        setComponents();

    }

    private void setComponents() {
        int tableWidth = 100;
        int tableHeight = 300;
        int tableY = 50;
        int n = numberOfStores;
        int w = screenWidth;
        int h = screenHeight;

        // HomeBar at bottom
        HomeBar homeBar = new HomeBar();
        homeBar.setBounds(0, h - 50, w, 50);
        add(homeBar);

        // compute padding
        int padding = (w - n * tableWidth) / (n + 1);

        // loop to create each table
        for (int i = 0; i < n; i++) {
            JTable tbl = new JTable();
            StoreType currStoreType = storeList.get(i);
            // sets model, renderers, editors—but does NOT add any scrollPane
            configureTable(tbl, byStore.get(currStoreType));

            int x = padding + i * (tableWidth + padding);
            JScrollPane scroll = new JScrollPane(tbl);
            scroll.setBounds(x, tableY, tableWidth, tableHeight);
            add(scroll);
        }
    }

    private void configureTable(JTable jtable, Map<Item, Integer> itemsAndQuantitiesPerStore) {
        // create a fresh local model for each table
        DefaultTableModel model = new DefaultTableModel(
                new String[] { "Item", "Q", "B" }, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return col == 1 || col == 2;
            }

            @Override
            public Class<?> getColumnClass(int columnIndex) {
                switch (columnIndex) {
                    case 1:
                        return Integer.class;
                    case 2:
                        return Boolean.class;
                    default:
                        return String.class;
                }
            }
        };
        jtable.setModel(model);
        jtable.setFillsViewportHeight(true);

        // now set renderers/editors/column widths
        TableColumn qtyCol = jtable.getColumnModel().getColumn(1);
        qtyCol.setCellEditor(null);
        TableColumn boughtCol = jtable.getColumnModel().getColumn(2);
        boughtCol.setCellEditor(null);

        for (int c = 0; c < 3; c++) {
            TableColumn col = jtable.getColumnModel().getColumn(c);
            col.setPreferredWidth((c == 0) ? 50 : 25); // adjust to fit your 100px table
            col.setMinWidth(col.getPreferredWidth());
        }

        // populate rows if data exists
        for (Map.Entry<Item, Integer> entry : itemsAndQuantitiesPerStore.entrySet()) {
            String name = entry.getKey().getName();
            Integer quantity = entry.getValue();
            model.addRow(new Object[] { name, quantity, Boolean.FALSE });
        }
    }

    private Map<Item, Integer> convertStringToIntegerMapToItemToIntegerMap(
            Map<String, Integer> stringToIntMap,
            Map<String, Item> stringToItemMap) {

        Map<Item, Integer> itemToIntegerMap = new HashMap<>();

        for (Map.Entry<String, Integer> entry : stringToIntMap.entrySet()) {
            Item key = stringToItemMap.get(entry.getKey());
            int quantity = entry.getValue();
            itemToIntegerMap.put(key, quantity);
        }

        return itemToIntegerMap;
    }
}