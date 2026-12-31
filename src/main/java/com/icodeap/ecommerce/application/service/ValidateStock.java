package com.icodeap.ecommerce.application.service;

import com.icodeap.ecommerce.domain.Product;
import com.icodeap.ecommerce.domain.Stock;

import java.util.List;

public class ValidateStock{
    private final StockService stockService;


    public ValidateStock(StockService stockService) {
        this.stockService = stockService;
    }
    private boolean existBalance(Product product){
        List<Stock> stockList = stockService.getStockByProduct(product);
        return !stockList.isEmpty();

    }
    public Stock calculateBalance(Stock stock){
        int unitIn = stock.getUnitIn() == null ? 0 : stock.getUnitIn();
        int unitOut = stock.getUnitOut() == null ? 0 : stock.getUnitOut();
        int balance = 0;
        if (existBalance(stock.getProduct())) {
            List<Stock> stockList = stockService.getStockByProduct(stock.getProduct());
            Integer lastBalance = stockList.get(stockList.size() - 1).getBalance();
            balance = lastBalance == null ? 0 : lastBalance;
        }
        stock.setBalance(balance + unitIn - unitOut);
        return stock;
    }
}
