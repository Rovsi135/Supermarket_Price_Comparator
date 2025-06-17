package com.mycompany.irr00_group_project.Controller;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import com.mycompany.irr00_group_project.Model.Item;
import com.mycompany.irr00_group_project.Model.StoreType;
import com.mycompany.irr00_group_project.Service.ItemRepository;

//class to compare item prices across preferred stores
public class PriceComparisonEngine {

    private Map<StoreType, Map<Item, Integer>> byStore;
    private Map<String, Item> allItemsByName;
    private ItemRepository repo;

    public PriceComparisonEngine(ItemRepository repo) {
        this.repo = repo;
        this.allItemsByName = repo.getAllItemsByName();
    }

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
