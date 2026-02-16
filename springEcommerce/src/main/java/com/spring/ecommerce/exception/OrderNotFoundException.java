package com.spring.ecommerce.exception;

import org.springframework.http.HttpStatus;

public class OrderNotFoundException extends BusinessException {

    private static final long serialVersionUID = 2L;

    public OrderNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }
}
