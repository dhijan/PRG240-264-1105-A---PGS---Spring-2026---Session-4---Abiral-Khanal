package com.example.model;

public class Product {
    private int id;
    private String name;
    private int price;
    private String notes;

    public Product(int id, String name, int price, String notes) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.notes = notes;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getPrice() { return price; }
    public String getNotes() { return notes; }
}
