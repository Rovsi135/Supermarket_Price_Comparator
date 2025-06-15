/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.irr00_group_project;

import javax.swing.JFrame;

import com.mycompany.irr00_group_project.Service.IDandPasswords;
import com.mycompany.irr00_group_project.UI.GroceryListUI;
import com.mycompany.irr00_group_project.UI.LoginUI;
import com.mycompany.irr00_group_project.UI.SignupUI;

import com.mycompany.irr00_group_project.UI.InventoryUI;

public class App {

    // for saving preferred stores
    public static String preferredStoreLine = "";
    public static String loggedInUserID = "";

    static JFrame frame = new JFrame();
    public static IDandPasswords idAndPasswords = new IDandPasswords();

    public static void main(String[] args) {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        loadPantryPage();
    }

    public static void loadLoginPage() {
        LoginUI loginPage = new LoginUI(idAndPasswords.getLoginInfo());
        frame.getContentPane().removeAll();
        frame.add(loginPage);
        frame.pack();        
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public static void loadHomePage() {
        System.out.println("Home page loaded successfully");
    }

    public static void loadPantryPage() {
        InventoryUI pantryPage = new InventoryUI();
        frame.getContentPane().removeAll();
        frame.add(pantryPage);
        frame.pack();
        frame.getContentPane().revalidate();
        frame.getContentPane().repaint();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public static void loadGroceryListPage() {
        GroceryListUI groceryPage = new GroceryListUI();
        frame.getContentPane().removeAll();
        frame.add(groceryPage);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

    }

    public static void loadSignupPage() {
        SignupUI signupPage = new SignupUI();
        frame.getContentPane().removeAll();
        frame.add(signupPage);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
