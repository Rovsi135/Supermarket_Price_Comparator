package com.mycompany.irr00_group_project.Controller;

import java.util.Map;
import java.util.Set;

import com.mycompany.irr00_group_project.Model.StoreType;

//class to compare item prices across preferred stores
public class PriceComparisonEngine {

    public void comparePrices(Map<String, Integer> groceryList, Set<StoreType> selectedStores) {
       
        // testing for now
        System.out.println("Selected stores: " + selectedStores);
        System.out.println("Grocery list:");

        for (Map.Entry<String, Integer> entry : groceryList.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        // add actual logic here
    }

}
