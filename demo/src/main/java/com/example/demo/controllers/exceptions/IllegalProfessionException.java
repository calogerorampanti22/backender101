package com.example.demo.controllers.exceptions;

public class IllegalProfessionException extends RuntimeException {
    public IllegalProfessionException(String message) {
        super(message);
    }
}
