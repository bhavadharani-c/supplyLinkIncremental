package com.edutech.progressive.controller;

import com.edutech.progressive.entity.Shipment;
import com.edutech.progressive.service.ShipmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/shipment")
public class ShipmentController {

    private final ShipmentService shipmentService;

    public ShipmentController(ShipmentService shipmentService) {
        this.shipmentService = shipmentService;
    }

    @GetMapping
    public ResponseEntity<List<Shipment>> getAllShipments() {
        return ResponseEntity.ok(shipmentService.getAllShipments());
    }

    @GetMapping("/{shipmentId}")
    public ResponseEntity<Shipment> getShipmentById(@PathVariable int shipmentId) {
        Shipment shipment = shipmentService.getShipmentById(shipmentId);
        return shipment == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(shipment);
    }

    @PostMapping
    public ResponseEntity<Integer> addShipment(@RequestBody Shipment shipment) {
        return ResponseEntity.status(HttpStatus.CREATED).body(shipmentService.addShipment(shipment));
    }

    @PutMapping("/{shipmentId}")
    public ResponseEntity<Void> updateShipment(
            @PathVariable int shipmentId, @RequestBody Shipment shipment) {
        if (shipmentService.getShipmentById(shipmentId) == null) {
            return ResponseEntity.notFound().build();
        }
        shipment.setShipmentId(shipmentId);
        shipmentService.updateShipment(shipment);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{shipmentId}")
    public ResponseEntity<Void> deleteShipment(@PathVariable int shipmentId) {
        shipmentService.deleteShipment(shipmentId);
        return ResponseEntity.noContent().build();
    }
}