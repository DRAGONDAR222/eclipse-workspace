package com.spring.ecommerce.exception;

import org.springframework.http.HttpStatus;

public class ProductNotFoundException extends BusinessException {

    private static final long serialVersionUID = 3L;

    public ProductNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }
}
