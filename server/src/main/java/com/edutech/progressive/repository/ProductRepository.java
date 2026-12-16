

package com.edutech.progressive.repository;

import java.util.List;

import com.edutech.progressive.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {
    Product findByProductId(int productId);

    List<Product> findAllByWarehouse_WarehouseId(int warehouseId);
}