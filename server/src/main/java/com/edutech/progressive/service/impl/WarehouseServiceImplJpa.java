package com.edutech.progressive.service.impl;

import java.sql.SQLException;
import java.util.List;

import org.springframework.stereotype.Service;

import com.edutech.progressive.entity.Warehouse;
import com.edutech.progressive.repository.WarehouseRepository;
import com.edutech.progressive.service.WarehouseService;

@Service("WarehouseServiceImplJpa")
public class WarehouseServiceImplJpa implements WarehouseService {

    private final WarehouseRepository warehouseRepository;

    public WarehouseServiceImplJpa(WarehouseRepository warehouseRepository) {
        this.warehouseRepository = warehouseRepository;
    }

    @Override
    public List<Warehouse> getAllWarehouses() throws SQLException {
       return List.of();
    }

    @Override
    public int addWarehouse(Warehouse warehouse) throws SQLException {
        return -1;
    }

    @Override
    public List<Warehouse> getWarehousesSortedByCapacity() throws SQLException {
      return List.of();
    }

    @Override
    public void updateWarehouse(Warehouse warehouse) throws SQLException{

    }

    @Override
    public void deleteWarehouse(int warehouseId) throws SQLException{

    }

    @Override
    public Warehouse getWarehouseById(int warehouseId) throws SQLException{
        return null;
    }

    @Override
    public List<Warehouse> getWarehouseBySupplier(int supplierId) throws SQLException{
        return null;
    }

    

}