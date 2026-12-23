package com.example.app.domain.entity;

// Товар: общий класс для всех видов
public abstract class Product extends BaseEntity {

    private String name;
    private double price;
    private int quantity;
    private int storeId;

    public Product(int id, String name, double price, int quantity, int storeId) {
        super(id);
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.storeId = storeId;
    }

    public abstract String getType();

    // Цена с наценкой
    public abstract double getFinalPrice();

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getStoreId() {
        return storeId;
    }
}
