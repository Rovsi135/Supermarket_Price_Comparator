/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses
 * /license-default.txt to change this license
 */

package com.mycompany.irr00_group_project;

import java.util.Map;
import java.util.Set;

import javax.swing.JFrame;

import com.mycompany.irr00_group_project.Model.StoreType;
import com.mycompany.irr00_group_project.Service.IDandPasswords;
import com.mycompany.irr00_group_project.UI.GroceryListUI;
import com.mycompany.irr00_group_project.UI.GroceryOutputUI;
import com.mycompany.irr00_group_project.UI.InventoryUI;
import com.mycompany.irr00_group_project.UI.LoginUI;
import com.mycompany.irr00_group_project.UI.SignupUI;

/**
 * The main application entry point for the Irr00 Grocery Comparison tool.
 * <p>
 * Manages the single {@link javax.swing.JFrame} used throughout the app and
 * orchestrates navigation between the various UI screens:
 * <ul>
 *   <li>Login</li>
 *   <li>Signup</li>
 *   <li>Pantry Inventory</li>
 *   <li>Grocery List</li>
 *   <li>Price Comparison Output</li>
 * </ul>
 * <p>
 * Also holds global state such as the currently logged-in user ID and any
 * preferred store settings.
 *
 * @author YourName
 * @version 1.0
 * @since 2025-06-18
 */
public class App {

    // for saving preferred stores
    public static String preferredStoreLine = "";
    public static String loggedInUserID = "";

    static JFrame frame = new JFrame();
    public static IDandPasswords idAndPasswords = new IDandPasswords();

    public static void main(String[] args) {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        loadLoginPage();
    }

    /**
     * Makes sure the login page is loaded after opening the app.
     */
    public static void loadLoginPage() {
        LoginUI loginPage = new LoginUI(idAndPasswords.getLoginInfo());
        frame.getContentPane().removeAll();
        frame.add(loginPage);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    /**
     * Makes sure the pantry page is loaded once the button is pressed.
     */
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

    /**
     * Makes sure the grocery list page is loaded once the user is logged in.
     */
    public static void loadGroceryListPage() {
        GroceryListUI groceryPage = new GroceryListUI();
        frame.getContentPane().removeAll();
        frame.add(groceryPage);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

    }

    /**
     * Makes sure that the sign up page is loaded once the button is pressed.
     */
    public static void loadSignupPage() {
        SignupUI signupPage = new SignupUI();
        frame.getContentPane().removeAll();
        frame.add(signupPage);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    /**
     * Makes sure that the groceryOutput page is loaded after calculate button is
     * pressed.
     * 
     * @param selectedStores      the {@code Set<StoreType>} of stores the user has
     *                            selected
     * @param selectedGroceryList a {@code Map<String,Integer>} mapping each grocery
     *                            item name to the quantity requested
     */
    public static void loadGroceryOutput(Set<StoreType> selectedStores,
            Map<String, Integer> selectedGroceryList) {
        
        GroceryOutputUI groceryOutputPage = new GroceryOutputUI(
                selectedStores, selectedGroceryList);
        frame.getContentPane().removeAll();
        frame.add(groceryOutputPage);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    //Getter for the frame.
    public static JFrame getFrame() {
        return frame;
    }
}
