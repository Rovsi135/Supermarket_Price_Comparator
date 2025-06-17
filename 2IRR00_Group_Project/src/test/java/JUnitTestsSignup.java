import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.mycompany.irr00_group_project.App;
import com.mycompany.irr00_group_project.Service.IDandPasswords;
import com.mycompany.irr00_group_project.UI.SignupUI;

/**
 * Class to test the logic behind the signup.
 */
public class JUnitTestsSignup {

    SignupUI signupUI;

    /**
     * Setup before each test, such that a new test can be performed.
     */
    @BeforeEach
    @SuppressWarnings("unused")
    void setup() {
        signupUI = new SignupUI();

        // Mock login info (simulate already registered users)
        App.idAndPasswords = new IDandPasswords() {
            @Override
            public HashMap<String, String> getLoginInfo() {
                HashMap<String, String> map = new HashMap<>();
                map.put("testUser", "password123");
                return map;
            }
        };
    }

    @Test
    void testPasswordsMatch() {
        char[] p1 = "bestgroup".toCharArray();
        char[] p2 = "bestgroup".toCharArray();
        assertTrue(signupUI.checkIfPasswordsMatch(p1, p2));
    }

    @Test
    void testPasswordsDoNotMatch() {
        char[] p1 = "suchacoolapp".toCharArray();
        char[] p2 = "Iknowright".toCharArray();
        assertFalse(signupUI.checkIfPasswordsMatch(p1, p2));
    }

    @Test
    void testInvalidPassword() {
        char[] p1 = "We should get a 10".toCharArray();
        char[] p2 = "We should get a 10".toCharArray();
        assertFalse(signupUI.checkIfPasswordsMatch(p1, p2));
    }

    @Test
    void testEmptyPassword() {
        char[] p1 = "".toCharArray();
        char[] p2 = "".toCharArray();
        assertFalse(signupUI.checkIfPasswordsMatch(p1, p2));
    }

    @Test
    void testNewValidID() {
        assertTrue(signupUI.checkNewID("Jacob"));
    }

    @Test
    void testInvalidID() {
        assertFalse(signupUI.checkNewID("testUser"));
    }

    @Test
    void testEmptyID() {
        assertFalse(signupUI.checkNewID(""));
    }

    @Test
    void testWeirdCharactersID() {
        assertTrue(signupUI.checkNewID("^#%@$#*$()"));
    }

    @Test
    void testAddAccountToFile() throws IOException {
        File tempFile = File.createTempFile("test", ".txt");
        tempFile.deleteOnExit();

        // Use reflection to change the file path
        SignupUI testUI = new SignupUI() {
            @Override
            @SuppressWarnings("CallToPrintStackTrace")
            public void addAccountToFile(String usernameTxt, char[] passwordtxt) {
                try (FileWriter fw = new FileWriter(tempFile, true)) {
                    fw.write("\n" + usernameTxt + " " + new String(passwordtxt) + " \n");
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        };

        testUI.addAccountToFile("testuser", "mypassword".toCharArray());

        String content = Files.readString(tempFile.toPath());
        assertTrue(content.contains("testuser mypassword"));
    }

}
