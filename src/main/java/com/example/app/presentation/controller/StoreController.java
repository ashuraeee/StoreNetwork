package com.example.app.presentation.controller;

import com.example.app.application.dto.StoreDto;
import com.example.app.application.usecase.StoreUseCase;
import com.example.app.domain.exception.AppException;

import java.util.List;
import java.util.Map;
import java.util.Set;

// Принимает данные из окна и вызывает use case
public class StoreController {

    private StoreUseCase useCase;

    public StoreController(StoreUseCase useCase) {
        this.useCase = useCase;
    }

    public List<StoreDto> getAll() throws AppException {
        return useCase.getAll();
    }

    public void add(String name, String city, String street) throws AppException {
        useCase.add(new StoreDto(0, name, city, street));
    }

    public void update(int id, String name, String city, String street) throws AppException {
        useCase.update(new StoreDto(id, name, city, street));
    }

    public void delete(int id) throws AppException {
        useCase.delete(id);
    }

    public Set<String> getCities() throws AppException {
        return useCase.getCities();
    }

    public Map<String, Double> getReport() throws AppException {
        return useCase.getReport();
    }
}
