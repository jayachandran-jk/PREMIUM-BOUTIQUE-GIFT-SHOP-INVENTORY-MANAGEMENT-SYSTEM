package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.StockEntry;

public interface StockEntryService {
    List<StockEntry> getAllStockEntries();
    StockEntry saveStockEntry(StockEntry stockEntry);
    StockEntry getStockEntryById(Long id);
    StockEntry updateStockEntry(Long id, StockEntry stockEntry);
    void deleteStockEntry(Long id);
}