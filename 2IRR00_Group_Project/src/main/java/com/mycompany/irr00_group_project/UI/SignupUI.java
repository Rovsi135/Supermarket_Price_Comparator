package com.mycompany.irr00_group_project.UI;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileWriter;
import java.io.IOException;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import com.mycompany.irr00_group_project.App;

/**
 * This class represents the Sign-Up UI screen of the grocery comparison app.
 * <p>
 * Users can input their username, password, and confirm their password to
 * create an account. This screen also handles writing the account data to a
 * file and basic input validation.
 * <p>
 * Extends {@link BackgroundPanel} to apply a custom background image.
 * <p>
 * This class implements {@link ActionListener} to respond to button clicks.
 */
public class SignupUI extends BackgroundPanel implements ActionListener {

    private final RoundedButton backBtn = new RoundedButton("Login", "#004e54", "#f3fffb");
    private final RoundedButton signupBtn = new RoundedButton("Sign Up", "#004e54", "#f3fffb");

    private final JTextField usernameFld = new JTextField();
    private final JPasswordField passwordFld = new JPasswordField();
    private final JPasswordField confirmPasswordFld = new JPasswordField();

    private final JLabel titleLabel = new JLabel("Create Account");
    private final JLabel outputLbl = new JLabel();

    /**
     * Constructs the Sign-Up UI panel, laying out all fields and components.
     * Applies styling and connects buttons to action listeners.
     */
    public SignupUI() {

        super("2IRR00_Group_Project\\src\\main\\java\\com\\resources\\bg2.PNG");

        this.setPreferredSize(new Dimension(400, 750));

        this.setLayout(null);
        this.setOpaque(false);

        Font customFont = RoundedButton.customFont().deriveFont(Font.BOLD, 18f);
        Font fieldFont = RoundedButton.customFont().deriveFont(Font.PLAIN, 14f);

        // Title
        titleLabel.setText("Create Account");
        titleLabel.setFont(customFont.deriveFont(23.6f));
        titleLabel.setForeground(Color.decode("#002C36"));
        titleLabel.setBounds(98, 180, 210, 30);
        add(titleLabel);

        // Fields
        createLabel("Username:", 240);
        usernameFld.setBounds(50, 270, 295, 35);
        textField(usernameFld, fieldFont);

        createLabel("Password:", 320);
        passwordFld.setBounds(50, 350, 295, 35);
        textField(passwordFld, fieldFont);

        createLabel("Confirm Password:", 400);
        confirmPasswordFld.setBounds(50, 430, 295, 35);
        textField(confirmPasswordFld, fieldFont);

        // Buttons
        signupBtn.setBounds(50, 540, 295, 40);
        backBtn.setBounds(50, 590, 295, 40);
        signupBtn.setFont(fieldFont);
        backBtn.setFont(fieldFont);

        signupBtn.addActionListener(this);
        backBtn.addActionListener(this);

        add(signupBtn);
        add(backBtn);

        // Output label
        outputLbl.setBounds(50, 480, 300, 40); // shift below confirm password
        outputLbl.setFont(fieldFont);
        outputLbl.setForeground(Color.RED);
        add(outputLbl);

    }

    /**
     * Handles button events for "Sign Up" and "Login" buttons.
     *
     * @param e the ActionEvent triggered by the button press
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == backBtn) {
            App.loadLoginPage();
        }

        if (e.getSource() == signupBtn) {

            if (passwordFld.getPassword().length == 0) {
                // TODO: instead of Sout, output this in a textField
                outputLbl.setText("Please enter a password.");
                return;
            }

            if (usernameFld.getText().isBlank()) {
                outputLbl.setText("Please enter a valid username.");
                return;
            }

            // check for space
            if (usernameFld.getText().contains(" ")) {
                outputLbl.setText("Username cannot contain spaces.");
                return;
            }

            String usernameTxt = usernameFld.getText();
            char[] passwordTxt = passwordFld.getPassword();
            System.out.println(passwordTxt);
            char[] confirmPasswordTxt = confirmPasswordFld.getPassword();

            // Check if id already exists
            // Check if the password and confirm password matches
            if (checkNewID(usernameTxt) && checkIfPasswordsMatch(passwordTxt, confirmPasswordTxt)) {
                addAccountToFile(usernameTxt, passwordTxt);
                App.idAndPasswords.fetchInfo();
                outputLbl.setForeground(new Color(0, 128, 0));
                outputLbl.setText("Account created successfully.");

            } else {

                outputLbl.setText("<html>This username already exists"
                        + " or your passwords don't match.</html>");
                outputLbl.setText("<html>This username already exists"
                        + " or your passwords don't match.</html>");

            }
            // write new account to the txt file

        }

    }

    /**
     * Writes a new account to the IdandPasswords.txt file.
     * <p>
     * Public for testing purposes.
     *
     * @param usernameTxt the username to add
     * @param passwordtxt the password to associate
     */
    public void addAccountToFile(String usernameTxt, char[] passwordtxt) {

        try (FileWriter fw = new FileWriter(
                "2IRR00_Group_Project/data/IDandPasswords.txt", true)) {
            // added an empty third field, reserved for the preferred stores setting
            fw.write("\n" + usernameTxt + " " + new String(passwordtxt) + " \n");

        } catch (IOException e) {
            e.printStackTrace();

        }
    }

    /**
     * Checks whether the password and confirm password fields match.
     * <p>
     * Public for testing purposes.
     *
     * @param password   the original password
     * @param cfPassword the confirmation password
     * @return true if they match and contain no spaces, false otherwise
     */
    public boolean checkIfPasswordsMatch(char[] password, char[] cfPassword) {

        if (password.length == 0 || cfPassword.length == 0) {
            return false;
        }

        if (password.length != cfPassword.length) {
            return false;
        }

        for (int i = 0; i < password.length; i++) {
            if ((password[i] != cfPassword[i]) || password[i] == ' ') {
                return false;

            }
        }

        return true;
    }

    /**
     * Checks if the provided username already exists.
     * <p>
     * Public for testing purposes.
     *
     * @param usernameTxt the username to validate
     * @return true if the username is available, false if it already exists
     */
    public boolean checkNewID(String usernameTxt) {
        if (usernameTxt.length() == 0) {
            return false;
        }
        return !App.idAndPasswords.getLoginInfo().containsKey(usernameTxt);
    }

    /**
     * Helper method to create and style a label for a field.
     *
     * @param text the label text
     * @param y    the vertical y-coordinate
     */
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
}
