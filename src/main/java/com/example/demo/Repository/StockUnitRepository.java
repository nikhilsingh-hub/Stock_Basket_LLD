package com.example.demo.Repository;

import com.example.demo.models.Stock;
import com.example.demo.models.StockUnit;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.stream.Collector;
import java.util.stream.Collectors;

@Repository
public class StockUnitRepository {
    ConcurrentMap<String, StockUnit> stockUnitMap = new ConcurrentHashMap<>();

    public Optional<StockUnit> save(StockUnit s){
        String id = s.getId();
        if(stockUnitMap.containsKey(id)){ // For update operations
            StockUnit st = stockUnitMap.get(id);
            st.setStock(s.getStock());
            st.setUnits(s.getUnits());
            stockUnitMap.put(id, st);
            return Optional.of(st);
        }else{ // for insert operations
            stockUnitMap.put(s.getId(), s);
            return Optional.of(s);
        }
    }

    public Optional<StockUnit> getById(String id){
        return Optional.of(stockUnitMap.get(id));
    }

    public Optional<StockUnit> getByStock(Stock s){
        for(StockUnit su: stockUnitMap.values()){
            if(su.getStock().getId().equals(s.getId())) return Optional.of(su);
        }
        return Optional.empty();
    }

    public List<StockUnit> getAllByStockId(List<String> ids){
        List<StockUnit> stockUnits  = new ArrayList<>();
        Map<String, StockUnit> currStocks = stockUnitMap.values().stream()
                .collect(Collectors.toMap(x-> x.getStock().getId(), x-> x));
        for(String x: ids){
            if(currStocks.containsKey(x)) stockUnits.add(currStocks.get(x));
        }
        return stockUnits;
    }
}
