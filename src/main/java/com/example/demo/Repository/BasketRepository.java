package com.example.demo.Repository;

import com.example.demo.models.Basket;
import com.example.demo.models.Basket;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Repository
public class BasketRepository {
    ConcurrentMap<String, Basket> basketMap = new ConcurrentHashMap<>();

    public Optional<Basket> save(Basket b){
        String id = b.getId();
        if(basketMap.containsKey(id)){ // For update operations
            Basket basket = basketMap.get(id);
            basket.setDescription(b.getDescription());
            basket.setName(b.getName());
            basket.setStockMap(b.getStockMap());
            basket.setTotalPrice(b.getTotalPrice());
            return Optional.of(basket);
        }else{ // for insert operations
            basketMap.put(b.getId(), b);
            return Optional.of(b);
        }
    }

    public Optional<Basket> getById(String id){
        return Optional.of(basketMap.get(id));
    }
}
