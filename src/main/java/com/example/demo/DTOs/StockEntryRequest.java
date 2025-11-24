package com.example.demo.DTOs;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StockEntryRequest {
    private String name;
    private String description;
    private Double price;
    private Integer units;
}
