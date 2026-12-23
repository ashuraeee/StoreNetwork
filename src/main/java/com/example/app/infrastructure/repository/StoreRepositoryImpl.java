package com.example.app.infrastructure.repository;

import com.example.app.domain.entity.Store;
import com.example.app.domain.exception.AppException;
import com.example.app.domain.repository.StoreRepository;
import com.example.app.infrastructure.datasource.DatabaseConfig;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// SQL-запросы к таблице stores
public class StoreRepositoryImpl implements StoreRepository {

    private DatabaseConfig config;

    public StoreRepositoryImpl(DatabaseConfig config) {
        this.config = config;
    }

    @Override
    public List<Store> getAll() throws AppException {
        List<Store> stores = new ArrayList<>();
        String sql = "SELECT * FROM stores ORDER BY id";
        try (Connection connection = config.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                stores.add(new Store(result.getInt("id"), result.getString("name"),
                        result.getString("city"), result.getString("street")));
            }
        } catch (SQLException e) {
            throw new AppException("Ошибка базы: " + e.getMessage());
        }
        return stores;
    }

    @Override
    public void add(Store store) throws AppException {
        String sql = "INSERT INTO stores (name, city, street) VALUES (?, ?, ?)";
        try (Connection connection = config.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, store.getName());
            statement.setString(2, store.getAddress().getCity());
            statement.setString(3, store.getAddress().getStreet());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new AppException("Ошибка базы: " + e.getMessage());
        }
    }

    @Override
    public void update(Store store) throws AppException {
        String sql = "UPDATE stores SET name = ?, city = ?, street = ? WHERE id = ?";
        try (Connection connection = config.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, store.getName());
            statement.setString(2, store.getAddress().getCity());
            statement.setString(3, store.getAddress().getStreet());
            statement.setInt(4, store.getId());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new AppException("Ошибка базы: " + e.getMessage());
        }
    }

    @Override
    public void delete(int id) throws AppException {
        String sql = "DELETE FROM stores WHERE id = ?";
        try (Connection connection = config.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new AppException("Ошибка базы: " + e.getMessage());
        }
    }
}
