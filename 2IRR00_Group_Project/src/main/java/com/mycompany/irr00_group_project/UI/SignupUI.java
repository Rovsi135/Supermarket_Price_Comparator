package com.mycompany.irr00_group_project.UI;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileWriter;
import java.io.IOException;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import com.mycompany.irr00_group_project.App;

public class SignupUI extends JPanel implements ActionListener {
    JButton backBtn = new JButton("Back");
    JButton signupBtn = new JButton("Sign Up");
    JTextField IDFld = new JTextField();
    JPasswordField passwordFld = new JPasswordField();
    JPasswordField confirmPasswordFld = new JPasswordField();
    JLabel IDLbl = new JLabel("ID: ");
    JLabel passwordLbl = new JLabel("Password:");
    JLabel confirmPasswordLbl = new JLabel("Confirm");
    JLabel confirmPasswordLbl2 = new JLabel("password:");
    JLabel outputLbl = new JLabel();

    public SignupUI() {
        this.setPreferredSize(new Dimension(400, 750));
        this.setBackground(Color.WHITE);
        this.setFocusable(true);
        this.setVisible(true);
        this.setLayout(null);

        IDLbl.setBounds(50, 100, 75, 25);
        passwordLbl.setBounds(50, 150, 75, 25);
        confirmPasswordLbl.setBounds(50, 180, 75, 25);
        confirmPasswordLbl2.setBounds(50, 200, 75, 25);
        outputLbl.setBounds(125, 250, 1000, 350);
        outputLbl.setFont(new Font(null, Font.ITALIC, 25));
        outputLbl.setForeground(Color.RED);

        IDFld.setBounds(125, 100, 300, 25);
        passwordFld.setBounds(125, 150, 300, 25);
        confirmPasswordFld.setBounds(125, 200, 300, 25);

        backBtn.setBounds(125, 250, 100, 25);
        backBtn.setFocusable(false);// optional
        backBtn.addActionListener(this);

        signupBtn.setBounds(225, 250, 100, 25);
        signupBtn.setFocusable(false);// optional
        signupBtn.addActionListener(this);

        this.add(backBtn);
        this.add(signupBtn);
        this.add(IDFld);
        this.add(passwordFld);
        this.add(confirmPasswordFld);
        this.add(IDLbl);
        this.add(passwordLbl);
        this.add(confirmPasswordLbl);
        this.add(confirmPasswordLbl2);
        this.add(outputLbl);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == backBtn) {
            App.loadLoginPage();
        }

        if (e.getSource() == signupBtn) {

            if (passwordFld.getPassword().length == 0) {
                // TODO: instead of Sout, output this in a textField
                outputLbl.setText("Please enter a password");
                return;
            }

            if (IDFld.getText().isBlank()) {
                outputLbl.setText("Please enter a valid ID");
                return;
            }

            // check for space
            if (IDFld.getText().contains(" ")) {
                outputLbl.setText("Username cannot contain spaces.");
                return;
            }

            String IDTxt = IDFld.getText();
            char[] passwordTxt = passwordFld.getPassword();
            System.out.println(passwordTxt);
            char[] confirmPasswordTxt = confirmPasswordFld.getPassword();

            // Check if id already exists
            // Check if the password and confirm password matches
            if (checkNewID(IDTxt) && checkIfPasswordsMatch(passwordTxt, confirmPasswordTxt)) {
                addAccountToFile(IDTxt, passwordTxt);
                App.idAndPasswords.fetchInfo();
                outputLbl.setText("Account created");

            } else {

                outputLbl.setText("This ID already exists, or your passwords dont match");
            }
            // write new account to the txt file

        }

    }

    public void addAccountToFile(String IDTxt, char[] passwordtxt) {

        try (FileWriter fw = new FileWriter(
                "2IRR00_Group_Project/data/IDandPasswords.txt",
                true)) {
            // added an empty third field, reserved for the preferred stores setting
            fw.write("\n" + IDTxt + " " + new String(passwordtxt) + " \n");

        } catch (IOException e) {
            e.printStackTrace();

        }

    }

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

    public boolean checkNewID(String IDTxt) {
        if (IDTxt.length() == 0) {
            return false;
        }
        return !App.idAndPasswords.getLoginInfo().containsKey(IDTxt);
    }

}
