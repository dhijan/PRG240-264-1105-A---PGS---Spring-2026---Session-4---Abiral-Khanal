package com.example.dto;

import com.example.model.Product;

public class ProductResponseDTO {
    private int id;
    private String name;
    private int price;
    private String notes;
    private String tagline;
    private String imageUrl;

    public ProductResponseDTO(int id, String name, int price, String notes, String tagline, String imageUrl) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.notes = notes;
        this.tagline = tagline;
        this.imageUrl = imageUrl;
    }

    public static ProductResponseDTO from(Product p) {
        return new ProductResponseDTO(p.getId(), p.getName(), p.getPrice(), p.getNotes(), p.getTagline(), p.getImageUrl());
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getPrice() { return price; }
    public String getNotes() { return notes; }
    public String getTagline() { return tagline; }
    public String getImageUrl() { return imageUrl; }
}
