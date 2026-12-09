package com.example.demo.controllers.exceptions;

public class IllegalInitialException extends RuntimeException {
    public IllegalInitialException(String message) {
        super(message);
    }
}
