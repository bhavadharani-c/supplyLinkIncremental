
package com.edutech.progressive.repository;

import com.edutech.progressive.entity.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface SupplierRepository extends JpaRepository<Supplier, Integer> {
    Supplier findBySupplierId(int supplierId);

    @Modifying
    @Transactional
    @Query("DELETE FROM Supplier s WHERE s.supplierId = :supplierId")
    void deleteBySupplierId(@Param("supplierId") int supplierId);
}

