package com.example.app.domain.entity;

// Еда: наценка 10%
public class FoodProduct extends Product {

    public FoodProduct(int id, String name, double price, int quantity, int storeId) {
        super(id, name, price, quantity, storeId);
    }

    @Override
    public String getType() {
        return "Еда";
    }

    @Override
    public double getFinalPrice() {
        return getPrice() + getPrice() * 10 / 100;
    }
}
