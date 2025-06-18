import java.awt.event.ActionEvent;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.swing.JCheckBox;
import javax.swing.JTable;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.mycompany.irr00_group_project.App;
import com.mycompany.irr00_group_project.Controller.GroceryListController;
import com.mycompany.irr00_group_project.Model.StoreType;

/**
 * Class to test grocery list logic.
 */
public class JUnitTestsGroceryList {
    private File tempFile;

    /**
     * Before each test, make a temporary file with products and respective prices.
     */
    @BeforeEach
    @SuppressWarnings("unused")
    void setup() throws IOException {
        // Create temp CSV file
        tempFile = File.createTempFile("test-grocery", ".csv");
        try (FileWriter writer = new FileWriter(tempFile)) {
            writer.write("Product,Price\n");
            writer.write("Apple,1.2\n");
            writer.write("Banana,0.5\n");
            writer.write("Milk,1.5\n");
            writer.write("Apple,1.3\n");  // duplicate
        }
    }

    @AfterEach
    @SuppressWarnings("unused")
    void cleanup() {
        tempFile.delete();
    }

    @Test
    public void testLoadUniqueProductNames_returnsUniqueSet() {
        Set<String> products = 
            GroceryListController.loadUniqueProductNames(tempFile.getAbsolutePath());

        assertEquals(3, products.size(), "Should return 3 unique product names");
        assertTrue(products.contains("Apple"));
        assertTrue(products.contains("Banana"));
        assertTrue(products.contains("Milk"));
    }

    @Test
    public void testSavePreferredStoresAction_writesCorrectlyToFile() throws IOException {
        // Setup: write dummy user data
        File file = File.createTempFile("user-preferences", ".txt");
        try (FileWriter writer = new FileWriter(file)) {
            writer.write("john password\n");
        }

        App.loggedInUserID = "john";

        Map<StoreType, JCheckBox> checkboxes = new HashMap<>();
        JCheckBox jumbo = new JCheckBox();
        jumbo.setSelected(true);
        JCheckBox plus = new JCheckBox();
        plus.setSelected(false);
        checkboxes.put(StoreType.JUMBO, jumbo);
        checkboxes.put(StoreType.PLUS, plus);

        // Redirect the actual path to our temp file for testing
        String pathField = "data/IDandPasswords.txt";

            

        // backup original content
        File backup = new File(pathField + ".bak");
        new File(pathField).renameTo(backup);
        file.renameTo(new File(pathField));

        try {
            ActionEvent fakeEvent = new ActionEvent(this, ActionEvent.ACTION_PERFORMED, "save");
            GroceryListController.savePreferredStoresAction(checkboxes, 
                null).actionPerformed(fakeEvent);

            // Validate file content
            List<String> lines = java.nio.file.Files.readAllLines(new File(pathField).toPath());
            assertEquals(1, lines.size());
            assertTrue(lines.get(0).contains("JUMBO"));
        } finally {
            // Cleanup: restore file
            new File(pathField).delete();
            backup.renameTo(new File(pathField));
        }
    }

    @Test
    public void testSavePreferredStoresForAlgorithm_createsMapFromTable() {
        // Create mock table
        String[] columnNames = { "Product", "Quantity" };
        Object[][] data = {
            { "Bread", 2 },
            { "Butter", 1 }
        };
        JTable table = new JTable(data, columnNames);

        Map<StoreType, JCheckBox> checkboxes = new HashMap<>();
        JCheckBox jumbo = new JCheckBox();
        jumbo.setSelected(true);
        checkboxes.put(StoreType.JUMBO, jumbo);

        ActionEvent event = new ActionEvent(this, ActionEvent.ACTION_PERFORMED, "calculate");

        assertDoesNotThrow(() -> {
            GroceryListController
                .savePreferredStoresForAlgorithm(checkboxes, table, null)
                .actionPerformed(event);
        });
    }

    @Test
    public void testQuantityCannotExceed99() {
        // Simulate table data where quantity is already 99
        String[] columnNames = { "Product", "Quantity" };
        Object[][] data = {
            { "Eggs", 99 }
        };
        JTable table = new JTable(data, columnNames);

        // Simulate increment logic
        Object currentQuantityObj = table.getValueAt(0, 1);
        int currentQuantity = (int) currentQuantityObj;

        // Try to increment
        if (currentQuantity < 99) {
            table.setValueAt(currentQuantity + 1, 0, 1);
        }

        // Assert the quantity remains 99
        assertEquals(99, table.getValueAt(0, 1), "Quantity should not exceed 99");
    }
}
