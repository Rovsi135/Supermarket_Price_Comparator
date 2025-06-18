package com.mycompany.irr00_group_project.Model;

/**
 * Enum representing the supported grocery store types.
 */
public enum StoreType {
    AH,
    PLUS,
    JUMBO;

    /**
     * Returns a user-friendly store name in Title Case.
     *
     * @return formatted store name
     */
    @Override
    public String toString() {
        String lower;
        if (name().equals("AH")) {
            lower = "Albert Heijn";
        } else {
            lower = name().toLowerCase();
        }

        return Character.toUpperCase(lower.charAt(0)) + lower.substring(1);
    }
}
