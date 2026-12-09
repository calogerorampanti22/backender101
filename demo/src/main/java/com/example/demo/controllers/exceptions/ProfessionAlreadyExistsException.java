package com.example.demo.controllers.exceptions;

public class ProfessionAlreadyExistsException extends RuntimeException {
    public ProfessionAlreadyExistsException(String message) {
        super(message);
    }
}
