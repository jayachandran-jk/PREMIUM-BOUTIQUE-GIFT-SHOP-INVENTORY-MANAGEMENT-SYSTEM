package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import com.examly.springapp.model.StockEntry;
import com.examly.springapp.service.StockEntryService;
import java.util.List;

@RestController
@RequestMapping("/api")
public class StockEntryController {
    @Autowired
    private StockEntryService stockEntryService;

    @PostMapping("/stock-entries")
    public ResponseEntity<StockEntry> createStockEntry(@RequestBody StockEntry stockEntry) {
        StockEntry saved = stockEntryService.saveStockEntry(stockEntry);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/stock-entries")
    public ResponseEntity<List<StockEntry>> getAllStockEntries() {
        List<StockEntry> stockEntries = stockEntryService.getAllStockEntries();
        return ResponseEntity.ok(stockEntries);
    }

    @GetMapping("/stock-entries/{id}")
    public ResponseEntity<StockEntry> getStockEntryById(@PathVariable Long id) {
        StockEntry stockEntry = stockEntryService.getStockEntryById(id);
        return ResponseEntity.ok(stockEntry);
    }

    @PutMapping("/stock-entries/{id}")
    public ResponseEntity<StockEntry> updateStockEntry(@PathVariable Long id, @RequestBody StockEntry stockEntry) {
        StockEntry updated = stockEntryService.updateStockEntry(id, stockEntry);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/stock-entries/{id}")
    public ResponseEntity<Void> deleteStockEntry(@PathVariable Long id) {
        stockEntryService.deleteStockEntry(id);
        return ResponseEntity.ok().build();
    }
}