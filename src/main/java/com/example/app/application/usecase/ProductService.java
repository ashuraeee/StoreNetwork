package com.example.app.application.usecase;

import com.example.app.application.dto.ProductDto;
import com.example.app.domain.entity.Product;
import com.example.app.domain.entity.ProductFactory;
import com.example.app.domain.entity.Store;
import com.example.app.domain.exception.AppException;
import com.example.app.domain.repository.ProductRepository;
import com.example.app.domain.repository.StoreRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Логика товаров
public class ProductService implements ProductUseCase {

    private ProductRepository productRepository;
    private StoreRepository storeRepository;

    public ProductService(ProductRepository productRepository, StoreRepository storeRepository) {
        this.productRepository = productRepository;
        this.storeRepository = storeRepository;
    }

    @Override
    public List<ProductDto> getAll() throws AppException {
        // Map: id магазина -> название
        Map<Integer, String> storeNames = new HashMap<>();
        for (Store store : storeRepository.getAll()) {
            storeNames.put(store.getId(), store.getName());
        }

        List<ProductDto> result = new ArrayList<>();
        for (Product product : productRepository.getAll()) {
            result.add(new ProductDto(product.getId(), product.getName(), product.getType(),
                    product.getPrice(), product.getQuantity(), product.getStoreId(),
                    product.getFinalPrice(), storeNames.get(product.getStoreId())));
        }
        return result;
    }

    @Override
    public void add(ProductDto dto) throws AppException {
        productRepository.add(toProduct(dto));
    }

    @Override
    public void update(ProductDto dto) throws AppException {
        productRepository.update(toProduct(dto));
    }

    @Override
    public void delete(int id) throws AppException {
        productRepository.delete(id);
    }

    // Проверка и перевод DTO в сущность
    private Product toProduct(ProductDto dto) throws AppException {
        if (dto.getName().isBlank()) {
            throw new AppException("Введите название товара");
        }
        if (dto.getPrice() <= 0) {
            throw new AppException("Цена должна быть больше 0");
        }
        if (dto.getQuantity() < 0) {
            throw new AppException("Количество не может быть меньше 0");
        }
        return ProductFactory.create(dto.getType(), dto.getId(), dto.getName(),
                dto.getPrice(), dto.getQuantity(), dto.getStoreId());
    }
}
