package com.example.app;

import com.example.app.application.usecase.ProductService;
import com.example.app.application.usecase.StoreService;
import com.example.app.domain.repository.ProductRepository;
import com.example.app.domain.repository.StoreRepository;
import com.example.app.infrastructure.datasource.DatabaseConfig;
import com.example.app.infrastructure.repository.ProductRepositoryImpl;
import com.example.app.infrastructure.repository.StoreRepositoryImpl;
import com.example.app.presentation.controller.ProductController;
import com.example.app.presentation.controller.StoreController;
import com.example.app.presentation.ui.MainFrame;

import javax.swing.*;
import java.io.IOException;

// Точка входа: создаём все объекты и соединяем слои
public class Main {

    public static void main(String[] args) throws IOException {
        DatabaseConfig config = DatabaseConfig.getInstance();

        StoreRepository storeRepository = new StoreRepositoryImpl(config);
        ProductRepository productRepository = new ProductRepositoryImpl(config);

        StoreService storeService = new StoreService(storeRepository, productRepository);
        ProductService productService = new ProductService(productRepository, storeRepository);

        StoreController storeController = new StoreController(storeService);
        ProductController productController = new ProductController(productService);

        SwingUtilities.invokeLater(() -> new MainFrame(storeController, productController).setVisible(true));
    }
}
