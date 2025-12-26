package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.StockMovement;

public interface StockMovementService {
    List<StockMovement> getAllStockMovements();
    StockMovement saveStockMovement(StockMovement stockMovement);
    StockMovement getStockMovementById(Long id);
    StockMovement updateStockMovement(Long id, StockMovement stockMovement);
    void deleteStockMovement(Long id);
}