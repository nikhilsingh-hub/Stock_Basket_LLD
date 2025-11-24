package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class StockUnit extends BaseClass{
    @ManyToOne
    private Stock stock;
    private Integer units;
}
