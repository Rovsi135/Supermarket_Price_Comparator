package com.mycompany.irr00_group_project.Controller;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

import com.mycompany.irr00_group_project.Service.DatabaseAccessor;
import java.util.List;

import com.mycompany.irr00_group_project.Model.Item;
import com.mycompany.irr00_group_project.Model.StoreType;

//class to compare item prices across preferred stores
public class PriceComparisonEngine {

    private HashMap<Item, Integer> ahMap = new HashMap<>();
    private HashMap<Item, Integer> jumboMap = new HashMap<>();
    private HashMap<Item, Integer> plusMap = new HashMap<>();

    public PriceComparisonEngine() {
        DatabaseAccessor DBacc = new DatabaseAccessor();
        List<Item> allItemInfo = DBacc.getAllItemInfo();

        for(Item item : )

    }   

    private StoreType findCheapestStore(){

    }

}
