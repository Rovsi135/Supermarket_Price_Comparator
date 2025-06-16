import javax.swing.SwingUtilities;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.mycompany.irr00_group_project.App;
import com.mycompany.irr00_group_project.UI.GroceryListUI;
import com.mycompany.irr00_group_project.UI.LoginUI;
import com.mycompany.irr00_group_project.UI.SignupUI;

/**
 * Class to test whether all pages are correctly loaded.
 */
public class JUnitTestsApp {

    /**
     * Happens before every test. Clears User ID and preferred stores, 
     * so new tests can be performed.
     */
    @BeforeEach
    public void setup() {
        App.loggedInUserID = "";
        App.preferredStoreLine = "";
    }

    @Test
    public void testInitialStaticValues() {
        assertEquals("", App.loggedInUserID);
        assertEquals("", App.preferredStoreLine);
    }

    @Test
    public void testLoadLoginPage() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            App.loadLoginPage();
            assertTrue(App.getFrame().getContentPane().getComponent(0) instanceof LoginUI);
        });
    }

    @Test
    public void testLoadSignupPage() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            App.loadSignupPage();
            assertTrue(App.getFrame().getContentPane().getComponent(0) instanceof SignupUI);
        });
    }

    @Test
    public void testLoadGroceryListPage() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            App.loadGroceryListPage();
            assertTrue(App.getFrame().getContentPane().getComponent(0) instanceof GroceryListUI);
        });
    }
}

