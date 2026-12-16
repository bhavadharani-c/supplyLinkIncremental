
package com.edutech.progressive.exception;

public class NoWarehouseFoundForSupplierException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public NoWarehouseFoundForSupplierException() {
        super("No warehouses found for the supplier");
    }

    public NoWarehouseFoundForSupplierException(String message) {
        super(message);
    }
}