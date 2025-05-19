package com.mycompany.irr00_group_project.Model;

public class Store {
    private StoreType type;
    private String name;
    
    public Store(StoreType type, String name) {
        this.type = type;
        this.name = name;
    }

    // TODO: remove these two if not useful
    public StoreType getType() {
        return this.type;
    }

    public String getName() {
        return this.name;
    }
}
