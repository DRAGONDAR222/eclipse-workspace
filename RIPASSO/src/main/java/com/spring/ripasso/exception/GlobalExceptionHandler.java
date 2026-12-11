package com.spring.ripasso.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.spring.ripasso.dto.ErroreDTO;

@RestControllerAdvice
public class GlobalExceptionHandler {
	// Intercetta le eccezioni dei controller e le converte in ErroreDTO.
	// Evita stack trace grezzi restituendo JSON con lo status corretto.

	@ExceptionHandler(LibroNotFoundException.class)
	public ResponseEntity<ErroreDTO> handleNotFound(LibroNotFoundException ex) {
		// Mappa LibroNotFoundException sullo stato 404 Not Found.
		// Il corpo contiene solo il messaggio dell'eccezione.
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErroreDTO(ex.getMessage()));
	}

	@ExceptionHandler(LibroNonValidoException.class)
	public ResponseEntity<ErroreDTO> handleBadRequest(LibroNonValidoException ex) {
		// Mappa LibroNonValidoException sullo stato 400 Bad Request.
		// Il corpo contiene solo il messaggio dell'eccezione.
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErroreDTO(ex.getMessage()));
	}
}
