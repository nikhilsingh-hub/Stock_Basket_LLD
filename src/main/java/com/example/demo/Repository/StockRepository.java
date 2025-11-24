package com.example.demo.Repository;

import com.example.demo.models.Stock;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Repository
public class StockRepository {
    ConcurrentMap<String, Stock> stockMap = new ConcurrentHashMap<>();

    public Optional<Stock> save(Stock s){
        String id = s.getId();
        if(stockMap.containsKey(id)){ // For update operations
            Stock st = stockMap.get(id);
            st.setDescription(s.getDescription());
            st.setName(s.getName());
            st.setPrice(s.getPrice());
            stockMap.put(id, st);
            return Optional.of(st);
        }else{ // for insert operations
            stockMap.put(s.getId(), s);
            return Optional.of(s);
        }
    }

    public List<Stock> getAllById(List<String> ids){
        List<Stock> stocks  = new ArrayList<>();
        for(String x: ids){
            if(stockMap.containsKey(x)) stocks.add(stockMap.get(x));
        }
        return stocks;
    }

    public Optional<Stock> getById(String id){
        return Optional.of(stockMap.get(id));
    }
}
