package com.mountreach.civicsan;

public class SmartProrityModel {

    public static int calculatePriorityScore(String issue,
                                             int reportCount,
                                             int daysPending,
                                             boolean isPublic,
                                             boolean isImportantLocation) {

        int baseWeight = getBaseWeight(issue);

        int reportFactor = (reportCount - 1) * 10;
        if (reportFactor < 0) reportFactor = 0;

        int timeFactor = daysPending * 5;
        int publicBonus = isPublic ? 20 : 0;
        int locationBonus = isImportantLocation ? 15 : 0;

        return baseWeight + reportFactor + timeFactor + publicBonus + locationBonus;
    }

    private static int getBaseWeight(String issue) {
        switch (issue) {
            case "Overflow":
                return 50;
            case "No Water":
                return 40;
            case "Broken Tap":
                return 30;
            case "Dirty Floor":
                return 20;
            case "Garbage":
                return 10;
            default:
                return 5;
        }
    }

    public static String getPriorityLevel(int score) {
        if (score >= 100) return "CRITICAL";
        if (score >= 61) return "HIGH";
        if (score >= 31) return "MEDIUM";
        return "LOW";
    }

    public static int getPriorityColor(int score) {
        if (score >= 100) return 0xFFD32F2F;  // Red
        if (score >= 61) return 0xFFFF5722;   // Orange
        if (score >= 31) return 0xFFFFC107;   // Yellow
        return 0xFF4CAF50;                    // Green
    }
}