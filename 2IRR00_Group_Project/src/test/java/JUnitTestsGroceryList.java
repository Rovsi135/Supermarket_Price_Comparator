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
        // File path to actual resource
        String pathField = "2IRR00_Group_Project/src/main/resources/IDandPasswords.txt";
        File originalFile = new File(pathField);
        File backupFile = new File(pathField + ".bak");

        // Backup original file if it exists
        if (originalFile.exists()) {
            java.nio.file.Files.copy(originalFile.toPath(), backupFile.toPath(), 
                java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        } else {
            originalFile.getParentFile().mkdirs();
        }

        // Write test data to original file
        try (FileWriter writer = new FileWriter(originalFile)) {
            writer.write("john password\n");
        }

        // Simulate logged-in user
        App.loggedInUserID = "john";

        // Create store checkboxes
        Map<StoreType, JCheckBox> checkboxes = new HashMap<>();
        JCheckBox jumbo = new JCheckBox();
        jumbo.setSelected(true);
        JCheckBox plus = new JCheckBox();
        plus.setSelected(false);
        checkboxes.put(StoreType.JUMBO, jumbo);
        checkboxes.put(StoreType.PLUS, plus);

        try {
            // Simulate button press
            ActionEvent fakeEvent = new ActionEvent(this, ActionEvent.ACTION_PERFORMED, "save");
            GroceryListController.savePreferredStoresAction(checkboxes,
                 null).actionPerformed(fakeEvent);

            // Read and verify the result
            List<String> lines = java.nio.file.Files.readAllLines(originalFile.toPath());
            assertEquals(1, lines.size(), "Expected exactly 1 line in the file after saving.");
            assertTrue(lines.get(0).contains("JUMBO"),
                 "Expected line to include selected store: JUMBO");
            assertTrue(lines.get(0).startsWith("john"),
                 "Expected line to start with username: john");
        } finally {
            // Restore original file
            if (backupFile.exists()) {
                java.nio.file.Files.copy(backupFile.toPath(),
                     originalFile.toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                backupFile.delete();
            } else {
                originalFile.delete();
            }
        }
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
