package com.mycompany.irr00_group_project.Service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;

/**
 * Service class that loads user IDs and passwords from a local file.
 * 
 * It reads the `IDandPasswords.txt` file and stores the credentials in a
 * HashMap for easy access during login.
 */
public class IDandPasswords {

    HashMap<String, String> logininfo = new HashMap<>();

    /**
     * Constructs a new IDandPasswords instance and loads login information
     * from the file.
     */
    public IDandPasswords() {
        fetchInfo();
    }

    /**
     * Returns the stored login information mapping user IDs to passwords.
     * 
     * @return a HashMap with user IDs as keys and passwords as values.
     */
    public HashMap<String, String> getLoginInfo() {
        return logininfo;
    }

    /**
     * Reads the login information from `IDandPasswords.txt` and fills the
     * internal map.
     * 
     * Skips blank lines and logs any malformed lines.
     */
    public void fetchInfo() {
        try (BufferedReader reader = new BufferedReader(new FileReader(
                "2IRR00_Group_Project/src/main/resources/IDandPasswords.txt"))) {

            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isBlank())
                    continue;

                String[] parts = line.split(" ");
                if (parts.length >= 2) {
                    logininfo.put(parts[0], parts[1]);
                } else {
                    System.out.println("Skipping malformed line: " + line);
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
