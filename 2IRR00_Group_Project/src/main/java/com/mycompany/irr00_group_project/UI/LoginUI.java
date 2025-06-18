package com.mycompany.irr00_group_project.UI;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import com.mycompany.irr00_group_project.App;
import com.mycompany.irr00_group_project.Service.PreferredStoresFetcher;

/**
 * The {@code LoginUI} class represents the login screen of the grocery
 * comparison app.
 * <p>
 * It allows users to enter their credentials (username and password),
 * verifies them against stored values, and transitions to the main application
 * upon successful login.
 * <p>
 * Additionally, it retrieves any saved preferred store data from the
 * credentials file and
 * updates the application's global state accordingly.
 * <p>
 * This UI includes:
 * <ul>
 * <li>A username and password input field</li>
 * <li>Login and sign-up buttons</li>
 * <li>A feedback label for displaying success or error messages</li>
 * </ul>
 * <p>
 * The class extends {@link BackgroundPanel} to include a custom background
 * image,
 * and implements {@link ActionListener} to handle button interaction.
 *
 *
 */
public class LoginUI extends BackgroundPanel implements ActionListener {

    // UI Components
    private final RoundedButton loginBtn = new RoundedButton("Login", "#004e54", "#f3fffb");
    private final RoundedButton signupBtn = new RoundedButton("Sign Up", "#004e54", "#f3fffb");

    private final JTextField usernameFld = new JTextField();
    private final JPasswordField passwordFld = new JPasswordField();

    private final JLabel titleLabel = new JLabel("Login");
    private final JLabel messageLabel = new JLabel();

    // Stores the login credentials passed in from App
    HashMap<String, String> loginInfo = new HashMap<>();

    /**
     * Constructs the Login UI and lays out all components (buttons, fields,
     * labels).
     *
     * @param loginInfoOriginal a map of valid usernames and passwords passed from
     *                          App
     */
    public LoginUI(HashMap<String, String> loginInfoOriginal) {
        super("2IRR00_Group_Project\\src\\main\\java\\com\\resources\\bg2.PNG");

        // this.setBackground(Color.WHITE);
        this.setPreferredSize(new Dimension(400, 750));
        // this.setFocusable(true);
        // this.setVisible(true);
        this.setLayout(null);
        this.setOpaque(false);

        loginInfo = loginInfoOriginal;

        Font customFont = RoundedButton.customFont().deriveFont(Font.BOLD, 18f);
        Font fieldFont = RoundedButton.customFont().deriveFont(Font.PLAIN, 14f);

        // Title
        titleLabel.setFont(customFont.deriveFont(23.6f));
        titleLabel.setForeground(Color.decode("#002C36"));
        titleLabel.setBounds(150, 180, 100, 30);
        add(titleLabel);

        // Fields
        createLabel("Username:", 240);
        usernameFld.setBounds(50, 270, 295, 35);
        textField(usernameFld, fieldFont);

        createLabel("Password:", 320);
        passwordFld.setBounds(50, 350, 295, 35);
        textField(passwordFld, fieldFont);

        // Buttons
        loginBtn.setBounds(50, 460, 295, 40);
        loginBtn.setFont(fieldFont);

        signupBtn.setBounds(50, 510, 295, 40);
        signupBtn.setFont(fieldFont);

        loginBtn.addActionListener(this);
        signupBtn.addActionListener(this);

        add(loginBtn);
        add(signupBtn);

        // Message
        messageLabel.setBounds(50, 400, 300, 30);
        messageLabel.setFont(fieldFont);
        messageLabel.setForeground(Color.RED);
        add(messageLabel);
    }

    private void createLabel(String text, int y) {
        JLabel label = new JLabel(text);
        label.setBounds(50, y, 260, 25);
        label.setFont(RoundedButton.customFont().deriveFont(Font.PLAIN, 15f));
        label.setForeground(Color.decode("#002C36"));
        add(label);
    }

    private void textField(JTextField field, Font font) {

        field.setFont(font);
        field.setForeground(Color.decode("#002C36"));
        field.setBackground(Color.WHITE);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.decode("#e6e6e6"), 2, true),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        add(field);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == signupBtn) {
            App.loadSignupPage();
            return;
        }

        if (e.getSource() == loginBtn) {
            handleLogin();
        }
    }

    /**
     * Handles the login logic.
     */
    private void handleLogin() {
        String userID = usernameFld.getText();
        String password = String.valueOf(passwordFld.getPassword());

        if (!loginInfo.containsKey(userID)) {
            showError("Username is not found.");
            return;
        }

        if (!loginInfo.get(userID).equals(password)) {
            showError("Incorrect password.");
            return;
        }

        // At this point: login success
        messageLabel.setForeground(new Color(0, 128, 0));
        messageLabel.setText("Login successful.");

        PreferredStoresFetcher.fetchPreferredStores(userID, password);
        App.loggedInUserID = userID;
        App.loadGroceryListPage();
    }

    /**
     * Displays an error message on the login screen.
     */
    private void showError(String message) {
        messageLabel.setForeground(Color.RED);
        messageLabel.setText(message);
    }

    public JTextField getUserField() {
        return usernameFld;
    }

    public JPasswordField getPasswordField() {
        return passwordFld;
    }

    public RoundedButton getLoginBtn() {
        return loginBtn;
    }

    public JLabel getMsgLabel() {
        return messageLabel;
    }

    // public JButton getResetButton() {
    // return resetButton;
    // }
}
