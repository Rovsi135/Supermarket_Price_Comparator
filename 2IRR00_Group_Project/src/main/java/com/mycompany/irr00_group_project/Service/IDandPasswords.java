package com.mycompany.irr00_group_project.Service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;

public class IDandPasswords {

    HashMap<String, String> logininfo = new HashMap<>();

    public IDandPasswords() {

        fetchInfo();
    }

    public HashMap<String, String> getLoginInfo() {
        return logininfo;
    }

    //
    public void fetchInfo() {
        try (BufferedReader reader = new BufferedReader(new FileReader(
                "2IRR00_Group_Project/src/main/resources/IDandPasswords.txt"))) {

            // skips blank lines
            // if a line has less than two parts, it logs a msg and skips that line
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
