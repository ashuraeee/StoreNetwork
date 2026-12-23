package com.example.app.infrastructure.repository;

import com.example.app.domain.entity.Product;
import com.example.app.domain.entity.ProductFactory;
import com.example.app.domain.exception.AppException;
import com.example.app.domain.repository.ProductRepository;
import com.example.app.infrastructure.datasource.DatabaseConfig;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// SQL-запросы к таблице products
public class ProductRepositoryImpl implements ProductRepository {

    private DatabaseConfig config;

    public ProductRepositoryImpl(DatabaseConfig config) {
        this.config = config;
    }

    @Override
    public List<Product> getAll() throws AppException {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM products ORDER BY id";
        try (Connection connection = config.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                products.add(ProductFactory.create(result.getString("type"), result.getInt("id"),
                        result.getString("name"), result.getDouble("price"),
                        result.getInt("quantity"), result.getInt("store_id")));
            }
        } catch (SQLException e) {
            throw new AppException("Ошибка базы: " + e.getMessage());
        }
        return products;
    }

    @Override
    public void add(Product product) throws AppException {
        String sql = "INSERT INTO products (name, type, price, quantity, store_id) VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = config.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, product.getName());
            statement.setString(2, product.getType());
            statement.setDouble(3, product.getPrice());
            statement.setInt(4, product.getQuantity());
            statement.setInt(5, product.getStoreId());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new AppException("Ошибка базы: " + e.getMessage());
        }
    }

    @Override
    public void update(Product product) throws AppException {
        String sql = "UPDATE products SET name = ?, type = ?, price = ?, quantity = ?, store_id = ? WHERE id = ?";
        try (Connection connection = config.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, product.getName());
            statement.setString(2, product.getType());
            statement.setDouble(3, product.getPrice());
            statement.setInt(4, product.getQuantity());
            statement.setInt(5, product.getStoreId());
            statement.setInt(6, product.getId());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new AppException("Ошибка базы: " + e.getMessage());
        }
    }

    @Override
    public void delete(int id) throws AppException {
        String sql = "DELETE FROM products WHERE id = ?";
        try (Connection connection = config.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new AppException("Ошибка базы: " + e.getMessage());
        }
    }
}
