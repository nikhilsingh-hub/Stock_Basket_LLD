package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.Map;

@Setter
@Getter
@Entity
public class Basket extends BaseClass{
    private String name;
    private String description;
    @ManyToMany
    private List<StockUnit> stockUnitList;
    private Double totalPrice;
    
 
}
