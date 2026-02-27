package com.mountreach.civicsan.model;

public class ToiletModel {

    String id;
    String name;
    String location;
    String status;
    double latitude;
    double longitude;

    public ToiletModel(String id, String name, String location, String status,
                       double latitude, double longitude) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.status = status;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getLocation() { return location; }
    public String getStatus() { return status; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
}