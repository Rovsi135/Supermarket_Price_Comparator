package com.mycompany.irr00_group_project.Service;

import java.awt.Frame;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Scanner;

public class IDandPasswords {

    HashMap<String, String> logininfo = new HashMap<String, String>();

    public IDandPasswords() {
        // logininfo.put("melisa", "parola");
        // logininfo.put("a", "1");
        // logininfo.put("rovsan", "rovsi135");
        // logininfo.put("monkey", "ilikebanana");

        fetchInfo();
    }

    public HashMap getLoginInfo() {
        return logininfo;
    }

    public void fetchInfo() {
        // Assuming file is in format:
        // ID Password
        // Rovshan rovsi135
        // Rovshan Ayyubov rovsi135 **IS INVALID**
        try (Scanner sc = new Scanner(new FileReader(
                "2IRR00_Group_Project/src/main/java/com/mycompany/irr00_group_project/Service/IDandPasswords.txt"))) {

            while (sc.hasNext()) {
                logininfo.put(sc.next(), sc.next());
            }
            sc.close();

        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
