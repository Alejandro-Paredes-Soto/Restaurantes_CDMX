package com.example.restaurantes_cdmx.model;

public class Restaurant {

    private String name;
    private String address;
    private Boolean isOpen;

    public Restaurant(String name, String address, Boolean isOpen) {
        this.name = name;
        this.address = address;
        this.isOpen = isOpen;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }
}