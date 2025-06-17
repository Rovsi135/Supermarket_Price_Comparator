package com.mycompany.irr00_group_project.UI;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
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
    Map<Item, Integer> selectedItemsAndQuantities;

    public GroceryOutputUI(Set<StoreType> selectedStores, Map<String, Integer> selectedGroceryList,
            ItemRepository itemRepo, PriceComparisonEngine compEngine) {

        byStore = compEngine.distributeAmongStores(
                selectedStores,
                selectedGroceryList);

        selectedItemsAndQuantities = convertStringToIntegerMapToItemToIntegerMap(
                selectedGroceryList,
                itemRepo.getAllItemsByName());

        this.storeList = new ArrayList<>(selectedStores);

        numberOfStores = selectedStores.size();

        setLayout(null);
        setPreferredSize(new Dimension(400, 750));
        setComponents();

    }

    private void setComponents() {
        initHeaderAndStores();
        initTables();
        initTotal();
        initHomeBar();
    }

    // Header and "Stores" grouped together
    private void initHeaderAndStores() {
        // Header container
        JPanel headerPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(200, 230, 255));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
            }
        };
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setBounds(10, 10, 130, 40);
        JLabel headerLabel = new JLabel("Budgy's List");
        headerLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        headerLabel.setHorizontalAlignment(SwingConstants.LEFT);
        headerLabel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 5));
        headerPanel.add(headerLabel, BorderLayout.CENTER);
        add(headerPanel);

        // "Stores" container below header
        JPanel storesPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(200, 230, 255));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
            }
        };
        storesPanel.setLayout(new BorderLayout());
        storesPanel.setBounds(10, 75 + 200 + 50, 70, 30);
        JLabel storesLabel = new JLabel("Stores");
        storesLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        storesLabel.setHorizontalAlignment(SwingConstants.LEFT);
        storesLabel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 5));
        storesPanel.add(storesLabel, BorderLayout.CENTER);
        add(storesPanel);
    }

    // Create tables per store
    private void initTables() {
        int tableWidth = 125;
        int tableHeight = 200;
        int tableY = 75;
        int labelHeight = 20;
        int w = screenWidth;
        int n = numberOfStores;

        if (n == 0) {
            return;
        }
        int padding = (w - n * tableWidth) / (n + 1);
        // Tables at the top
        for (int i = 0; i < n; i++) {
            StoreType store = storeList.get(i);
            int x = padding + i * (tableWidth + padding);

            JLabel lbl = new JLabel(store.toString(), SwingConstants.CENTER);
            lbl.setBounds(x, tableY - labelHeight, tableWidth, labelHeight);
            add(lbl);

            JTable tbl = new JTable();
            configureTable(tbl);
            populateTopTable(store);

            JScrollPane scroll = new JScrollPane(tbl);
            scroll.setBounds(x, tableY, tableWidth, tableHeight);
            add(scroll);
        }

        // Tables at the bottom
        int tableY2 = tableY + tableHeight + 100;
        tableHeight += 100;
        for (int i = 0; i < n; i++) {
            StoreType store = storeList.get(i);
            int x = padding + i * (tableWidth + padding);

            JLabel lbl = new JLabel(store.toString(), SwingConstants.CENTER);
            lbl.setBounds(x, tableY2 - labelHeight, tableWidth, labelHeight);
            add(lbl);

            JTable tbl = new JTable();
            configureTable(tbl);
            populateBottomTable(store);

            JScrollPane scroll = new JScrollPane(tbl);
            scroll.setBounds(x, tableY2, tableWidth, tableHeight);
            add(scroll);
        }

    }

    private void populateBottomTable(StoreType currStore) {

        // populate rows if data exists

        for (Map.Entry<Item, Integer> entry : selectedItemsAndQuantities.entrySet()) {
            String name = entry.getKey().getName();
            Integer quantity = entry.getValue();
            Double price = entry.getKey().getPriceMap().get(currStore);
            String euro = new String(Character.toChars(0x20AC));
            tableModel.addRow(
                    new Object[] { name, quantity, euro + price.toString(), Boolean.FALSE
                    });

        }

    }

    // Total cost
    private void initTotal() {
        int tableY = 75;
        int tableHeight = 200;
        double totalPrice = 0.0;
        for (StoreType store : storeList) {
            Map<Item, Integer> items = byStore.get(store);
            for (Map.Entry<Item, Integer> entry : items.entrySet()) {
                double price = entry.getKey().getPriceMap().get(store);
                totalPrice += price * entry.getValue();
            }
        }
        String euroSign = new String(Character.toChars(0x20AC));
        JLabel totalLabel = new JLabel("Total: " + euroSign + String.format("%.2f", totalPrice));
        totalLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        totalLabel.setBounds(10, tableY + tableHeight, 200, 25);
        add(totalLabel);
    }

    // Bottom HomeBar
    private void initHomeBar() {
        HomeBar homeBar = new HomeBar();
        homeBar.setBounds(0, screenHeight - 50, screenWidth, 50);
        add(homeBar);
    }

    private void configureTable(JTable jtable) {
        // create a fresh local tableModel for each table
        tableModel = new DefaultTableModel(
                new String[] { "Item", "Q", "P", "B" }, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return col == 1 || col == 3;
            }

            @Override
            public Class<?> getColumnClass(int columnIndex) {
                switch (columnIndex) {
                    case 1:
                        return Integer.class;
                    case 2:
                        return String.class;
                    case 3:
                        return Boolean.class;
                    default:
                        return String.class;
                }
            }
        };
        jtable.setModel(tableModel);
        jtable.setFillsViewportHeight(true);

        // now set renderers/editors/column widths
        TableColumn qtyCol = jtable.getColumnModel().getColumn(1);
        qtyCol.setCellEditor(null);
        TableColumn boughtCol = jtable.getColumnModel().getColumn(3);
        boughtCol.setCellEditor(null);

        for (int c = 0; c < 3; c++) {
            TableColumn col = jtable.getColumnModel().getColumn(c);
            Object header = col.getHeaderValue();
            int colWidth;
            if ("Item".equals(header)) {
                colWidth = 50;
            } else if ("Price".equals(header) || "P".equals(header)) {
                colWidth = 35;
            } else if ("Bought".equals(header) || "B".equals(header)) {
                colWidth = 20;
            } else {
                // quantity or any other
                colWidth = 20;
            }
            col.setPreferredWidth(colWidth);
            col.setMinWidth(colWidth);
        }

    }

    private void populateTopTable(StoreType currStore) {
        // populate rows if data exists
        Map<Item, Integer> itemsAndQuantitiesPerStore = byStore.get(currStore);
        for (Map.Entry<Item, Integer> entry : itemsAndQuantitiesPerStore.entrySet()) {
            String name = entry.getKey().getName();
            Integer quantity = entry.getValue();
            Double price = entry.getKey().getPriceMap().get(currStore);
            String euro = new String(Character.toChars(0x20AC));
            tableModel.addRow(
                    new Object[] { name, quantity, euro + price.toString(), Boolean.FALSE
                    });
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