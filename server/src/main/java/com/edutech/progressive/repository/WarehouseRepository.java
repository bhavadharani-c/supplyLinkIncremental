package com.edutech.progressive.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.edutech.progressive.entity.Warehouse;


@Repository 
public interface WarehouseRepository extends JpaRepository<Warehouse,Integer> {
    //changes
    Warehouse findByWarehouseId(int warehouseId);
    List<Warehouse> findAllBySupplier_SupplierId(int supplierId);
}
