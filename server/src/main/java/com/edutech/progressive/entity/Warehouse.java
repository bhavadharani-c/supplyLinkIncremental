// package com.edutech.progressive.entity;

// import javax.persistence.Entity;
// import javax.persistence.GeneratedValue;
// import javax.persistence.GenerationType;
// import javax.persistence.Id;

// @Entity
// public class Warehouse implements Comparable<Warehouse> {
//     @Id 
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private int warehouseId;
//     private int supplierId;
//     private String warehouseName;
//     private String location;
//     private int capacity;
//     public Warehouse() {
//     }
//     public Warehouse(int warehouseId, int supplierId, String warehouseName, String location, int capacity) {
//         this.warehouseId = warehouseId;
//         this.supplierId = supplierId;
//         this.warehouseName = warehouseName;
//         this.location = location;
//         this.capacity = capacity;
//     }
//     public int getWarehouseId() {
//         return warehouseId;
//     }
//     public void setWarehouseId(int warehouseId) {
//         this.warehouseId = warehouseId;
//     }
//     public int getSupplierId() {
//         return supplierId;
//     }
//     public void setSupplierId(int supplierId) {
//         this.supplierId = supplierId;
//     }
//     public String getWarehouseName() {
//         return warehouseName;
//     }
//     public void setWarehouseName(String warehouseName) {
//         this.warehouseName = warehouseName;
//     }
//     public String getLocation() {
//         return location;
//     }
//     public void setLocation(String location) {
//         this.location = location;
//     }
//     public int getCapacity() {
//         return capacity;
//     }
//     public void setCapacity(int capacity) {
//         this.capacity = capacity;
//     }
//     @Override 
//     public int compareTo(Warehouse o){
//         return Integer.compare(o.capacity,capacity);
//     }
    
    

// }
package com.edutech.progressive.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.JoinColumn;
import javax.persistence.CascadeType;
import javax.persistence.Transient;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
public class Warehouse implements Comparable<Warehouse> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int warehouseId;

    @ManyToOne
    @JoinColumn(name = "supplier_id")
    private Supplier supplier;

    private String warehouseName;
    private String location;
    private int capacity;

    @OneToMany(mappedBy = "warehouse",
               cascade = CascadeType.ALL,
               orphanRemoval = true)
    @JsonIgnore
    private List<Product> products = new ArrayList<>();

    // Compatibility with existing JDBC code
    @Transient
    private int supplierId;

    public Warehouse() {
    }

    public Warehouse(int warehouseId, int supplierId,
                     String warehouseName, String location,
                     int capacity) {

        this.warehouseId = warehouseId;
        this.supplierId = supplierId;
        this.warehouseName = warehouseName;
        this.location = location;
        this.capacity = capacity;
    }

    public int getWarehouseId() {
        return warehouseId;
    }

    public void setWarehouseId(int warehouseId) {
        this.warehouseId = warehouseId;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;

        if (supplier != null) {
            this.supplierId = supplier.getSupplierId();
        }
    }

    @Transient
    public int getSupplierId() {
        return supplier != null
                ? supplier.getSupplierId()
                : supplierId;
    }

    public void setSupplierId(int supplierId) {
        this.supplierId = supplierId;
    }

    public String getWarehouseName() {
        return warehouseName;
    }

    public void setWarehouseName(String warehouseName) {
        this.warehouseName = warehouseName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    @Override
    public int compareTo(Warehouse o) {
        return Integer.compare(o.capacity, capacity);
    }
}
