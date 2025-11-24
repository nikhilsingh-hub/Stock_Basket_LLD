package com.example.demo.Controller;

import com.example.demo.DTOs.GetStockRequest;
import com.example.demo.DTOs.GetStockResponse;
import com.example.demo.DTOs.ResponseStatus;
import com.example.demo.DTOs.StockEntryRequest;
import com.example.demo.DTOs.StockEntryResponse;
import com.example.demo.Service.StockService;
import com.example.demo.models.StockUnit;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/stock")
public class StockController {
    @Autowired
    StockService stockService;

    @PostMapping
    public StockEntryResponse registerStock(@RequestBody StockEntryRequest stockEntryRequest){
        StockEntryResponse response = new StockEntryResponse();
        try {
            StockUnit stockUnit = stockService.addStock(stockEntryRequest.getName(),
                    stockEntryRequest.getDescription(),
                    stockEntryRequest.getUnits(),
                    stockEntryRequest.getPrice());

            response.setStockUnit(stockUnit);
            response.setResponseStatus(ResponseStatus.SUCCESS);
//            return response;
        } catch (Exception e) {
            response.setResponseStatus(ResponseStatus.SUCCESS);
        }
        return response;
    }

    @GetMapping("/{id}")
    public GetStockResponse getStockById(@PathVariable String id){
        GetStockResponse response = new GetStockResponse();
        try {
            StockUnit stockUnit = stockService.getStock(id);
            response.setStockUnit(stockUnit);
            response.setResponseStatus(ResponseStatus.SUCCESS);
        } catch (Exception e) {
            response.setResponseStatus(ResponseStatus.FAILURE);
        }
        return response;
    }

}
