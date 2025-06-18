package com.mycompany.irr00_group_project.UI;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.event.TableModelEvent;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

import com.mycompany.irr00_group_project.App;
import com.mycompany.irr00_group_project.Controller.PriceComparisonEngine;
import com.mycompany.irr00_group_project.Model.HomeBar;
import com.mycompany.irr00_group_project.Model.Item;
import com.mycompany.irr00_group_project.Model.StoreType;
import com.mycompany.irr00_group_project.Service.DatabaseAccessor;
import com.mycompany.irr00_group_project.Service.ItemRepository;

/**
 * {@code GroceryOutputUI} represents the final output screen of the grocery
 * comparison app.
 * <p>
 * It displays tables per store showing how items are distributed, enables user
 * interaction
 * through clicking (to highlight preferred store or remove items), and
 * dynamically updates
 * both the individual and total prices based on selections.
 * <p>
 * The layout is custom-built using null layout with absolute positioning, and
 * includes:
 * <ul>
 * <li>Tables per store for comparison</li>
 * <li>Highlighting of the cheapest or selected store for each item</li>
 * <li>Check boxes to mark items as "bought"</li>
 * <li>Per-store and total cost summaries</li>
 * </ul>
 * 
 * This class relies on {@link PriceComparisonEngine} to compute optimized
 * distribution
 * across the selected stores and integrates UI rendering with business logic.
 *
 * @author Rovshan Ayyubov
 * @author Ege Uyguner
 */
public class GroceryOutputUI extends BackgroundPanel {

    private final int screenWidth = 400;
    private final int screenHeight = 750;
    private int numberOfStores;
    private final List<StoreType> storeList;
    private final Map<String, StoreType> highlightedItems = new HashMap<>(); // Track which store has each item
    // highlighted

    private DefaultTableModel tableModel;
    // Hashmaps
    Map<StoreType, Map<Item, Integer>> byStore;
    Map<Item, Integer> selectedItemsAndQuantities;
    private Map<StoreType, JLabel> storeTableTotalLabels = new HashMap<>();
    private Map<StoreType, Map<String, Boolean>> boughtState = new HashMap<>();

    // Sets
    private final Set<String> exportedItems = new HashSet<>();
    private Set<StoreType> selectedStoresRef;

    // Labels
    private JLabel selectedTotalCenterLabel;
    private JLabel minimumTotalLabel;

    private PriceComparisonEngine compEngineRef;

    public GroceryOutputUI(
            Set<StoreType> selectedStores, Map<String, Integer> selectedGroceryList) {

        super("2IRR00_Group_Project/src/main/resources/bg1.PNG");

        // Initialize repository and price engine to compute optimized item distribution
        ItemRepository itemRepo = new DatabaseAccessor();
        PriceComparisonEngine compEngine = new PriceComparisonEngine(itemRepo);

        // Distribute items optimally across selected stores
        byStore = compEngine.distributeAmongStores(
                selectedStores,
                selectedGroceryList);

        // Convert item names to Item objects with quantities
        selectedItemsAndQuantities = convertStringToIntegerMapToItemToIntegerMap(
                selectedGroceryList,
                itemRepo.getAllItemsByName());

        // Keep store references as List for layout and updates
        this.storeList = new ArrayList<>(selectedStores);
        numberOfStores = selectedStores.size();
        this.selectedStoresRef = selectedStores;
        this.compEngineRef = compEngine;

        // Initialize highlighting with cheapest items
        for (Map.Entry<Item, Integer> entry : selectedItemsAndQuantities.entrySet()) {
            Item item = entry.getKey();
            StoreType cheapestStore = null;
            double cheapestPrice = Double.MAX_VALUE;

            for (StoreType store : selectedStores) {
                Double price = item.getPriceMap().get(store);
                if (price != null && price < cheapestPrice) {
                    cheapestPrice = price;
                    cheapestStore = store;
                }
            }

            if (cheapestStore != null) {
                highlightedItems.put(item.getName(), cheapestStore);
            }
        }

        // init layout
        setLayout(null);
        setPreferredSize(new Dimension(400, 750));
        // build ui
        setComponents();

    }

