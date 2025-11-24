package com.example.demo.models;

import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Stock extends  BaseClass{
    private String name;
    private String description;
    private Double price;
    private Integer registeredUnits;
}
