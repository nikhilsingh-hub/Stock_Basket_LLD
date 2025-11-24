package com.example.demo.DTOs;

import com.example.demo.models.Basket;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GetBasketResponse {
    private Basket basket;
    private ResponseStatus responseStatus;
}

