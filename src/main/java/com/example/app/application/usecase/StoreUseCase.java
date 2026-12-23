package com.example.app.application.usecase;

import com.example.app.application.dto.StoreDto;
import com.example.app.domain.exception.AppException;

import java.util.List;
import java.util.Map;
import java.util.Set;

// Что можно делать с магазинами
public interface StoreUseCase {

    List<StoreDto> getAll() throws AppException;

    void add(StoreDto dto) throws AppException;

    void update(StoreDto dto) throws AppException;

    void delete(int id) throws AppException;

    Set<String> getCities() throws AppException;

    Map<String, Double> getReport() throws AppException;
}
