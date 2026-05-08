package com.example.hitcapp;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class Product implements Serializable {
    private int id;
    @SerializedName("title")
    private String name;
    private double price;
    private String description;
    private String category;
    private String image;

    public Product(String name, double price, String image) {
        this.name = name;
        this.price = price;
        this.image = image;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getPrice() { 
        return String.format("%,.0f VNĐ", price * 23000); // Giả sử quy đổi sang VNĐ
    }
    public double getRawPrice() { return price; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }
    public String getImageUrl() { return image; }
}