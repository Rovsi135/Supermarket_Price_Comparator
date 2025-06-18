package com.mycompany.irr00_group_project.Controller;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import com.mycompany.irr00_group_project.Model.Item;
import com.mycompany.irr00_group_project.Model.StoreType;
import com.mycompany.irr00_group_project.Service.ItemRepository;

/**
 * This class distributes grocery items to the stores where they are cheapest.
 * 
 * It gets item data from an ItemRepository and assigns each item to the store
 * with the lowest price among the user's selected stores.
 * 
 * The result is a map showing which items and quantities should be bought from
 * each store.
 */
public class PriceComparisonEngine {

    private Map<StoreType, Map<Item, Integer>> byStore;
    private Map<String, Item> allItemsByName;
    private ItemRepository repo;

    /**
     * Constructs the engine with the given item repository.
     * Loads all items into memory.
     */
    public PriceComparisonEngine(ItemRepository repo) {
        this.repo = repo;
        this.allItemsByName = repo.getAllItemsByName();
    }

    /**
     * Distributes preferred items among the selected stores,
     * assigning each item to the store where it is cheapest.
     *
     * @param preferredStores stores the user wants to compare
     * @param preferredItems map of item names to quantities
     * @return map of each store to its assigned items and quantities
     */
    public Map<StoreType, Map<Item, Integer>> distributeAmongStores(Set<StoreType> preferredStores,
            Map<String, Integer> preferredItems) {
        allItemsByName = repo.getAllItemsByName();
        byStore = new EnumMap<>(StoreType.class);

        initializeMapByStore(preferredStores);
        constructStoreToItemHashmap(preferredStores, preferredItems);

        return byStore;
    }

    // Initialize empty item maps for each preferred store
    private void initializeMapByStore(Set<StoreType> preferredStores) {
        for (StoreType s : preferredStores) {
            byStore.put(s, new HashMap<>());
        }
    }

    // Assign each preferred item to the store with the lowest price
    private void constructStoreToItemHashmap(Set<StoreType> preferredStores,
            Map<String, Integer> preferredItems) {

        for (Map.Entry<String, Integer> entry : preferredItems.entrySet()) {
            // Get item by name
            Item currItem = allItemsByName.get(entry.getKey());
            // Find cheapest store for this item among preferred stores
            StoreType currCheapestStore = currItem.getCheapestStoreInSet(preferredStores);
            int quantity = entry.getValue();

            // Add item and quantity to the cheapest store's map
            byStore.get(currCheapestStore).put(currItem, quantity);
        }
    }

}
