import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Map;
import java.util.Set;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.mycompany.irr00_group_project.Model.Item;
import com.mycompany.irr00_group_project.Model.StoreType;
import com.mycompany.irr00_group_project.Service.DatabaseAccessor;

/**
 * Test class for DatabaseAccessor.
 * Tests the functionality of reading and processing grocery data from CSV files.
 */
public class JUnitTestsDatabase {
    private File tempFile;
    private DatabaseAccessor dbAccessor;

    /**
     * Sets up a temporary CSV file with test data before each test.
     */
    @BeforeEach
    @SuppressWarnings("unused")
    void setup() throws IOException {
        // Create temp CSV file with test data
        tempFile = File.createTempFile("test-grocery", ".csv");
        try (FileWriter writer = new FileWriter(tempFile)) {
            writer.write("Product,Quantity,Price_AH,Price_PLUS,Price_JUMBO\n");
            writer.write("Apple,1,1.20,1.30,1.25\n");
            writer.write("Banana,1,0.50,0.55,x\n");
            writer.write("Milk,1,1.50,x,1.45\n");
        }

        // Create a new DatabaseAccessor instance
        dbAccessor = new DatabaseAccessor(tempFile.getAbsolutePath());
    }

    /**
     * Cleans up the temporary file after each test.
     */
    @AfterEach
    @SuppressWarnings("unused")
    void cleanup() {
        if (tempFile != null && tempFile.exists()) {
            tempFile.delete();
        }
    }

    /**
     * Tests if the available stores are correctly loaded from the CSV file.
     */
    @Test
    public void testGetAvailableStores_returnsCorrectStores() {
        Set<StoreType> stores = dbAccessor.getAvailableStores();
        
        assertEquals(3, stores.size(), "Should return 3 store types");
        assertTrue(stores.contains(StoreType.AH));
        assertTrue(stores.contains(StoreType.PLUS));
        assertTrue(stores.contains(StoreType.JUMBO));
    }

    /**
     * Tests if all items are correctly loaded and mapped by name.
     */
    @Test
    public void testGetAllItemsByName_returnsCorrectItems() {
        Map<String, Item> items = dbAccessor.getAllItemsByName();
        
        assertEquals(3, items.size(), "Should return 3 items");
        assertTrue(items.containsKey("Apple"));
        assertTrue(items.containsKey("Banana"));
        assertTrue(items.containsKey("Milk"));
    }

    /**
     * Tests if prices are correctly loaded for items available in all stores.
     */
    @Test
    public void testItemPrices_availableInAllStores() {
        Map<String, Item> items = dbAccessor.getAllItemsByName();
        Item apple = items.get("Apple");
        
        assertNotNull(apple, "Apple item should exist");
        assertEquals(1.20, apple.getPriceMap().get(StoreType.AH), 0.001);
        assertEquals(1.30, apple.getPriceMap().get(StoreType.PLUS), 0.001);
        assertEquals(1.25, apple.getPriceMap().get(StoreType.JUMBO), 0.001);
    }

    /**
     * Tests if items not available in certain stores are handled correctly.
     */
    @Test
    public void testItemPrices_notAvailableInSomeStores() {
        Map<String, Item> items = dbAccessor.getAllItemsByName();
        Item banana = items.get("Banana");
        
        assertNotNull(banana, "Banana item should exist");
        assertEquals(0.50, banana.getPriceMap().get(StoreType.AH), 0.001);
        assertEquals(0.55, banana.getPriceMap().get(StoreType.PLUS), 0.001);
        assertFalse(banana.getPriceMap().containsKey(StoreType.JUMBO), 
            "Banana should not be available in Jumbo");
    }

    /**
     * Tests if the printGroceryItems method executes without throwing exceptions.
     */
    @Test
    public void testPrintGroceryItems_executesWithoutException() {
        assertDoesNotThrow(() -> dbAccessor.printGroceryItems(),
            "printGroceryItems should execute without throwing exceptions");
    }

    /**
     * Tests if the quantity field is correctly loaded from the CSV file.
     */
    @Test
    public void testItemQuantity_isCorrectlyLoaded() {
        Map<String, Item> items = dbAccessor.getAllItemsByName();
        Item apple = items.get("Apple");
        
        assertNotNull(apple, "Apple item should exist");
        assertEquals(1, apple.getQuantity(), "Quantity should be 1");
    }

    /**
    * Tests if the store types are loaded in the correct order from the CSV header.
     */
    @Test
    public void testStoreTypes_areLoadedInCorrectOrder() {
        Set<StoreType> stores = dbAccessor.getAvailableStores();
        @SuppressWarnings("CollectionsToArray")
        StoreType[] storeArray = stores.toArray(new StoreType[0]);
        
        assertEquals(StoreType.AH, storeArray[0], "First store should be AH");
        assertEquals(StoreType.PLUS, storeArray[1], "Second store should be PLUS");
        assertEquals(StoreType.JUMBO, storeArray[2], "Third store should be JUMBO");
    }

    /**
     * Tests if the price map for each item is an EnumMap as specified in the implementation.
     */
    @Test
    public void testPriceMap_isEnumMap() {
        Map<String, Item> items = dbAccessor.getAllItemsByName();
        Item apple = items.get("Apple");
        
        assertTrue(apple.getPriceMap() instanceof java.util.EnumMap,
            "Price map should be an EnumMap");
    }
}