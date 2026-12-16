
package com.edutech.progressive.repository;

import java.util.List;

import com.edutech.progressive.entity.Warehouse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WarehouseRepository extends JpaRepository<Warehouse, Integer> {
    Warehouse findByWarehouseId(int warehouseId);

    List<Warehouse> findAllBySupplier_SupplierId(int supplierId);
}