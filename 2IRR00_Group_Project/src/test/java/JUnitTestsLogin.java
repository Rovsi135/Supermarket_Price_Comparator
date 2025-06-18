import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.awt.Color;

import com.mycompany.irr00_group_project.UI.LoginUI;

/**
 * Class to test the logic behind the login.
 */
public class JUnitTestsLogin {

    private LoginUI loginUI;
    private HashMap<String, String> dummyLoginInfo;

    /**
     * Ensures before every test that new tests can be performed.
     */
    @BeforeEach
    @SuppressWarnings("unused")
    void setup() {
        dummyLoginInfo = new HashMap<>();
        dummyLoginInfo.put("MetaForum", "3.155");
        loginUI = new LoginUI(dummyLoginInfo);
    }

    @Test
    void loginWithValidCredentials() {
        loginUI.getUserField().setText("Atlas");
        loginUI.getPasswordField().setText("Jelly");
    }

    @Test
    void testLoginWithCorrectCredentials() {
        loginUI.getUserField().setText("MetaForum");
        loginUI.getPasswordField().setText("3.155");

        loginUI.getLoginBtn().doClick();

        assertEquals("Login successful.", loginUI.getMsgLabel().getText());
        assertEquals(new Color(0, 128, 0), loginUI.getMsgLabel().getForeground());
    }

    @Test
    void testLoginWithWrongPassword() {
        loginUI.getUserField().setText("MetaForum");
        loginUI.getPasswordField().setText("Barry");

        loginUI.getLoginBtn().doClick();

        assertEquals("Incorrect password.", loginUI.getMsgLabel().getText());
        assertEquals(java.awt.Color.RED, loginUI.getMsgLabel().getForeground());
    }

    @Test
    void testLoginWithUnknownUser() {
        loginUI.getUserField().setText("Iscream");
        loginUI.getPasswordField().setText("iPhone16ProMax");

        loginUI.getLoginBtn().doClick();

        assertEquals("Username is not found.", loginUI.getMsgLabel().getText());
        assertEquals(java.awt.Color.RED, loginUI.getMsgLabel().getForeground());
    }
}
