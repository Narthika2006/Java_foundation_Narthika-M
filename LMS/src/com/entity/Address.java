package com.entity;

public class Address {
    private long id;
    private String city;
    private String state;
    private String pincode;
    public Address(){

    }
    public Address(String pincode, String state, String city, long id) {
        this.pincode = pincode;
        this.state = state;
        this.city = city;
        this.id = id;
    }
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }




}
