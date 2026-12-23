package com.example.app.domain.entity;

// Техника: наценка 20%
public class TechProduct extends Product {

    public TechProduct(int id, String name, double price, int quantity, int storeId) {
        super(id, name, price, quantity, storeId);
    }

    @Override
    public String getType() {
        return "Техника";
    }

    @Override
    public double getFinalPrice() {
        return getPrice() + getPrice() * 20 / 100;
    }
}
