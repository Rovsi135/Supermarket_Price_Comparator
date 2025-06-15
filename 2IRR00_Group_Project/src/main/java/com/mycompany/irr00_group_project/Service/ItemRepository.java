package com.mycompany.irr00_group_project.Service;

import java.util.Map;
import java.util.Set;

import com.mycompany.irr00_group_project.Model.Item;
import com.mycompany.irr00_group_project.Model.StoreType;

/**
 * Repository interface for retrieving grocery item data and available store
 * types.
 * 
 * Implementations of this interface should provide methods to fetch the full
 * catalog of {@link Item} instances keyed by product name as string, as well as the set of all
 * {@link StoreType} values encountered in the data source.
 * 
 * Beyond file-based sources like
 * {@code DatabaseAccessor}, future implementations may fetch live pricing
 * data by calling public store APIs.
 * This design allows swapping data sources without modifying the business
 * logic.
 *
 * 
 */
public interface ItemRepository {

    /**
     * Fetches the full catalog of items, accessible by their unique product name.
     *
     * @return an unmodifiable map where each key is an item name and each value is
     *         the corresponding {@link Item}
     */
    Map<String, Item> getAllItemsByName();

    /**
     * Retrieves the set of all store types available in the repository.
     * <p>
     * Allows clients to discover which stores have pricing data.
     *
     * @return an unmodifiable set of {@link StoreType} values supported by this
     *         repository
     */
    Set<StoreType> getAvailableStores();
}
