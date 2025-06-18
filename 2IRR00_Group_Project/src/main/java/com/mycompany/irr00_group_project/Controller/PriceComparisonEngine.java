package com.mycompany.irr00_group_project.Controller;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import com.mycompany.irr00_group_project.Model.Item;
import com.mycompany.irr00_group_project.Model.StoreType;
import com.mycompany.irr00_group_project.Service.ItemRepository;

/**
 * The {@code PriceComparisonEngine} is responsible for distributing grocery
 * items
 * among the selected stores based on which store offers the lowest price for
 * each item.
 * <p>
 * It works with a given {@link ItemRepository} to fetch item data and uses
 * store-specific pricing to determine the most cost-effective distribution.
 * <p>
 * Output is structured as a {@code Map<StoreType, Map<Item, Integer>>}, which
 * maps
 * each store to its assigned items and their respective quantities.
 * 
 */
public class PriceComparisonEngine {

    private Map<StoreType, Map<Item, Integer>> byStore;
    private Map<String, Item> allItemsByName;
    private ItemRepository repo;

    /**
     * Constructs a new {@code PriceComparisonEngine} using the provided item
     * repository.
     * Loads all items into memory for use in future comparisons.
     *
     * @param repo the {@link ItemRepository} that supplies item data and prices
     */
    public PriceComparisonEngine(ItemRepository repo) {
        this.repo = repo;
        this.allItemsByName = repo.getAllItemsByName();
    }

    /**
     * Distributes the user's preferred grocery items across the selected stores
     * based on where each item is cheapest.
     *
     * @param preferredStores the set of stores the user wants to compare
     * @param preferredItems  a map of item names to quantities selected by the user
     * @return a mapping from each store to its assigned items and their quantities
     */
    public Map<StoreType, Map<Item, Integer>> distributeAmongStores(Set<StoreType> preferredStores,
            Map<String, Integer> preferredItems) {
        allItemsByName = repo.getAllItemsByName();
        byStore = new EnumMap<>(StoreType.class);

        initializeMapByStore(preferredStores);
        constructStoreToItemHashmap(preferredStores, preferredItems);

        return byStore;
    }

    private void initializeMapByStore(Set<StoreType> preferredStores) {
        for (StoreType s : preferredStores) {
            byStore.put(s, new HashMap<>());
        }
    }

    private void constructStoreToItemHashmap(Set<StoreType> preferredStores,
            Map<String, Integer> preferredItems) {

        for (Map.Entry<String, Integer> entry : preferredItems.entrySet()) {
            // Find the item given the string query.
            Item currItem = allItemsByName.get(entry.getKey());
            // Find the store that the item is cheapest at.
            StoreType currCheapestStore = currItem.getCheapestStoreInSet(preferredStores);
            // Get the quantity
            int quantity = entry.getValue();

            byStore.get(currCheapestStore).put(currItem, quantity);
        }
    }

}
