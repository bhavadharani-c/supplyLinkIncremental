
package com.edutech.progressive.controller;

import com.edutech.progressive.entity.Supplier;
import com.edutech.progressive.service.SupplierService;
import com.edutech.progressive.service.impl.SupplierServiceImplArraylist;
import org.springframework.beans.factory.annotation.Qualifier;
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

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/supplier")
public class SupplierController {
    private final SupplierService supplierService;
    private final SupplierServiceImplArraylist supplierArrayListService;

    public SupplierController(
            @Qualifier("supplierServiceImplJpa") SupplierService supplierService,
            SupplierServiceImplArraylist supplierArrayListService) {
        this.supplierService = supplierService;
        this.supplierArrayListService = supplierArrayListService;
    }

    @GetMapping
    public ResponseEntity<List<Supplier>> getAllSuppliers() {
        try {
            return ResponseEntity.ok(supplierService.getAllSuppliers());
        } catch (SQLException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{supplierId}")
    public ResponseEntity<Supplier> getSupplierById(@PathVariable int supplierId) {
        try {
            Supplier supplier = supplierService.getSupplierById(supplierId);
            return supplier == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(supplier);
        } catch (SQLException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping
    public ResponseEntity<Integer> addSupplier(@RequestBody Supplier supplier) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(supplierService.addSupplier(supplier));
        } catch (SQLException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/{supplierId}")
    public ResponseEntity<Void> updateSupplier(
            @PathVariable int supplierId, @RequestBody Supplier supplier) {
        try {
            if (supplierService.getSupplierById(supplierId) == null) {
                return ResponseEntity.notFound().build();
            }
            supplier.setSupplierId(supplierId);
            supplierService.updateSupplier(supplier);
            return ResponseEntity.ok().build();
        } catch (SQLException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/{supplierId}")
    public ResponseEntity<Void> deleteSupplier(@PathVariable int supplierId) {
        try {
            supplierService.deleteSupplier(supplierId);
            return ResponseEntity.noContent().build();
        } catch (SQLException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/fromArrayList")
    public ResponseEntity<List<Supplier>> getAllSuppliersFromArrayList() {
        return ResponseEntity.ok(supplierArrayListService.getAllSuppliers());
    }

    @PostMapping("/toArrayList")
    public ResponseEntity<Integer> addSupplierToArrayList(@RequestBody Supplier supplier) {
        return ResponseEntity.status(HttpStatus.CREATED).body(supplierArrayListService.addSupplier(supplier));
    }

    @GetMapping({"/fromArrayList/sorted", "/fromArrayList/all"})
    public ResponseEntity<List<Supplier>> getAllSuppliersSortedByNameFromArrayList() {
        return ResponseEntity.ok(supplierArrayListService.getAllSuppliersSortedByName());
    }
}