    /**
     * Initializes and adds all UI components to the panel.
     * <p>
     * This includes the header, store labels, tables, cost totals, and home bar.
     */
    private void setComponents() {
        initHeaderAndStores(); // Header and label for stores
        initTables(); // Top and bottom comparison tables
        initTotal(); // Overall totals labels
        initHomeBar(); // Bottom navigation bar
        updateTotals(); // Calculate and display totals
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
                g2.setColor(Color.decode("#6cceac"));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
            }
        };
        headerPanel.setOpaque(false);
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setBounds(10, 10, 190, 40);
        JLabel headerLabel = new JLabel("Budgy's Optimal List");
        headerLabel.setFont(RoundedButton.customFont().deriveFont(Font.BOLD, 15f));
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
                g2.setColor(Color.decode("#6cceac"));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
            }
        };
        storesPanel.setOpaque(false);
        storesPanel.setLayout(new BorderLayout());
        storesPanel.setBounds(10, 75 + 200 + 50, 70, 30);
        JLabel storesLabel = new JLabel("Stores");
        storesLabel.setFont(RoundedButton.customFont().deriveFont(Font.BOLD, 15f));
        storesLabel.setHorizontalAlignment(SwingConstants.LEFT);
        storesLabel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 5));
        storesPanel.add(storesLabel, BorderLayout.CENTER);
        add(storesPanel);
    }

    /**
     * Creates two rows of tables:
     * <ul>
     * <li>Top row: optimal distribution per store</li>
     * <li>Bottom row: user-interactive selection per store</li>
     * </ul>
     * Adds per-store labels and handles mouse interactions for highlighting and
     * removing items.
     */
    private void initTables() {
        // variables for Table
        int tableWidth = 125;
        int tableHeight = 220;
        int tableY = 100; // Move tables lower
        int labelHeight = 20;
        int w = screenWidth;
        int n = numberOfStores;

        if (n == 0) {
            return;
        }
        // area between tables
        int padding = (w - n * tableWidth) / (n + 1);

        // Add a single Minimum Total label above the top tables, aligned with the
        // Budgy's Optimal List header and top right
        int minTotalLabelWidth = 200;
        int minTotalLabelHeight = 30;
        int minTotalLabelY = 15;
        int minTotalLabelX = screenWidth - minTotalLabelWidth - 10;
        if (minimumTotalLabel == null) {
            minimumTotalLabel = new JLabel();
            minimumTotalLabel.setFont(RoundedButton.customFont().deriveFont(Font.BOLD, 15f));
            minimumTotalLabel.setHorizontalAlignment(SwingConstants.RIGHT);
            minimumTotalLabel.setBounds(
                    minTotalLabelX, minTotalLabelY, minTotalLabelWidth, minTotalLabelHeight);
            minimumTotalLabel.setOpaque(false);
            add(minimumTotalLabel);
        }

        // Add a single Selected Total label under the store totals, centered
        if (selectedTotalCenterLabel == null) {
            selectedTotalCenterLabel = new JLabel();
            selectedTotalCenterLabel.setFont(RoundedButton.customFont().deriveFont(Font.BOLD, 15f));
            selectedTotalCenterLabel.setHorizontalAlignment(SwingConstants.CENTER);
            selectedTotalCenterLabel.setBounds(
                    0, tableY + tableHeight * 2 + 60 + labelHeight + 20, screenWidth, 30);
            add(selectedTotalCenterLabel);
        }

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

            HighlightRenderer topRenderer = new HighlightRenderer(
                    highlightedItems, exportedItems, store);
            for (int col = 0; col < tbl.getColumnCount(); col++) {
                tbl.getColumnModel().getColumn(col).setCellRenderer(topRenderer);
            }

            JScrollPane scroll = new JScrollPane(tbl);
            scroll.setBounds(x, tableY, tableWidth, tableHeight);
            add(scroll);
        }

        // bottom tables
        // Rescalculate bottom tables Y position and height
        int tableY2 = tableY + tableHeight + 60;
        for (int i = 0; i < n; i++) {
            StoreType store = storeList.get(i);
            int x = padding + i * (tableWidth + padding);
            // add header to each table
            JLabel lbl = new JLabel(store.toString(), SwingConstants.CENTER);
            lbl.setBounds(x, tableY2 - labelHeight, tableWidth, labelHeight);
            add(lbl);
            // table model
            DefaultTableModel model = new DefaultTableModel(
                    new String[] { "Item", "Q", "P", "B" }, 0) {
                @Override
                public Class<?> getColumnClass(int columnIndex) {
                    return switch (columnIndex) {
                        case 1 -> Integer.class;
                        case 2 -> String.class;
                        case 3 -> Boolean.class;
                        default -> String.class;
                    };
                }
            };
            // initialize the table
            JTable tbl = new JTable(model) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    // only the "B" column (index 3) can ever be clicked
                    if (column == 3) {
                        String itemName = getValueAt(row, 0).toString();
                        // once exported, lock it
                        return !exportedItems.contains(itemName);
                    }
                    return false;
                }
            };

            configureTable(tbl);
            populateBottomTableNoTotal(store, tbl);
            // Add mouse listener for highlighting
            tbl.addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseClicked(java.awt.event.MouseEvent evt) {
                    int row = tbl.rowAtPoint(evt.getPoint());
                    int col = tbl.columnAtPoint(evt.getPoint());
                    // Left click: highlight
                    if (evt.getButton() == java.awt.event.MouseEvent.BUTTON1) {
                        if (row >= 0 && col == 0) {
                            String itemName = tbl.getValueAt(row, 0).toString();
                            if (highlightedItems.get(itemName) != store) {
                                highlightedItems.put(itemName, store);
                                for (Component comp : getComponents()) {
                                    if (comp instanceof JScrollPane) {
                                        JScrollPane scroll = (JScrollPane) comp;
                                        if (scroll.getViewport().getView() instanceof JTable) {
                                            JTable table = (JTable) scroll.getViewport().getView();
                                            table.repaint();
                                        }
                                    }
                                }
                                updateTotals();
                            }
                        }
                    }
                    // Right click: remove item
                    if (evt.getButton() == java.awt.event.MouseEvent.BUTTON3) {
                        if (row >= 0 && col == 0) {
                            String itemName = tbl.getValueAt(row, 0).toString();
                            int confirm = javax.swing.JOptionPane.showConfirmDialog(
                                    GroceryOutputUI.this,
                                    "Are you sure you want to remove the item?",
                                    "Remove Item",
                                    javax.swing.JOptionPane.YES_NO_OPTION);
                            if (confirm == javax.swing.JOptionPane.YES_OPTION) {
                                // Remove from selectedItemsAndQuantities
                                Item toRemove = null;
                                for (Item item : selectedItemsAndQuantities.keySet()) {
                                    if (item.getName().equals(itemName)) {
                                        toRemove = item;
                                        break;
                                    }
                                }
                                if (toRemove != null) {
                                    selectedItemsAndQuantities.remove(toRemove);
                                    // Also remove from highlights
                                    highlightedItems.remove(itemName);
                                    // Re-run the distribution algorithm to update byStore
                                    Map<String, Integer> newGroceryList = new java.util.HashMap<>();
                                    for (Map.Entry<Item, Integer> e : selectedItemsAndQuantities.entrySet()) {

                                        newGroceryList.put(e.getKey().getName(), e.getValue());
                                    }
                                    byStore = compEngineRef.distributeAmongStores(
                                            selectedStoresRef, newGroceryList);
                                    // Rebuild all tables
                                    removeAllTablesAndTotals();
                                    initTables();
                                    updateTotals();
                                    revalidate();
                                    repaint();
                                }
                            }
                        }
                    }
                }
            });
            // custom renderer for highlighting
            HighlightRenderer highlightRenderer = new HighlightRenderer(
                    highlightedItems, exportedItems, store);
            // register renderer to columns
            for (int col = 0; col < tbl.getColumnCount(); col++) {
                tbl.getColumnModel().getColumn(col).setCellRenderer(highlightRenderer);
            }

            JScrollPane scroll = new JScrollPane(tbl);
            scroll.setBounds(x, tableY2, tableWidth, tableHeight);
            add(scroll);

            // Add store total label under the table
            JLabel storeTotalLabel = new JLabel();
            storeTotalLabel.setFont(RoundedButton.customFont().deriveFont(Font.BOLD, 11f));
            storeTotalLabel.setHorizontalAlignment(SwingConstants.CENTER);
            storeTotalLabel.setBounds(x, tableY2 + tableHeight + 2, tableWidth, 18);
            add(storeTotalLabel);
            storeTableTotalLabels.put(store, storeTotalLabel);
        }
    }

    /**
     * Fills the bottom (interactive) table for a given store with items that can be
     * selected or marked as bought.
     * <p>
     * This table includes a checkbox column that is tied to the internal bought
     * state.
     *
     * @param currStore the store for which this table is rendered
     * @param tbl       the table instance to populate
     */
    private void populateBottomTableNoTotal(StoreType currStore, JTable tbl) {
        DefaultTableModel model = (DefaultTableModel) tbl.getModel();
        model.setRowCount(0);
        String euro = new String(Character.toChars(0x20AC));
        // Initialize bought state map for this store if needed
        boughtState.putIfAbsent(currStore, new HashMap<>());
        Map<String, Boolean> storeBought = boughtState.get(currStore);
        for (Map.Entry<Item, Integer> entry : selectedItemsAndQuantities.entrySet()) {
            String name = entry.getKey().getName();
            Integer quantity = entry.getValue();
            Double price = entry.getKey().getPriceMap().get(currStore);
            if (price != null) {
                model.addRow(new Object[] {
                        name, quantity, euro + String.format("%.2f", price), Boolean.FALSE
                });
            }
        }
        // Add a TableModelListener to update bought state when checkbox is clicked
        model.addTableModelListener(e -> {
            if (e.getType() == TableModelEvent.UPDATE && e.getColumn() == 3) {
                int row = e.getFirstRow();
                String itemName = model.getValueAt(row, 0).toString();
                Boolean bought = (Boolean) model.getValueAt(row, 3);

                // update in-memory state
                boughtState.get(currStore).put(itemName, bought);

                if (bought && exportedItems.add(itemName)) {
                    // 1) export to file
                    int qty = (Integer) model.getValueAt(row, 1);
                    System.out.println("Grocery calls Inventory method");
                    InventoryUI.addItemToFile(itemName, qty,
                            "2IRR00_Group_Project/src/main/resources/Inventory.txt", App.loggedInUserID);

                    // 2) make this store the highlighted one for that item
                    highlightedItems.put(itemName, currStore);

                    // 3) repaint all tables so
                    // - the B checkbox stays checked/disabled
                    // - all matching rows across top and bottom turn RED (or YELLOW if also
                    // cheapest)
                    repaintAllTables();

                    // 4) refresh totals if you want the selected‐total view to update
                    updateTotals();
                }
            }
        });
    }

    /**
     * Calculates and updates all totals displayed on the screen.
     * <ul>
     * <li>Total for each store (under each bottom table)</li>
     * <li>Selected total: based on highlighted store for each item</li>
     * <li>Minimum total: optimal distribution across all stores</li>
     * </ul>
     */
    private void updateTotals() {
        // Prepare the Euro sign for display
        String euroSign = new String(Character.toChars(0x20AC));
        String euro = euroSign;

        // 1) Compute the “Selected Total”: sum of (price × qty) for each item
        // in the store the user has highlighted
        double grandSelectedTotal = 0.0;
        for (Map.Entry<Item, Integer> entry : selectedItemsAndQuantities.entrySet()) {
            Item item = entry.getKey();
            int quantity = entry.getValue();
            StoreType highlightedStore = highlightedItems.get(item.getName());
            if (highlightedStore != null) {
                Double price = item.getPriceMap().get(highlightedStore);
                if (price != null) {
                    grandSelectedTotal += price * quantity;
                }
            }
        }
        // Update the center label that shows the selected total
        if (selectedTotalCenterLabel != null) {
            selectedTotalCenterLabel.setText(
                    "Selected Total: " + euroSign + String.format("%.2f", grandSelectedTotal));
        }

        // 2) Update each individual store’s total (shown beneath its bottom table)
        for (StoreType store : storeList) {
            double storeTotal = 0.0;
            // Sum every item’s cost at this store
            for (Map.Entry<Item, Integer> e : selectedItemsAndQuantities.entrySet()) {
                Double price = e.getKey().getPriceMap().get(store);
                if (price != null) {
                    int qty = e.getValue();
                    storeTotal += price * qty;
                }
            }
            JLabel label = storeTableTotalLabels.get(store);
            if (label != null) {
                label.setText("Total: " + euro + String.format("%.2f", storeTotal));
            }
        }

        // 3) Compute the “Budgy’s Total”: the minimum-cost distribution across all
        // stores
        double minimumTotal = 0.0;
        for (StoreType store : storeList) {
            Map<Item, Integer> itemsAndQuantitiesPerStore = byStore.get(store);
            if (itemsAndQuantitiesPerStore != null) {
                for (Map.Entry<Item, Integer> entry : itemsAndQuantitiesPerStore.entrySet()) {
                    Double price = entry.getKey().getPriceMap().get(store);
                    if (price != null) {
                        int qty = entry.getValue();
                        minimumTotal += price * qty;
                    }
                }
            }
        }
        // Update the label that shows the optimal (minimum) total
        if (minimumTotalLabel != null) {
            minimumTotalLabel.setText(
                    "Budgy's Total: " + euro + String.format("%.2f", minimumTotal));
        }
    }

    private JLabel totalLabel;
    private JLabel selectedTotalLabel;

    /**
     * Initializes labels for showing grand total and selected total at the bottom
     * of the screen.
     * These are positioned underneath the second row of tables.
     */
    private void initTotal() {
        int tableY = 75;
        int tableHeight = 200;

        // Create labels for grand totals
        totalLabel = new JLabel();
        selectedTotalLabel = new JLabel();

        totalLabel.setFont(RoundedButton.customFont().deriveFont(Font.BOLD, 13f));
        selectedTotalLabel.setFont(RoundedButton.customFont().deriveFont(Font.BOLD, 13f));

        // Position grand totals below the store totals
        totalLabel.setBounds(10, tableY + tableHeight + 400, 200, 25);
        selectedTotalLabel.setBounds(10, tableY + tableHeight + 425, 200, 25);

        add(totalLabel);
        add(selectedTotalLabel);
    }

    /**
     * Initializes the {@link HomeBar} navigation component displayed at the bottom.
     */
    private void initHomeBar() {
        HomeBar homeBar = new HomeBar();
        homeBar.setBounds(0, screenHeight - 50, screenWidth, 50);
        add(homeBar);
    }

    /**
     * Applies consistent styling, column widths, and editors to the provided
     * JTable.
     * <p>
     * This includes configuring column widths and setting up data types.
     *
     * @param jtable the table to configure
     */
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
                return switch (columnIndex) {
                    case 1 -> Integer.class;
                    case 2 -> String.class;
                    case 3 -> Boolean.class;
                    default -> String.class;
                };
            }
        };
        jtable.setModel(tableModel);
        jtable.setFillsViewportHeight(true);

        // now set renderers/editors/column widths
        TableColumn qtyCol = jtable.getColumnModel().getColumn(1);
        qtyCol.setCellEditor(null);
        TableColumn boughtCol = jtable.getColumnModel().getColumn(3);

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

    /**
     * Populates the non-editable top table for a given store using the distribution
     * calculated by the engine.
     *
     * @param currStore the store whose assigned items are to be displayed
     */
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

    /**
     * Converts a string-keyed grocery list (item names) into a typed map with
     * actual {@link Item} objects as keys.
     *
     * @param stringToIntMap  the map of item names to quantities
     * @param stringToItemMap the map of item names to {@link Item} objects
     * @return a map from {@link Item} to quantity
     */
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

    /**
     * Custom cell renderer for JTable that highlights rows based on the
     * user's selected store for each item.
     */
    private static class HighlightRenderer extends DefaultTableCellRenderer {
        private final Map<String, StoreType> highlightedItems; // Map of itemName->currently highlighted store
        private final Set<String> exportedItems; // Set of itemNames marked as bought/exported
        private final StoreType currentStore; // The store this renderer is associated with

        /**
         * Constructor takes shared highlight/export state and the store context.
         */
        public HighlightRenderer(Map<String, StoreType> highlightedItems,
                Set<String> exportedItems,
                StoreType currentStore) {
            this.highlightedItems = highlightedItems;
            this.exportedItems = exportedItems;
            this.currentStore = currentStore;
        }

        /**
         * Override to set cell background according to export/highlight state.
         */
        @Override
        public Component getTableCellRendererComponent(JTable table,
                Object value,
                boolean isSelected,
                boolean hasFocus,
                int row, int column) {
            // Get default rendering component
            Component c = super.getTableCellRendererComponent(
                    table, value, isSelected, hasFocus, row, column);

            // Identify the item name in this row (first column)
            String itemName = table.getValueAt(row, 0).toString();
            boolean isExp = exportedItems.contains(itemName); // bought state
            boolean isHl = highlightedItems.get(itemName) == currentStore; // highlight state

            // Choose background color based on both flags
            if (isExp && isHl) {
                // Exported and highlighted: light green
                c.setBackground(new Color(180, 236, 206));
            } else if (isExp) {
                // Only exported: gray
                c.setBackground(Color.LIGHT_GRAY);
            } else if (isHl) {
                // Only highlighted: teal
                c.setBackground(Color.decode("#29FF8D"));
            } else {
                // Default: white
                c.setBackground(Color.WHITE);
            }
            return c;
        }
    }

    /**
     * Removes all dynamically added table components and total labels,
     * preparing the panel for a fresh rebuild (e.g., after item removal).
     */
    private void removeAllTablesAndTotals() {
        // Collect components to remove (table scroll panes and non-essential labels)
        List<Component> toRemove = new ArrayList<>();
        for (Component comp : getComponents()) {
            // Remove any scroll pane holding a table
            if (comp instanceof JScrollPane) {
                toRemove.add(comp);
            }
            // Remove labels except the main header, "Stores", selectedTotalCenterLabel, and
            // minimumTotalLabel
            if (comp instanceof JLabel lbl) {
                String text = lbl.getText();
                if (lbl != selectedTotalCenterLabel
                        && lbl != minimumTotalLabel
                        && !"Budgy's Optimal List".equals(text)
                        && !"Stores".equals(text)) {
                    toRemove.add(comp);
                }
            }
        }
        // Remove the collected components from the panel
        for (Component comp : toRemove) {
            remove(comp);
        }
        // Clear references to per-store total labels so they can be rebuilt
        storeTableTotalLabels.clear();
    }

    /**
     * Triggers a repaint on all table components to reflect updated state,
     * such as new highlighting or purchased (exported) colors.
     */
    private void repaintAllTables() {
        for (Component comp : getComponents()) {
            if (comp instanceof JScrollPane scroll) {
                Component view = scroll.getViewport().getView();
                if (view instanceof JTable table) {
                    table.repaint(); // Refresh the table UI
                }
            }
        }
    }
}