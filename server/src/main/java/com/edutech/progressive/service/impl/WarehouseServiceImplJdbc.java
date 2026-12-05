package com.edutech.progressive.service.impl;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import com.edutech.progressive.dao.WarehouseDAO;
import com.edutech.progressive.entity.Warehouse;
import com.edutech.progressive.service.WarehouseService;
public class WarehouseServiceImplJdbc implements WarehouseService  {
    private WarehouseDAO warehouseDAO;
    public WarehouseServiceImplJdbc(WarehouseDAO warehouseDAO) {
        this.warehouseDAO = warehouseDAO;
    }
    @Override 
    public List<Warehouse> getAllWarehouses() throws SQLException{
        //List<Warehouse> result = new ArrayList<>();
        //return result;
        return warehouseDAO.getAllWarehouse();
    }
    @Override 
    public int addWarehouse(Warehouse warehouse) throws SQLException{
        //return -1;
        return warehouseDAO.addWarehouse(warehouse);
    }
    @Override
    public List<Warehouse> getWarehousesSortedByCapacity() throws SQLException{
        List<Warehouse> warehouses= new ArrayList<>(warehouseDAO.getAllWarehouse());
        warehouses.sort(Comparator.comparingInt(Warehouse::getCapacity));
        return warehouses;
    }
    public void updateWarehouse(Warehouse warehouse)throws SQLException{
        warehouseDAO.updateWarehouse(warehouse);

    }
    public void deleteWarehouse(int warehouseId) throws SQLException{
        warehouseDAO.deleteWarehouse(warehouseId);

    }
    public Warehouse getWarehouseById(int warehouseId) throws SQLException{
        
        return warehouseDAO.getWarehouseById(warehouseId);
    }
    // public List<Warehouse> getWarehouseBySupplier(int supplierId){
    //     List<Warehouse> warehouses = new ArrayList<>();
    //     return warehouses;
    // }

}