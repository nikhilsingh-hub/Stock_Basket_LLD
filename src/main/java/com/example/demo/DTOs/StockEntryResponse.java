package com.example.demo.DTOs;

import com.example.demo.models.StockUnit;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StockEntryResponse {
    private StockUnit stockUnit;
    private ResponseStatus responseStatus;
}
