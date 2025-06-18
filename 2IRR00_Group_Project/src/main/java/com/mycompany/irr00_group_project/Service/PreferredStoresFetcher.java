package com.mycompany.irr00_group_project.Service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import com.mycompany.irr00_group_project.App;

/**
 * The {@code PreferredStoresFetcher} class provides a utility method for
 * retrieving
 * a user's preferred store configuration from the ID and password file.
 * <p>
 * It reads from the file {@code IDandPasswords.txt}, identifies the matching
 * line for
 * the given username and password, and updates the
 * {@link App#preferredStoreLine} field
 * accordingly.
 * <p>
 * This class is intended for static access only and does not maintain any
 * internal state.
 *
 * 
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
            ex.printStackTrace(); // Optional: show in GUI instead
        }
    }
}
