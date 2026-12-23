package com.example.app.presentation.controller;

import com.example.app.application.dto.ProductDto;
import com.example.app.application.usecase.ProductUseCase;
import com.example.app.domain.exception.AppException;

import java.util.List;

// Принимает данные из окна и вызывает use case
public class ProductController {

    private ProductUseCase useCase;

    public ProductController(ProductUseCase useCase) {
        this.useCase = useCase;
    }

    public List<ProductDto> getAll() throws AppException {
        return useCase.getAll();
    }

    public void add(String name, String type, String price, String quantity, int storeId)
            throws AppException {
        useCase.add(toDto(0, name, type, price, quantity, storeId));
    }

    public void update(int id, String name, String type, String price, String quantity, int storeId)
            throws AppException {
        useCase.update(toDto(id, name, type, price, quantity, storeId));
    }

    public void delete(int id) throws AppException {
        useCase.delete(id);
    }

    // Текст из полей переводим в числа
    private ProductDto toDto(int id, String name, String type, String price, String quantity, int storeId)
            throws AppException {
        try {
            return new ProductDto(id, name, type, Double.parseDouble(price),
                    Integer.parseInt(quantity), storeId);
        } catch (NumberFormatException e) {
            throw new AppException("Цена и количество должны быть числами");
        }
    }
}
