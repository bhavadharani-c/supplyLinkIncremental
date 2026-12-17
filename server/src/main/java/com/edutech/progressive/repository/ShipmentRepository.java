package com.edutech.progressive.repository;

import com.edutech.progressive.entity.Shipment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShipmentRepository extends JpaRepository<Shipment, Integer> {
    Shipment findByShipmentId(int shipmentId);
}
