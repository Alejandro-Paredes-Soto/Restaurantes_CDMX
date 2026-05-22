package com.example.restaurantes_cdmx.model;

public class Products {
    private String name;
    private double price;
    private String description;
    private String imageUrl;

    public Products(String name, double price, String description, String imageUrl) {
        this.name = name;
        this.price = price;
        this.description = description;
        this.imageUrl = imageUrl;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getDescription() { return description; }
    public String getImageUrl() { return imageUrl; }
}