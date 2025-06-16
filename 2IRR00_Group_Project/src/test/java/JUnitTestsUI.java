import java.util.Map;

import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.mycompany.irr00_group_project.UI.GroceryListUI;

/**
 * Class to test the UI components and the grocery list input.
 */
public class JUnitTestsUI  {
    
    private GroceryListUI groceryListUI;
    
    /**
     * Before each test, construct a new instance of groceryListUI.
     */
    @BeforeEach
    @SuppressWarnings("CallToPrintStackTrace")
        public void setUp() {
        groceryListUI = new GroceryListUI();
    
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Test
        public void testGetGroceryListAsMapReturnsEmptyMapInitially() {
        Map<String, Integer> result = groceryListUI.getGroceryListAsMap();
        assertTrue(result.isEmpty(), "Expected grocery list to be empty initially");
    }
    
    @Test
    @SuppressWarnings("CallToPrintStackTrace")
        public void testGetGroceryListAsMapWithOneItem() {
        DefaultTableModel model = groceryListUI.getTableModel();
        SwingUtilities.invokeLater(() -> {
            model.addRow(new Object[] { "Banana", 3 });
        });
    
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    
        Map<String, Integer> result = groceryListUI.getGroceryListAsMap();
        assertEquals(1, result.size());
        assertEquals(3, result.get("Banana"));
    }
    
    @Test
    @SuppressWarnings("CallToPrintStackTrace")
        public void testGetGroceryListAsMapWithMultipleItems() {
        DefaultTableModel model = groceryListUI.getTableModel();
        SwingUtilities.invokeLater(() -> {
            model.addRow(new Object[] { "Apple", 2 });
            model.addRow(new Object[] { "Milk", 1 });
            model.addRow(new Object[] { "Bread", 5 });
        });
    
        try {
            Thread.sleep(100); // Wait for EDT
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    
        Map<String, Integer> result = groceryListUI.getGroceryListAsMap();
        assertEquals(3, result.size());
        assertEquals(2, result.get("Apple"));
        assertEquals(1, result.get("Milk"));
        assertEquals(5, result.get("Bread"));
    }
}