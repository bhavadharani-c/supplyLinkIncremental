
package com.edutech.progressive.exception;

public class SupplierAlreadyExistsException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public SupplierAlreadyExistsException() {
        super("Supplier already exists");
    }

    public SupplierAlreadyExistsException(String message) {
        super(message);
    }
}