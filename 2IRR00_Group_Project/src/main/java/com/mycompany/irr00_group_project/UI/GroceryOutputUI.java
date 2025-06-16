package com.mycompany.irr00_group_project.UI;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.util.Map;

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import com.mycompany.irr00_group_project.Model.HomeBar;
import com.mycompany.irr00_group_project.Model.Item;
import com.mycompany.irr00_group_project.Model.StoreType;
import com.mycompany.irr00_group_project.Model.HomeBar;


public class GroceryOutputUI extends JPanel {


    public GroceryOutputUI(Map<StoreType, Map<Item, Integer>> byStore) {
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(400, 750));

        // Add homebar menu
        HomeBar homeBar = new HomeBar();
        add(homeBar, BorderLayout.SOUTH);

         JTextArea output = new JTextArea();
        output.setEditable(false);
        StringBuilder sb = new StringBuilder();

        for (StoreType store : byStore.keySet()) {
            sb.append(store.name()).append(":\n");
            for (Map.Entry<Item, Integer> entry : byStore.get(store).entrySet()) {
                Item item = entry.getKey();
                int quantity = entry.getValue();
                double price = item.getPriceAt(store);
                sb.append(String.format("  - %s: %dx (€%.2f each)\n", item.getName(), quantity, price));
            }
            sb.append("\n");
        }
        output.setText(sb.toString());
        add(new JScrollPane(output), BorderLayout.CENTER);
    }
}