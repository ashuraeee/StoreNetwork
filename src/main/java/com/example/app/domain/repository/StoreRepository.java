package com.example.app.domain.repository;

import com.example.app.domain.entity.Store;
import com.example.app.domain.exception.AppException;

import java.util.List;

public interface StoreRepository {

    List<Store> getAll() throws AppException;

    void add(Store store) throws AppException;

    void update(Store store) throws AppException;

    void delete(int id) throws AppException;
}
