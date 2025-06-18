import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.mycompany.irr00_group_project.Controller.PriceComparisonEngine;
import com.mycompany.irr00_group_project.Model.Item;
import com.mycompany.irr00_group_project.Model.StoreType;
import com.mycompany.irr00_group_project.Service.ItemRepository;

/**
 * Class to test the price comparison engine functionality.
 * Tests the distribution of items among stores based on price comparison.
 */
public class JUnitTestsPriceComparison {

    private ItemRepository repo;
    private PriceComparisonEngine priceComparisonEngine;
    private Map<String, Item> testItems;
    private Item testItem1;
    private Item testItem2;

    /**
     * Sets up test data before each test.
     * Creates test items with predefined prices for different stores.
     */
    @BeforeEach
    void setup() {
        testItems = new HashMap<>();
        
        // Create test items with prices for different stores
        Map<StoreType, Double> priceMap1 = new EnumMap<>(StoreType.class);
        priceMap1.put(StoreType.AH, 1.20);
        priceMap1.put(StoreType.PLUS, 1.30);
        priceMap1.put(StoreType.JUMBO, 1.25);
        testItem1 = new Item("Apple", priceMap1);
        
        Map<StoreType, Double> priceMap2 = new EnumMap<>(StoreType.class);
        priceMap2.put(StoreType.AH, 0.50);
        priceMap2.put(StoreType.PLUS, 0.55);
        priceMap2.put(StoreType.JUMBO, 0.45);
        testItem2 = new Item("Banana", priceMap2);
        
        testItems.put("Apple", testItem1);
        testItems.put("Banana", testItem2);
        
        // Create a simple implementation of ItemRepository for testing
        repo = new ItemRepository() {
            @Override
            public Map<String, Item> getAllItemsByName() {
                return testItems;
            }

            @Override
            public Set<StoreType> getAvailableStores() {
                return new HashSet<>(Arrays.asList(StoreType.AH, StoreType.PLUS, StoreType.JUMBO));
            }
        };
        
        priceComparisonEngine = new PriceComparisonEngine(repo);
    }

    /**
     * Tests the basic functionality of distributing items among stores.
     * Verifies that items are assigned to the cheapest available store.
     */
    @Test
    public void testDistributeAmongStores() {
        // Arrange
        Set<StoreType> preferredStores = new HashSet<>(Arrays.asList(StoreType.AH, StoreType.JUMBO));
        Map<String, Integer> preferredItems = new HashMap<>();
        preferredItems.put("Apple", 2);
        preferredItems.put("Banana", 3);

        // Act
        Map<StoreType, Map<Item, Integer>> result = priceComparisonEngine.distributeAmongStores(preferredStores, preferredItems);

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertTrue(result.containsKey(StoreType.AH));
        assertTrue(result.containsKey(StoreType.JUMBO));
        
        // Verify Apple is assigned to AH (cheaper at 1.20 vs 1.25)
        Map<Item, Integer> ahItems = result.get(StoreType.AH);
        assertTrue(ahItems.containsKey(testItem1));
        assertEquals(2, ahItems.get(testItem1));
        
        // Verify Banana is assigned to JUMBO (cheaper at 0.45 vs 0.50)
        Map<Item, Integer> jumboItems = result.get(StoreType.JUMBO);
        assertTrue(jumboItems.containsKey(testItem2));
        assertEquals(3, jumboItems.get(testItem2));
    }

    /**
     * Tests the behavior when no stores or items are provided.
     */
    @Test
    public void testDistributeAmongStoresWithEmptyInput() {
        // Arrange
        Set<StoreType> preferredStores = new HashSet<>();
        Map<String, Integer> preferredItems = new HashMap<>();

        // Act
        Map<StoreType, Map<Item, Integer>> result = priceComparisonEngine.distributeAmongStores(preferredStores, preferredItems);

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    /**
     * Tests the behavior when only one store is selected.
     */
    @Test
    public void testDistributeAmongStoresWithSingleStore() {
        // Arrange
        Set<StoreType> preferredStores = new HashSet<>(Collections.singletonList(StoreType.AH));
        Map<String, Integer> preferredItems = new HashMap<>();
        preferredItems.put("Apple", 1);

        // Act
        Map<StoreType, Map<Item, Integer>> result = priceComparisonEngine.distributeAmongStores(preferredStores, preferredItems);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertTrue(result.containsKey(StoreType.AH));
        Map<Item, Integer> ahItems = result.get(StoreType.AH);
        assertTrue(ahItems.containsKey(testItem1));
        assertEquals(1, ahItems.get(testItem1));
    }

    /**
     * Tests that quantities are correctly preserved when distributing items.
     */
    @Test
    public void testDistributeAmongStoresWithMultipleQuantities() {
        // Arrange
        Set<StoreType> preferredStores = new HashSet<>(Arrays.asList(StoreType.AH, StoreType.PLUS, StoreType.JUMBO));
        Map<String, Integer> preferredItems = new HashMap<>();
        preferredItems.put("Apple", 5);
        preferredItems.put("Banana", 3);

        // Act
        Map<StoreType, Map<Item, Integer>> result = priceComparisonEngine.distributeAmongStores(preferredStores, preferredItems);

        // Assert
        assertNotNull(result);
        assertEquals(3, result.size());
        
        // Verify quantities are preserved
        Map<Item, Integer> ahItems = result.get(StoreType.AH);
        assertTrue(ahItems.containsKey(testItem1));
        assertEquals(5, ahItems.get(testItem1));
        
        Map<Item, Integer> jumboItems = result.get(StoreType.JUMBO);
        assertTrue(jumboItems.containsKey(testItem2));
        assertEquals(3, jumboItems.get(testItem2));
    }
} 
