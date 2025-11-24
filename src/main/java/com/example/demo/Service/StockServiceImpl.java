package com.example.demo.Service;

import com.example.demo.Exceptions.InvalidStockIdException;
import com.example.demo.Exceptions.InvalidStockUnitException;
import com.example.demo.Repository.StockRepository;
import com.example.demo.Repository.StockUnitRepository;
import com.example.demo.Exceptions.StockUnavailableException;
import com.example.demo.models.Stock;
import com.example.demo.models.StockUnit;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;
import java.util.UUID;

@Service
public class StockServiceImpl implements StockService{
    @Autowired
    StockRepository stockRepository;

    @Autowired
    StockUnitRepository stockUnitRepository;

    @Override
    public StockUnit addStock(String name, String description, Integer units, Double price) {
        Stock s = Stock.builder().name(name).description(description).price(price).build();
        s.setId(UUID.randomUUID().toString());
        s.setCreatedAt(new Date());
        s.setUpdatedAt(new Date());
        Optional<Stock> optionalStock = stockRepository.save(s);
        if(optionalStock.isEmpty()) throw new StockUnavailableException("Stock could be saved");

        Stock dbStock = optionalStock.get();
        StockUnit su = StockUnit.builder().stock(dbStock).units(units).build();
        su.setId(UUID.randomUUID().toString());
        su.setCreatedAt(new Date());
        su.setUpdatedAt(new Date());
        Optional<StockUnit> optionalUnit = stockUnitRepository.save(su);
        return optionalUnit.get();
    }

    @Override
    public StockUnit getStock(String id) {
        Optional<Stock> optionalStock = stockRepository.getById(id);
        if(optionalStock.isEmpty()) throw new InvalidStockIdException("Stock with id {" + id + "} is not present");
        Optional<StockUnit> optionalStockUnit = stockUnitRepository.getByStock(optionalStock.get());
        if(optionalStockUnit.isEmpty()) throw new InvalidStockUnitException("Stock with id {" + id + "}'s units not present");
        return optionalStockUnit.get();
    }
}
