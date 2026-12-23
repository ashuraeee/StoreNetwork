package com.example.app.domain.entity;

// Общий родитель: у всех сущностей есть id
public abstract class BaseEntity {

    private int id;

    public BaseEntity(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }
}
