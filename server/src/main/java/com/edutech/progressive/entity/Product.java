// package com.edutech.progressive.entity;

// import javax.persistence.Entity;
// import javax.persistence.GeneratedValue;
// import javax.persistence.GenerationType;
// import javax.persistence.Id;

// @Entity
// public class Product {
//     @Id 
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private int productId;
//     private int warehouseId;
//     private String productName;
//     private String productDescription;
//     private int quantity;
//     private long price;
//     public Product(){

//     }
//     public Product(int productId, int warehouseId, String productName, String productDescription, int quantity,
//             long price) {
//         this.productId = productId;
//         this.warehouseId = warehouseId;
//         this.productName = productName;
//         this.productDescription = productDescription;
//         this.quantity = quantity;
//         this.price = price;
//     }
//     public int getProductId() {
//         return productId;
//     }
//     public void setProductId(int productId) {
//         this.productId = productId;
//     }
//     public int getWarehouseId() {
//         return warehouseId;
//     }
//     public void setWarehouseId(int warehouseId) {
//         this.warehouseId = warehouseId;
//     }
//     public String getProductName() {
//         return productName;
//     }
//     public void setProductName(String productName) {
//         this.productName = productName;
//     }
//     public String getProductDescription() {
//         return productDescription;
//     }
//     public void setProductDescription(String productDescription) {
//         this.productDescription = productDescription;
//     }
//     public int getQuantity() {
//         return quantity;
//     }
//     public void setQuantity(int quantity) {
//         this.quantity = quantity;
//     }
//     public long getPrice() {
//         return price;
//     }
//     public void setPrice(long price) {
//         this.price = price;
//     }
    


// }

package com.edutech.progressive.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.JoinColumn;
import javax.persistence.Transient;

@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int productId;

    @ManyToOne
    @JoinColumn(name = "warehouse_id")
    private Warehouse warehouse;

    private String productName;
    private String productDescription;
    private int quantity;
    private long price;

    // Compatibility with existing JDBC code
    @Transient
    private int warehouseId;

    public Product() {
    }

    public Product(int productId, int warehouseId,
                   String productName, String productDescription,
                   int quantity, long price) {

        this.productId = productId;
        this.warehouseId = warehouseId;
        this.productName = productName;
        this.productDescription = productDescription;
        this.quantity = quantity;
        this.price = price;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public Warehouse getWarehouse() {
        return warehouse;
    }

    public void setWarehouse(Warehouse warehouse) {
        this.warehouse = warehouse;

        if (warehouse != null) {
            this.warehouseId = warehouse.getWarehouseId();
        }
    }

    @Transient
    public int getWarehouseId() {
        return warehouse != null
                ? warehouse.getWarehouseId()
                : warehouseId;
    }

    public void setWarehouseId(int warehouseId) {
        this.warehouseId = warehouseId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductDescription() {
        return productDescription;
    }

    public void setProductDescription(String productDescription) {
        this.productDescription = productDescription;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public long getPrice() {
        return price;
    }

    public void setPrice(long price) {
        this.price = price;
    }
}
