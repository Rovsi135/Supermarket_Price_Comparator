import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

import java.time.LocalDate;

import javax.swing.table.DefaultTableModel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.mycompany.irr00_group_project.UI.InventoryUI;

/**
 * Class to test  InventoryUI components and functionality by simulating user input.
 */
public class JUnitTestsInventoryUI {

    private InventoryUI inventoryUI;
    private DefaultTableModel model;
    String userID = "Tester";
    String userID2 = "Testing";

    /**
     * Before each test, construct a new instance of inventoryUI.
     * Allow time between each instance creation.
     */
    @BeforeEach
    @SuppressWarnings("CallToPrintStackTrace")
        public void setUp() {
        inventoryUI = new InventoryUI("Tester");
        model = inventoryUI.getTableModel();
        inventoryUI.clearInventory();
        
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    
    @Test
        public void testInventoryInitiallyEmpty() {
        int rowCount = model.getRowCount();
        assertEquals(0, rowCount, "Inventory should be empty initially");
    }

    @Test
        public void testAddingNewItemAddsCorrectRow() {
        LocalDate expirationDate = LocalDate.now().plusDays(3);
        inventoryUI.addItem("Milk", expirationDate, userID);

        // Adds 1 row, correct item name and quantity == 1
        assertEquals(1, model.getRowCount()); 
        assertEquals("Milk", model.getValueAt(0, 0)); 
        assertEquals(1, model.getValueAt(0, 1));
    }

    @Test
        public void testCorrectExpirationDateDisplayed() {
        LocalDate expirationDate = LocalDate.of(2030, 8, 4);
        inventoryUI.addItem("Beans", expirationDate, userID);
        assertEquals(expirationDate, model.getValueAt(0, 2)); 
    }

    @Test
        public void testNotNearExpirationMessage() {
        LocalDate expirationDate = LocalDate.now().plusDays(6);
        inventoryUI.addItem("Beans", expirationDate, userID);

        // message displayed when expiration date is more than 5 days away
        assertEquals("No", model.getValueAt(0, 3)); 
    }

    @Test
        public void testNearExpirationMessage() {
        LocalDate expirationDate = LocalDate.now().plusDays(5);
        inventoryUI.addItem("Beans", expirationDate, userID);

        // message displayed when expiration date is less than or exactly 5 days away
        assertEquals("⚠ NEAR EXPIRY ⚠", model.getValueAt(0, 3)); 
    }
    
    @Test
        public void testExpiredMessage() {
        LocalDate expirationDate = LocalDate.now().plusDays(-1);
        inventoryUI.addItem("Beans", expirationDate, userID);

        // message displayed when expiration date is in the past
        assertEquals("⚠ EXPIRED ⚠", model.getValueAt(0, 3)); 
    }

    @Test
        public void testAddingSameItemIncreasesQuantity() {
        LocalDate expirationDate = LocalDate.now().plusDays(3);
        inventoryUI.addItem("Soy Sauce", expirationDate, userID);
        inventoryUI.addItem("Soy Sauce", expirationDate, userID);

        // Row count should stay 1, quantity should equal 2
        assertEquals(1, model.getRowCount()); 
        assertEquals("Soy Sauce", model.getValueAt(0, 0)); 
        assertEquals(2, model.getValueAt(0, 1));
    }

    @Test
        public void testAddingSameItemDifferentExpDateAddsRow() {
        LocalDate expirationDate1 = LocalDate.now().plusDays(3);
        LocalDate expirationDate2 = LocalDate.now().plusDays(5);

        inventoryUI.addItem("Milk", expirationDate1, userID);
        inventoryUI.addItem("Milk", expirationDate2, userID);

        // 2 rows with same item name and quantity == 1
        assertEquals(2, model.getRowCount()); 
        assertEquals("Milk", model.getValueAt(0, 0)); 
        assertEquals("Milk", model.getValueAt(1, 0)); 
        assertEquals(1, model.getValueAt(0, 1));
        assertEquals(1, model.getValueAt(1, 1));
    }
    
    @Test
        public void testAddItemToFileCreatesCorrectContent() throws IOException {

        
        String filePath = "2IRR00_Group_Project\\src\\main\\resources\\InventoryTester.txt";

        // Add test data
        InventoryUI.addItemToFile("Corn", 5, filePath, userID);
        InventoryUI.addItemToFile("Ketchup", 99, filePath, userID2);

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;

            // Check lines added to temporary file
            line = reader.readLine();
            String[] parts = line.split(",", -1);
            
            assertEquals("Corn", parts[1]);
            assertEquals(5, parts[2]);
            assertEquals(LocalDate.now(), parts[3]);
            assertEquals("ENTER EXPIRATION DATE", parts[4]);
            assertEquals(userID, parts[0]);

            line = reader.readLine();
            parts = line.split(",", -1);
            
            assertEquals("Ketchup", parts[1]);
            assertEquals(99, parts[2]);
            assertEquals(LocalDate.now(), parts[3]);
            assertEquals("ENTER EXPIRATION DATE", parts[4]);
            assertEquals(userID2, parts[0]);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
