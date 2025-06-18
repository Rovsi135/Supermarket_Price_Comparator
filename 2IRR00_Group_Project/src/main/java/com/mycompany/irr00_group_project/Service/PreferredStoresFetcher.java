package com.mycompany.irr00_group_project.Service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import com.mycompany.irr00_group_project.App;

/**
 * This class reads the login file to find a user’s preferred store.
 * 
 * It looks for the matching user ID and password,
 * then sets the preferred store value in the preferredStoreLine field.
 * 
 * The class only has static methods and doesn’t store any data itself.
 */
public class PreferredStoresFetcher {
    
    /**
     * Reads the user's preferred store from the login file.
     */
    public static void fetchPreferredStores(String userID, String password) {
        try (BufferedReader reader = new BufferedReader(new FileReader(
                "2IRR00_Group_Project/src/main/resources/IDandPasswords.txt"))) {

            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(" ");
                if (parts.length >= 2
                        && parts[0].equals(userID)
                        && parts[1].equals(password)) {

                    App.preferredStoreLine = (parts.length == 3 && !parts[2].isBlank())
                            ? parts[2]
                            : "";
                    break;
                }
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
