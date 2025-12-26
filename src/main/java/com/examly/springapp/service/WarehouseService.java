package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Warehouse;

public interface WarehouseService {
    List<Warehouse> getAllWarehouses();
    Warehouse saveWarehouse(Warehouse warehouse);
    Warehouse getWarehouseById(Long id);
    Warehouse updateWarehouse(Long id, Warehouse warehouse);
    void deleteWarehouse(Long id);
    List<Warehouse> getWarehousesByLocation(String location);
    List<Warehouse> getWarehousesByLocationAndName(String location, String name);
}