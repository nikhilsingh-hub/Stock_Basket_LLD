package com.example.demo.Service;

import com.example.demo.models.Basket;

import java.util.Map;

public interface BasketService {
    public Basket createBasket(String name, String description, Map<String, Integer> stockMap);
    public Basket getBasket(String id);
}
