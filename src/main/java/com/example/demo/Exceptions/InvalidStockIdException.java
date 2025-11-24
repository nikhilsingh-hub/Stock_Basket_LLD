package com.example.demo.Exceptions;

public class InvalidStockIdException extends RuntimeException {
    public InvalidStockIdException(String message) {
        super(message);
    }
}
