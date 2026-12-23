package com.example.app.domain.entity;

import com.example.app.domain.exception.AppException;

// Паттерн Factory: создаёт нужный вид товара
public class ProductFactory {

    public static Product create(String type, int id, String name, double price,
                                 int quantity, int storeId) throws AppException {
        if (type.equals("Еда")) {
            return new FoodProduct(id, name, price, quantity, storeId);
        }
        if (type.equals("Техника")) {
            return new TechProduct(id, name, price, quantity, storeId);
        }
        throw new AppException("Неизвестный вид товара: " + type);
    }
}
