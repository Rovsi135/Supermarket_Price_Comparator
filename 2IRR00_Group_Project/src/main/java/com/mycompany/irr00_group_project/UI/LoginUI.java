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

public class LoginUI extends BackgroundPanel implements ActionListener {

    JButton loginButton = new JButton("Login");
    JButton signupButton = new JButton("Sign Up");
    JTextField userIDField = new JTextField();
    JPasswordField userPasswordField = new JPasswordField();

    JLabel logInLabel = new JLabel("Log In");
    JLabel userIDLabel = new JLabel("Username:");
    JLabel userPasswordLabel = new JLabel("Password:");
    JLabel messageLabel = new JLabel();

    HashMap<String, String> logininfo = new HashMap<String, String>();

    public LoginUI(HashMap<String, String> loginInfoOriginal) {
        super("2IRR00_Group_Project\\src\\main\\java\\com\\resources\\bg2.PNG");
        // FIXME: The preffered size is hardcoded.
        this.setBackground(Color.WHITE);
        this.setPreferredSize(new Dimension(400, 750));
        this.setFocusable(true);
        this.setVisible(true);
        this.setLayout(null);

        logininfo = loginInfoOriginal;

        userIDLabel.setBounds(60, 265, 100, 30);
        userPasswordLabel.setBounds(60, 365, 100, 30);

        messageLabel.setBounds(100, 300, 250, 350);
        messageLabel.setFont(new Font(null, Font.PLAIN, 18));

        logInLabel.setBounds(150, 150, 100, 40);
        logInLabel.setFont(new Font(null, Font.PLAIN, 30));

        userIDField.setBounds(60, 300, 280, 33);
        userPasswordField.setBounds(60, 400, 280, 33);

        loginButton.setBounds(150, 530, 100, 25);
        loginButton.setFocusable(false); // optional
        loginButton.addActionListener(this);

        signupButton.setBounds(150, 570, 100, 25);
        signupButton.setFocusable(false); // optional
        signupButton.addActionListener(this);

        this.add(userIDLabel);
        this.add(userPasswordLabel);
        this.add(messageLabel);
        this.add(logInLabel);
        this.add(userIDField);
        this.add(userPasswordField);
        this.add(loginButton);
        this.add(signupButton);

    }

    @Override
    public void actionPerformed(ActionEvent e) {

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

                    // reads the IDandPasswords.txt file, stores the
                    // user's preferred store in App.preferredStoreline
                    try (BufferedReader reader = new BufferedReader(new FileReader(
                            "2IRR00_Group_Project/src/main/java/com/mycompany/irr00_group_project/Service/IDandPasswords.txt"))) {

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
                    messageLabel.setText("Incorrect password.");
                }
            } else {
                messageLabel.setForeground(Color.red);
                messageLabel.setText("Username is not found.");
            }
        }
    }
}
