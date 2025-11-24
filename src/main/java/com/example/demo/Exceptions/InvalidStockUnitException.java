package com.example.demo.Exceptions;

public class InvalidStockUnitException extends RuntimeException {
    public InvalidStockUnitException(String message) {
        super(message);
    }
}
