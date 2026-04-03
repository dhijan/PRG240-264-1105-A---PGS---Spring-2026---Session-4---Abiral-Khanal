package com.example.dto;

import com.example.model.Product;

public class ProductResponseDTO {
    private int id;
    private String name;
    private int price;
    private String notes;

    public ProductResponseDTO(int id, String name, int price, String notes) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.notes = notes;
    }

    public static ProductResponseDTO from(Product p) {
        return new ProductResponseDTO(p.getId(), p.getName(), p.getPrice(), p.getNotes());
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getPrice() { return price; }
    public String getNotes() { return notes; }
}
