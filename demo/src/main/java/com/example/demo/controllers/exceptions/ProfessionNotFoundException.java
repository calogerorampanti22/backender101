package com.example.demo.controllers.exceptions;

public class ProfessionNotFoundException extends RuntimeException {
    public ProfessionNotFoundException(String message) {
        super(message);
    }
}
