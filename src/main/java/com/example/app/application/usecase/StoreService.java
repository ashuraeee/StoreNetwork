package com.example.app.application.usecase;

import com.example.app.application.dto.StoreDto;
import com.example.app.domain.entity.Product;
import com.example.app.domain.entity.Store;
import com.example.app.domain.exception.AppException;
import com.example.app.domain.repository.ProductRepository;
import com.example.app.domain.repository.StoreRepository;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

// Логика магазинов
public class StoreService implements StoreUseCase {

    private StoreRepository storeRepository;
    private ProductRepository productRepository;

    public StoreService(StoreRepository storeRepository, ProductRepository productRepository) {
        this.storeRepository = storeRepository;
        this.productRepository = productRepository;
    }

    @Override
    public List<StoreDto> getAll() throws AppException {
        List<StoreDto> result = new ArrayList<>();
        for (Store store : storeRepository.getAll()) {
            result.add(new StoreDto(store.getId(), store.getName(),
                    store.getAddress().getCity(), store.getAddress().getStreet()));
        }
        return result;
    }

    @Override
    public void add(StoreDto dto) throws AppException {
        storeRepository.add(toStore(dto));
    }

    @Override
    public void update(StoreDto dto) throws AppException {
        storeRepository.update(toStore(dto));
    }

    @Override
    public void delete(int id) throws AppException {
        for (Product product : productRepository.getAll()) {
            if (product.getStoreId() == id) {
                throw new AppException("Сначала удалите товары этого магазина");
            }
        }
        storeRepository.delete(id);
    }

    // Set: города без повторов
    @Override
    public Set<String> getCities() throws AppException {
        Set<String> cities = new HashSet<>();
        for (Store store : storeRepository.getAll()) {
            cities.add(store.getAddress().getCity());
        }
        return cities;
    }

    // Map: название магазина -> стоимость товаров
    @Override
    public Map<String, Double> getReport() throws AppException {
        List<Product> products = productRepository.getAll();
        Map<String, Double> report = new LinkedHashMap<>();
        for (Store store : storeRepository.getAll()) {
            for (Product product : products) {
                if (product.getStoreId() == store.getId()) {
                    store.addProduct(product);
                }
            }
            report.put(store.getId() + ". " + store.getName(), store.getTotal());
        }
        return report;
    }

    // Проверка и перевод DTO в сущность
    private Store toStore(StoreDto dto) throws AppException {
        if (dto.getName().isBlank() || dto.getCity().isBlank() || dto.getStreet().isBlank()) {
            throw new AppException("Заполните все поля");
        }
        return new Store(dto.getId(), dto.getName(), dto.getCity(), dto.getStreet());
    }
}
