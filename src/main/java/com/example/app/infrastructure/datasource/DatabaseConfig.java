package com.example.app.infrastructure.datasource;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

// Паттерн Singleton: один объект с настройками базы
public class DatabaseConfig {

    private static DatabaseConfig instance;
    private Properties properties = new Properties();

    private DatabaseConfig() throws IOException {
        try (InputStream file = DatabaseConfig.class.getResourceAsStream("/db.properties")) {
            properties.load(file);
        }
    }

    public static synchronized DatabaseConfig getInstance() throws IOException {
        if (instance == null) {
            instance = new DatabaseConfig();
        }
        return instance;
    }

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                properties.getProperty("db.url"),
                properties.getProperty("db.user"),
                properties.getProperty("db.password"));
    }
}
