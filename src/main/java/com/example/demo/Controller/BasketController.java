package com.example.demo.Controller;

import com.example.demo.DTOs.CreateStockBasketRequestDTO;
import com.example.demo.DTOs.CreateStockBasketResposneDTO;
import com.example.demo.DTOs.GetBasketResponse;
import com.example.demo.DTOs.ResponseStatus;
import com.example.demo.Service.BasketService;
import com.example.demo.models.Basket;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/basket")
public class BasketController {
    @Autowired
    BasketService basketService;
    

    @PostMapping
    public CreateStockBasketResposneDTO createBasket(@RequestBody CreateStockBasketRequestDTO req){
        CreateStockBasketResposneDTO res = new CreateStockBasketResposneDTO();
        try{
            Basket b = basketService.createBasket(req.getName(), req.getDescription(), req.getBucketStock());
            res.setBasket(b);
            res.setResponseStatus(ResponseStatus.SUCCESS);
        } catch (Exception e) {
            System.out.println(e);
            res.setResponseStatus(ResponseStatus.FAILURE);
        }
        return res;
    }

    @GetMapping("/{id}")
    public GetBasketResponse getBasketById(@PathVariable String id){
        GetBasketResponse response = new GetBasketResponse();
        try {
            Basket basket = basketService.getBasket(id);
            response.setBasket(basket);
            response.setResponseStatus(ResponseStatus.SUCCESS);
        } catch (Exception e) {
            response.setResponseStatus(ResponseStatus.FAILURE);
        }
        return response;
    }
}
