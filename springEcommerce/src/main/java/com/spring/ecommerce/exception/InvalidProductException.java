package com.spring.ecommerce.exception;

import org.springframework.http.HttpStatus;

public class InvalidProductException extends BusinessException {

    private static final long serialVersionUID = 6L;

    public InvalidProductException(String message) {
        super(message, HttpStatus.BAD_REQUEST);
    }
}
