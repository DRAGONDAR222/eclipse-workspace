package com.spring.ecommerce.exception;

import org.springframework.http.HttpStatus;

public class DuplicateProductException extends BusinessException {

    private static final long serialVersionUID = 7L;

    public DuplicateProductException(String message) {
        super(message, HttpStatus.CONFLICT);
    }
}
