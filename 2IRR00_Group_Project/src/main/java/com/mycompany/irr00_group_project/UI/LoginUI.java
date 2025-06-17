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

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import com.mycompany.irr00_group_project.App;

public class LoginUI extends JPanel implements ActionListener {

    JButton loginButton = new JButton("Login");
    JButton resetButton = new JButton("Reset");
    JButton signupButton = new JButton("SignUp");
    JTextField userIDField = new JTextField();
    JPasswordField userPasswordField = new JPasswordField();

    JLabel userIDLabel = new JLabel("userID:");
    JLabel userPasswordLabel = new JLabel("password:");
    JLabel messageLabel = new JLabel();

    HashMap<String, String> logininfo = new HashMap<String, String>();

    public LoginUI(HashMap<String, String> loginInfoOriginal) {

        // FIXME: The preffered size is hardcoded.
        this.setPreferredSize(new Dimension(400, 750));
        // size 400 750
        this.setBackground(Color.WHITE);
        this.setFocusable(true);
        this.setVisible(true);
        this.setLayout(null);

        logininfo = loginInfoOriginal;

        userIDLabel.setBounds(50, 100, 75, 25);
        userPasswordLabel.setBounds(50, 150, 75, 25);

        messageLabel.setBounds(125, 250, 250, 350);
        messageLabel.setFont(new Font(null, Font.ITALIC, 25));

        userIDField.setBounds(125, 100, 300, 25);
        userPasswordField.setBounds(125, 150, 300, 25);

        loginButton.setBounds(125, 200, 100, 25);
        loginButton.setFocusable(false); // optional
        loginButton.addActionListener(this);

        resetButton.setBounds(225, 200, 100, 25);
        resetButton.setFocusable(false); // optional
        resetButton.addActionListener(this);

        signupButton.setBounds(325, 200, 100, 25);
        signupButton.setFocusable(false); // optional
        signupButton.addActionListener(this);

        this.add(userIDLabel);
        this.add(userPasswordLabel);
        this.add(messageLabel);
        this.add(userIDField);
        this.add(userPasswordField);
        this.add(loginButton);
        this.add(resetButton);
        this.add(signupButton);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == resetButton) {
            userIDField.setText("");
            userPasswordField.setText("");
        }

        if (e.getSource() == signupButton) {
            App.loadSignupPage();
        }

        if (e.getSource() == loginButton) {

            // check the credentials using the logininfo map, proceed if correct
            String userID = userIDField.getText();
            String password = String.valueOf(userPasswordField.getPassword());

            if (logininfo.containsKey(userID)) {
                if (logininfo.get(userID).equals(password)) {
                    messageLabel.setForeground(Color.green);
                    messageLabel.setText("login successful");

                    // reads the IDandPasswords.txt file and stores the user's preferred store in App.preferredStoreline
                    try (BufferedReader reader = new BufferedReader(new FileReader(
                            "2IRR00_Group_Project/data/IDandPasswords.txt"))) {
                                

                        String line;
                        while ((line = reader.readLine()) != null) {
                            String[] parts = line.split(" ");
                            if (parts.length >= 2 && parts[0].equals(userID) && parts[1].equals(password)) {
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
                    messageLabel.setText("wrong password");
                }
            } else {
                messageLabel.setForeground(Color.red);
                messageLabel.setText("username not found");
            }
        }
    }

    public JTextField getUserField() {
        return userIDField;
    }

    public JPasswordField getPasswordField() {
        return userPasswordField;
    }

    public JButton getResetButton() {
        return resetButton;
    }
}
