package com.example.model;

public class Product {
    private int id;
    private String name;
    private int price;
    private String notes;
    private String tagline;
    private String imageUrl;

    public Product(int id, String name, int price, String notes) {
        this(id, name, price, notes, "", "");
    }

    public Product(int id, String name, int price, String notes, String tagline, String imageUrl) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.notes = notes != null ? notes : "";
        this.tagline = tagline != null ? tagline : "";
        this.imageUrl = imageUrl != null ? imageUrl : "";
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getPrice() { return price; }
    public String getNotes() { return notes; }
    public String getTagline() { return tagline; }
    public String getImageUrl() { return imageUrl; }

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setPrice(int price) { this.price = price; }
    public void setNotes(String notes) { this.notes = notes; }
    public void setTagline(String tagline) { this.tagline = tagline; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}
