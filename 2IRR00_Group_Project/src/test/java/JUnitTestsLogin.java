import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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
    void setup() {
        dummyLoginInfo = new HashMap<>();
        dummyLoginInfo.put("testUser", "testPass");
        loginUI = new LoginUI(dummyLoginInfo);
    }

    @Test
    void resetButtonClearsField() {
        loginUI.getUserField().setText("MetaForum");
        loginUI.getPasswordField().setText("3.155");

        loginUI.getResetButton().doClick();

        assertEquals("", loginUI.getUserField().getText());
        assertEquals("", new String(loginUI.getPasswordField().getPassword()));
    }

    @Test
    void loginWithValidCredentials() {
        loginUI.getUserField().setText("Atlas");
        loginUI.getPasswordField().setText("Jelly");
    }

}
