package com.mycompany.irr00_group_project.Service;

import java.util.Map;
import java.util.Set;

import com.mycompany.irr00_group_project.Model.Item;
import com.mycompany.irr00_group_project.Model.StoreType;

/**
 * Interface to get grocery items and store types.
 * 
 * Different implementations can load data from files or online sources.
 */
public interface ItemRepository {

    /**
     * Gets all grocery items by their name.
     * 
     * @return a map of item names to their {@link Item} objects
     */
    Map<String, Item> getAllItemsByName();

    /**
     * Gets all store types available.
     * 
     * @return a set of all {@link StoreType} values
     */
    Set<StoreType> getAvailableStores();
}
