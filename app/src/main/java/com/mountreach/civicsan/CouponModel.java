package com.mountreach.civicsan;

public class CouponModel {

    private String city;
    private int pointsRequired;
    private int imageResId;   // ✅ image added
    private boolean isUnlocked;

    public CouponModel(String city, int pointsRequired, int imageResId) {
        this.city = city;
        this.pointsRequired = pointsRequired;
        this.imageResId = imageResId;
        this.isUnlocked = false;
    }

    public String getCity() {
        return city;
    }

    public int getPointsRequired() {
        return pointsRequired;
    }

    public int getImageResId() {
        return imageResId;
    }

    public boolean isUnlocked() {
        return isUnlocked;
    }

    public void setUnlocked(boolean unlocked) {
        isUnlocked = unlocked;
    }

    public int getRequiredCoins() {
        return pointsRequired;
    }
}