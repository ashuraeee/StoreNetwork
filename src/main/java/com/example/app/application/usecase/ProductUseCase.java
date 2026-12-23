package com.example.app.application.usecase;

import com.example.app.application.dto.ProductDto;
import com.example.app.domain.exception.AppException;

import java.util.List;

// Что можно делать с товарами
public interface ProductUseCase {

    List<ProductDto> getAll() throws AppException;

    void add(ProductDto dto) throws AppException;

    void update(ProductDto dto) throws AppException;

    void delete(int id) throws AppException;
}
