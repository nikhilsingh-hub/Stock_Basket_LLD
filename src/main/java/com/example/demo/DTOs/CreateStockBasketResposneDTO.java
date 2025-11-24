package com.example.demo.DTOs;

import com.example.demo.models.Basket;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateStockBasketResposneDTO {
    private Basket basket;
    private ResponseStatus responseStatus;
}
