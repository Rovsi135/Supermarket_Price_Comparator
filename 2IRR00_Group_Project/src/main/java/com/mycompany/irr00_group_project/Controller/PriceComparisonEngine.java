package com.mycompany.irr00_group_project.Controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.print.DocFlavor.STRING;

//class to compaer item prices across preferred stores
public class PriceComparisonEngine {

    // quantity of item and preffered stores
    private HashMap<String, Integer> itemQuantities;
    private List<String> preferredStores;

    
    public PriceComparisonEngine(HashMap<String, Integer> itemQuantities, List<String> preferredStores) {
        this.itemQuantities = itemQuantities;
        this.preferredStores = preferredStores;
    }
}
