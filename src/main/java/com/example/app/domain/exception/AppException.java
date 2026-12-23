package com.example.app.domain.exception;

// Своя ошибка приложения
public class AppException extends Exception {

    public AppException(String message) {
        super(message);
    }
}
