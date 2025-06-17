package com.mycompany.irr00_group_project.UI;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import com.mycompany.irr00_group_project.App;

public class LoginUI extends BackgroundPanel implements ActionListener {

    private RoundedButton loginBtn = new RoundedButton("Login", "#004e54", "#f3fffb");
    private RoundedButton signupBtn = new RoundedButton("Sign Up", "#004e54", "#f3fffb");

    private JTextField usernameFld = new JTextField();
    private JPasswordField passwordFld = new JPasswordField();

    private JLabel titleLabel = new JLabel("Login");
    private JLabel messageLabel = new JLabel();

    HashMap<String, String> logininfo = new HashMap<String, String>();

    public LoginUI(HashMap<String, String> loginInfoOriginal) {
        super("2IRR00_Group_Project\\src\\main\\java\\com\\resources\\bg2.PNG");

        // FIXME: The preffered size is hardcoded.
        // this.setBackground(Color.WHITE);
        this.setPreferredSize(new Dimension(400, 750));
        // this.setFocusable(true);
        // this.setVisible(true);
        this.setLayout(null);
        this.setOpaque(false);

        logininfo = loginInfoOriginal;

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
        }

        if (e.getSource() == loginBtn) {

            // check the credentials using the logininfo map, proceed if correct
            String userID = usernameFld.getText();
            String password = String.valueOf(passwordFld.getPassword());

            if (logininfo.containsKey(userID)) {
                if (logininfo.get(userID).equals(password)) {
                    messageLabel.setForeground(new Color(0, 128, 0));
                    messageLabel.setText("Login successful.");

                    // reads the IDandPasswords.txt file, stores the
                    // user's preferred store in App.preferredStoreline
                    try (BufferedReader reader = new BufferedReader(new FileReader(
                            "2IRR00_Group_Project/data/IDandPasswords.txt"))) {

                        String line;
                        while ((line = reader.readLine()) != null) {
                            String[] parts = line.split(" ");
                            if (parts.length >= 2
                                    && parts[0].equals(userID)
                                    && parts[1].equals(password)) {

                                if (parts.length == 3 && !parts[2].isBlank()) {
                                    App.preferredStoreLine = parts[2]; // example: "JUMBO,AH"
                                } else {
                                    App.preferredStoreLine = "";
                                }
                                break;
                            }
                        }
                    } catch (IOException ex) {
                        ex.printStackTrace();
                    }

                    App.loggedInUserID = userID;
                    App.loadGroceryListPage();

                } else {
                    messageLabel.setForeground(Color.red);
                    messageLabel.setText("Incorrect password.");
                }
            } else {
                messageLabel.setForeground(Color.red);
                messageLabel.setText("Username is not found.");
            }
        }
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
