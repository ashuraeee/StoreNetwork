package com.example.app.domain.entity;

import java.util.ArrayList;
import java.util.List;

// Магазин сети
public class Store extends BaseEntity {

    private String name;
    private Address address;
    private List<Product> products = new ArrayList<>();

    public Store(int id, String name, String city, String street) {
        super(id);
        this.name = name;
        this.address = new Address(city, street);
    }

    public String getName() {
        return name;
    }

    public Address getAddress() {
        return address;
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    // Стоимость всех товаров магазина
    public double getTotal() {
        double total = 0;
        for (Product product : products) {
            total += product.getFinalPrice() * product.getQuantity();
        }
        return total;
    }
}
