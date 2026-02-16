package com.spring.ecommerce.exception;

import org.springframework.http.HttpStatus;

public class InvalidOrderStateException extends BusinessException {

    private static final long serialVersionUID = 4L;

    public InvalidOrderStateException(String message) {
        super(message, HttpStatus.CONFLICT);
    }
}
