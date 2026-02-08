package com.ska26.accountservices.model;

public enum AccountTypes {

    FREE("Free Tier", 0),
    STANDARD("Standard Subscription", 1),
    PREMIUM("Premium Subscription", 2),
    FAMILY("Family Plan", 4),
    STUDENT("Student Discount Plan", 1),
    ENTERPRISE("Enterprise Account", 50),
    TRIAL("Trial Account", 0),
    GUEST("Guest Access", 0);

    private final String description;
    private final int maxProfiles;

    // 🔹 Constructor (init)
    AccountTypes(String description, int maxProfiles) {
        this.description = description;
        this.maxProfiles = maxProfiles;
    }

    // 🔹 Getter methods
    public String getDescription() {
        return description;
    }

    public int getMaxProfiles() {
        return maxProfiles;
    }

    // 🔹 Utility method: check if paid tier
    public boolean isPaidTier() {
        return this != FREE && this != TRIAL && this != GUEST;
    }

    // 🔹 Utility method: upgrade path
    public AccountTypes upgrade() {
        switch (this) {
            case FREE: return STANDARD;
            case STANDARD: return PREMIUM;
            case PREMIUM: return FAMILY;
            case FAMILY: return ENTERPRISE;
            default: return this; // No upgrade available
        }
    }

    // 🔹 Static init method: find by name safely
    public static AccountTypes fromString(String type) {
        try {
            return AccountTypes.valueOf(type.toUpperCase());
        } catch (IllegalArgumentException e) {
            return GUEST; // default fallback
        }
    }
}