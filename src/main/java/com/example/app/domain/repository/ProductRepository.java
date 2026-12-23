package com.example.app.domain.repository;

import com.example.app.domain.entity.Product;
import com.example.app.domain.exception.AppException;

import java.util.List;

public interface ProductRepository {

    List<Product> getAll() throws AppException;

    void add(Product product) throws AppException;

    void update(Product product) throws AppException;

    void delete(int id) throws AppException;
}
