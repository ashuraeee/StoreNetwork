package com.example.app.application.dto;

// Данные магазина для окна
public class StoreDto {

    private int id;
    private String name;
    private String city;
    private String street;

    public StoreDto(int id, String name, String city, String street) {
        this.id = id;
        this.name = name;
        this.city = city;
        this.street = street;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public String getStreet() {
        return street;
    }

    // Этот текст виден в выпадающем списке
    @Override
    public String toString() {
        return name;
    }
}
