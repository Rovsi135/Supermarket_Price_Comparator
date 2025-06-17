/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.irr00_group_project;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

import javax.swing.JFrame;

import com.mycompany.irr00_group_project.Controller.PriceComparisonEngine;
import com.mycompany.irr00_group_project.Model.StoreType;
import com.mycompany.irr00_group_project.Service.DatabaseAccessor;
import com.mycompany.irr00_group_project.Service.IDandPasswords;
import com.mycompany.irr00_group_project.Service.ItemRepository;
import com.mycompany.irr00_group_project.UI.GroceryListUI;
import com.mycompany.irr00_group_project.UI.GroceryOutputUI;
import com.mycompany.irr00_group_project.UI.InventoryUI;
import com.mycompany.irr00_group_project.UI.LoginUI;
import com.mycompany.irr00_group_project.UI.SignupUI;

public class App {

    // for saving preferred stores
    public static String preferredStoreLine = "";
    public static String loggedInUserID = "";

    static JFrame frame = new JFrame();
    public static IDandPasswords idAndPasswords = new IDandPasswords();

    public static void main(String[] args) {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        // 1) Prepare a realistic set of stores (LinkedHashSet to preserve order)
        Set<StoreType> stores = new LinkedHashSet<>();
        stores.add(StoreType.AH);
        stores.add(StoreType.JUMBO);
        stores.add(StoreType.PLUS);

        // 2) Sample grocery list: name → quantity
        Map<String, Integer> sampleList = new HashMap<>();
        sampleList.put("Milk", 2);
        sampleList.put("Eggs", 999);
        sampleList.put("Cola", 1);

        // 3) Wire real repository & engine
        ItemRepository repo = new DatabaseAccessor();
        PriceComparisonEngine engine = new PriceComparisonEngine(repo);

        // 4) Instantiate your UI
        GroceryOutputUI ui = new GroceryOutputUI(stores, sampleList, repo, engine);

        // 5) Put it in a frame and show
        JFrame frame = new JFrame("GroceryOutputUI Test");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.getContentPane().add(ui);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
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

    public static void loadGroceryOutput(Set<StoreType> selectedStores, Map<String, Integer> selectedGroceryList) {
        ItemRepository itemRepo = new DatabaseAccessor();
        PriceComparisonEngine compEngine = new PriceComparisonEngine(itemRepo);
        GroceryOutputUI groceryOutputPage = new GroceryOutputUI(
                selectedStores, selectedGroceryList, itemRepo, compEngine);
        frame.getContentPane().removeAll();
        frame.add(groceryOutputPage);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public static JFrame getFrame() {
        return frame;
    }
}
