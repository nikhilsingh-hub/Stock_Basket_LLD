package com.example.demo.Service;

import com.example.demo.Exceptions.InvalidStockIdException;
import com.example.demo.Repository.BasketRepository;
import com.example.demo.Repository.StockRepository;
import com.example.demo.Repository.StockUnitRepository;
import com.example.demo.models.Basket;
import com.example.demo.models.Stock;
import com.example.demo.models.StockUnit;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class BasketServiceImpl implements BasketService{

    @Autowired
    BasketRepository basketRepository;

    @Autowired
    StockRepository stockRepository;

    @Autowired
    StockUnitRepository stockUnitRepository;

    @Override
    public Basket createBasket(String name, String description, Map<String, Integer> stockMap) {
        List<String> stockIds = stockMap.keySet().stream().toList();
        List<Stock> stocks = stockRepository.getAllById(stockIds);
        // All stock if not exist error
        if(stocks.size() != stockIds.size()) throw new InvalidStockIdException("Invalid stock ID");

        // quantity of each is valid, if not send error
        List<StockUnit> stockUnitList = stockUnitRepository.getAllByStockId(stockIds);
        Map<String, Integer> availableStockUnits = stockUnitList.stream().collect(Collectors.toMap(x-> x.getStock().getId(), StockUnit::getUnits));

        for(String stockId: stockMap.keySet()){
            Integer reqValue = stockMap.get(stockId);
            if(reqValue>availableStockUnits.get(stockId)) throw new RuntimeException("Stock unit limit exceeded");
        }

        Map<String, StockUnit> stockUnitMap = stockUnitList.stream()
                .collect(Collectors.toMap(
                        su -> su.getStock().getId(),
                        su -> su
                ));
        double totalPrice = stockUnitList.stream().mapToDouble(x-> x.getStock().getPrice()).sum();

        // create Basket aor else send error
        Basket basket = Basket.builder().name(name).description(description).stockMap(stockUnitMap).totalPrice(totalPrice).build();
        basket.setId(UUID.randomUUID().toString());
        basket.setCreatedAt(new Date());
        basket.setUpdatedAt(new Date());
        Optional<Basket> dbB = basketRepository.save(basket);
        return dbB.get();
    }

    @Override
    public Basket getBasket(String id) {
        Optional<Basket> basket = basketRepository.getById(id);
        if(basket.isEmpty()) throw new RuntimeException("Basket not found");
        return basket.get();
    }
}
