package com.edutech.progressive.repository;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.edutech.progressive.entity.Supplier;

@Repository 
public interface SupplierRepository extends JpaRepository<Supplier,Integer> {
    Supplier findBySupplierId(int supplierId);

    @Modifying 
    @Transactional 
    @Query("DELETE FROM Supplier s WHERE s.supplierId = :supplierId")
    void deleteBySupplierId(@Param("supplierId") int supplierId);
}
