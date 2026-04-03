package com.example.dto;

public class CartItemResponseDTO {
    private int productId;
    private String name;
    private int price;
    private int quantity;
    private int total;

    public CartItemResponseDTO(int productId, String name, int price, int quantity) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.total = price * quantity;
    }

    public int getProductId() { return productId; }
    public String getName() { return name; }
    public int getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public int getTotal() { return total; }
}
