// package com.edutech.progressive.service.impl;

// import java.sql.SQLException;
// import java.util.List;

// import org.springframework.stereotype.Service;

// import com.edutech.progressive.entity.Warehouse;
// import com.edutech.progressive.repository.WarehouseRepository;
// import com.edutech.progressive.service.WarehouseService;

// @Service("WarehouseServiceImplJpa")
// public class WarehouseServiceImplJpa implements WarehouseService {

//     private final WarehouseRepository warehouseRepository;

//     public WarehouseServiceImplJpa(WarehouseRepository warehouseRepository) {
//         this.warehouseRepository = warehouseRepository;
//     }

//     @Override
//     public List<Warehouse> getAllWarehouses() throws SQLException {
//        return List.of();
//     }

//     @Override
//     public int addWarehouse(Warehouse warehouse) throws SQLException {
//         return -1;
//     }

//     @Override
//     public List<Warehouse> getWarehousesSortedByCapacity() throws SQLException {
//       return List.of();
//     }

//     @Override
//     public void updateWarehouse(Warehouse warehouse) throws SQLException{

//     }

//     @Override
//     public void deleteWarehouse(int warehouseId) throws SQLException{

//     }

//     @Override
//     public Warehouse getWarehouseById(int warehouseId) throws SQLException{
//         return null;
//     }

//     @Override
//     public List<Warehouse> getWarehouseBySupplier(int supplierId) throws SQLException{
//         return null;
//     }

    

// }

package com.edutech.progressive.service.impl;

import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.edutech.progressive.entity.Supplier;
import com.edutech.progressive.entity.Warehouse;
import com.edutech.progressive.repository.SupplierRepository;
import com.edutech.progressive.repository.WarehouseRepository;
import com.edutech.progressive.service.WarehouseService;

@Service("WarehouseServiceImplJpa")
public class WarehouseServiceImplJpa implements WarehouseService {

    private final WarehouseRepository warehouseRepository;
    private final SupplierRepository supplierRepository;

   public WarehouseServiceImplJpa(WarehouseRepository warehouseRepository) {
    this.warehouseRepository = warehouseRepository;
    this.supplierRepository = null;
}
@Autowired
public WarehouseServiceImplJpa(
        WarehouseRepository warehouseRepository,
        SupplierRepository supplierRepository) {
    this.warehouseRepository = warehouseRepository;
    this.supplierRepository = supplierRepository;
}

    @Override
    public List<Warehouse> getAllWarehouses() throws SQLException {
        return warehouseRepository.findAll();
    }

   @Override
public int addWarehouse(Warehouse warehouse) throws SQLException {

    if (supplierRepository != null) {
        Supplier supplier = supplierRepository
                .findBySupplierId(warehouse.getSupplierId());

        if (supplier == null) {
            throw new SQLException("Supplier not found");
        }

        warehouse.setSupplier(supplier);
    }

    return warehouseRepository.save(warehouse).getWarehouseId();
}


    @Override
    public List<Warehouse> getWarehousesSortedByCapacity()
            throws SQLException {

        List<Warehouse> warehouses = warehouseRepository.findAll();

        Collections.sort(warehouses);

        return warehouses;
    }

    @Override
public void updateWarehouse(Warehouse warehouse) throws SQLException {

    Warehouse existing = warehouseRepository
            .findById(warehouse.getWarehouseId())
            .orElse(null);

    if (existing == null) {
        throw new SQLException("Warehouse not found");
    }

    if (supplierRepository != null) {
        Supplier supplier = supplierRepository
                .findBySupplierId(warehouse.getSupplierId());

        if (supplier == null) {
            throw new SQLException("Supplier not found");
        }

        warehouse.setSupplier(supplier);
    }

    warehouseRepository.save(warehouse);
}
    @Override
    public void deleteWarehouse(int warehouseId) throws SQLException {

        warehouseRepository.deleteById(warehouseId);
    }

    @Override
    public Warehouse getWarehouseById(int warehouseId)
            throws SQLException {

        return warehouseRepository.findByWarehouseId(warehouseId);
    }

    @Override
    public List<Warehouse> getWarehouseBySupplier(int supplierId)
            throws SQLException {

        return warehouseRepository
                .findAllBySupplier_SupplierId(supplierId);
    }
}
