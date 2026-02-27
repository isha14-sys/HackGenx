package com.mountreach.civicsan.retrofit;


import com.google.gson.annotations.SerializedName;

public class ResponseModel {

    @SerializedName("status")
    private boolean status;

    @SerializedName("message")
    private String message;

    public boolean isStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }
}