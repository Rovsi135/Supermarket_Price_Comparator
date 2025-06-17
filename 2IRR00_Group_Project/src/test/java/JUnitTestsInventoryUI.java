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
 * Class to test  InventoryUI components and functionality
 * by simulating user input.
 */
public class JUnitTestsInventoryUI {

    private InventoryUI inventoryUI;
    private DefaultTableModel model;

    /**
     * Before each test, construct a new instance of inventoryUI.
     * Allow time between each instance creation.
     */
    @BeforeEach
    @SuppressWarnings("CallToPrintStackTrace")
        public void setUp() {
            inventoryUI = new InventoryUI();
            model = inventoryUI.getTableModel();
        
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
            inventoryUI.addItem("Milk", expirationDate);

            // Adds 1 row, correct item name and quantity == 1
            assertEquals(1, model.getRowCount()); 
            assertEquals("Milk", model.getValueAt(0, 0)); 
            assertEquals(1, model.getValueAt(0, 1));
        }

    @Test
        public void testCorrectExpirationDateDisplayed() {
            LocalDate expirationDate = LocalDate.of(2030, 8, 4);
            inventoryUI.addItem("Beans", expirationDate);
            assertEquals(expirationDate, model.getValueAt(0, 2)); 
        }

    @Test
        public void testNotNearExpirationMessage() {
            LocalDate expirationDate = LocalDate.now().plusDays(6);
            inventoryUI.addItem("Beans", expirationDate);

            // message displayed when expiration date is more than 5 days away
            assertEquals("No", model.getValueAt(0, 3)); 
        }

    @Test
        public void testNearExpirationMessage() {
            LocalDate expirationDate = LocalDate.now().plusDays(5);
            inventoryUI.addItem("Beans", expirationDate);

            // message displayed when expiration date is less than or exactly 5 days away
            assertEquals("⚠ NEAR EXPIRY ⚠", model.getValueAt(0, 3)); 
        }
    
    @Test
        public void testExpiredMessage() {
            LocalDate expirationDate = LocalDate.now().plusDays(-1);
            inventoryUI.addItem("Beans", expirationDate);

            // message displayed when expiration date is in the past
            assertEquals("⚠ EXPIRED ⚠", model.getValueAt(0, 3)); 
        }


    @Test
        public void testAddingSameItemIncreasesQuantity() {
            LocalDate expirationDate = LocalDate.now().plusDays(3);
            inventoryUI.addItem("Soy Sauce", expirationDate);
            inventoryUI.addItem("Soy Sauce", expirationDate);

            // Row count should stay 1, quantity should equal 2
            assertEquals(1, model.getRowCount()); 
            assertEquals("Soy Sauce", model.getValueAt(0, 0)); 
            assertEquals(2, model.getValueAt(0, 1));
        }

    @Test
        public void testAddingSameItemDifferentExpDateAddsRow() {
            LocalDate expirationDate1 = LocalDate.now().plusDays(3);
            LocalDate expirationDate2 = LocalDate.now().plusDays(5);
            inventoryUI.addItem("Milk", expirationDate1);
            inventoryUI.addItem("Milk", expirationDate2);

            // 2 rows with same item name and quantity == 1
            assertEquals(2, model.getRowCount()); 
            assertEquals("Milk", model.getValueAt(0, 0)); 
            assertEquals("Milk", model.getValueAt(1, 0)); 
            assertEquals(1, model.getValueAt(0, 1));
            assertEquals(1, model.getValueAt(1, 1));
        }

    
    @Test
        public void testAddItemToFileCreatesCorrectContent() throws IOException {

            File tempFile = File.createTempFile("InventoryTest", ".txt");
            tempFile.deleteOnExit();
            String filePath = tempFile.getPath();

            // Add test data
            inventoryUI.addItemToFile("Corn", 5, filePath);
            inventoryUI.addItemToFile("Ketchup", 99, filePath);

            try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
                String line;

                // Check lines added to temporary file
                line = reader.readLine();
                String[] parts = line.split(",", -1);
                assertEquals("Corn", parts[0]);
                assertEquals(5, parts[1]);
                assertEquals(LocalDate.now(), parts[2]);
                assertEquals("ENTER EXPIRATION DATE", parts[3]);

                line = reader.readLine();
                parts = line.split(",", -1);
                assertEquals("Ketchup", parts[0]);
                assertEquals(99, parts[1]);
                assertEquals(LocalDate.now(), parts[2]);
                assertEquals("ENTER EXPIRATION DATE", parts[3]);
                } catch (IOException e) {
                    e.printStackTrace();
                }
        }
}
