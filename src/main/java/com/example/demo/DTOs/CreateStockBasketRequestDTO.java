package com.example.demo.DTOs;

import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
public class CreateStockBasketRequestDTO {
    private String name;
    private String description;
    private Map<String, Integer> bucketStock;
}
