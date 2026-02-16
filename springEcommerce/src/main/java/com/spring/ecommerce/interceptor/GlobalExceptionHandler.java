package com.spring.ecommerce.interceptor;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.spring.ecommerce.entity.ErroreDTO;
import com.spring.ecommerce.exception.BusinessException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErroreDTO> handleBusinessException(BusinessException ex) {

        HttpStatus status = ex.getStatus();

        ErroreDTO errore = new ErroreDTO(
                LocalDateTime.now(),
                status.value(),
                status.getReasonPhrase(),
                ex.getMessage()
        );

        return ResponseEntity.status(status).body(errore);
    }
}