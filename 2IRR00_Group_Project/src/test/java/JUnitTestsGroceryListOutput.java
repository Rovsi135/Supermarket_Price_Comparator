import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.mycompany.irr00_group_project.Service.DatabaseAccessor;

/**
 * Class to test grocery list logic.
 */
public class JUnitTestsGroceryListOutput {
    private File tempFile;

    /**
     * Before each test, make a temporary file with products and respective prices.
     */
    @BeforeEach
    void setup() throws IOException {
        // Create temp CSV file
        tempFile = File.createTempFile("test-grocery", ".csv");
        try (FileWriter writer = new FileWriter(tempFile)) {
            writer.write("Product,Price\n");
            writer.write("Apple,1.2\n");
            writer.write("Banana,0.5\n");
            writer.write("Milk,1.5\n");
            writer.write("Apple,1.3\n"); // duplicate
        }
    }

    @AfterEach
    void cleanup() {
        tempFile.delete();
    }

    @Test
    public void testDatabaseAccessorPrinted(){
        DatabaseAccessor dbAcc = new DatabaseAccessor();
        dbAcc.printGroceryItems();
    }
}
