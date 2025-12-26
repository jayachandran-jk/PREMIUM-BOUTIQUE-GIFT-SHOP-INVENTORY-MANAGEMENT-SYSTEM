package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import com.examly.springapp.model.StockMovement;
import com.examly.springapp.service.StockMovementService;
import java.util.List;

@RestController
@RequestMapping("/api")
public class StockMovementController {
    @Autowired
    private StockMovementService stockMovementService;

    @PostMapping("/stock-movements")
    public ResponseEntity<StockMovement> createStockMovement(@RequestBody StockMovement stockMovement) {
        StockMovement saved = stockMovementService.saveStockMovement(stockMovement);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/stock-movements")
    public ResponseEntity<List<StockMovement>> getAllStockMovements() {
        List<StockMovement> stockMovements = stockMovementService.getAllStockMovements();
        return ResponseEntity.ok(stockMovements);
    }

    @GetMapping("/stock-movements/{id}")
    public ResponseEntity<StockMovement> getStockMovementById(@PathVariable Long id) {
        StockMovement stockMovement = stockMovementService.getStockMovementById(id);
        return ResponseEntity.ok(stockMovement);
    }

    @PutMapping("/stock-movements/{id}")
    public ResponseEntity<StockMovement> updateStockMovement(@PathVariable Long id, @RequestBody StockMovement stockMovement) {
        StockMovement updated = stockMovementService.updateStockMovement(id, stockMovement);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/stock-movements/{id}")
    public ResponseEntity<Void> deleteStockMovement(@PathVariable Long id) {
        stockMovementService.deleteStockMovement(id);
        return ResponseEntity.ok().build();
    }
}