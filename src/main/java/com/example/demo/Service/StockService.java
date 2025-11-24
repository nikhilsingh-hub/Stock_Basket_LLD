package com.example.demo.Service;

import com.example.demo.models.StockUnit;

public interface StockService {
    public StockUnit addStock(String name, String description, Integer units, Double price);
    public StockUnit getStock(String id);
}
