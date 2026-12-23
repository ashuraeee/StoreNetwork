package com.example.app.application.dto;

// Данные товара для окна
public class ProductDto {

    private int id;
    private String name;
    private String type;
    private double price;
    private double finalPrice;
    private int quantity;
    private int storeId;
    private String storeName;

    // Для добавления и изменения
    public ProductDto(int id, String name, String type, double price, int quantity, int storeId) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.price = price;
        this.quantity = quantity;
        this.storeId = storeId;
    }

    // Для показа в таблице
    public ProductDto(int id, String name, String type, double price, int quantity, int storeId,
                      double finalPrice, String storeName) {
        this(id, name, type, price, quantity, storeId);
        this.finalPrice = finalPrice;
        this.storeName = storeName;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public double getPrice() {
        return price;
    }

    public double getFinalPrice() {
        return finalPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getStoreId() {
        return storeId;
    }

    public String getStoreName() {
        return storeName;
    }
}
