package com.spring.ecommerce.exception;

import org.springframework.http.HttpStatus;

public class InsufficientStockException extends BusinessException {

    private static final long serialVersionUID = 5L;

    public InsufficientStockException(String message) {
        super(message, HttpStatus.CONFLICT);
    }
}
