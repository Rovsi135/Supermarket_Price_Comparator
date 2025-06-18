package com.mycompany.irr00_group_project.Model;

/**
 * Enum representing the supported grocery store types.
 * 
 * This enum is used to identify and distinguish between
 * different grocery stores in the application when setting
 * user preferences or matching store-specific data.
 */
public enum StoreType {
    AH,
    PLUS,
    JUMBO;

    @Override
    public String toString() {
        // Convert the constant name to Title Case

        String lower;
        if (name().equals("AH")) {
            lower = "Albert Heijn";
        } else {
            lower = name().toLowerCase();
        }

        return Character.toUpperCase(lower.charAt(0)) + lower.substring(1);
    }
}