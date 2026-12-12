package com.spring.ripassojpa.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.spring.ripassojpa.dto.ErroreDTO;

@RestControllerAdvice
public class GlobalExceptionHandler {
	// Intercetta le eccezioni dei controller e le converte in ErroreDTO.
	// Evita stack trace grezzi restituendo JSON con lo status corretto.

	@ExceptionHandler(LibroNotFoundException.class)
	public ResponseEntity<ErroreDTO> handleLibroNotFound(LibroNotFoundException ex) {
		// Mappa LibroNotFoundException sullo stato 404 Not Found.
		// Il corpo contiene solo il messaggio dell'eccezione.
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErroreDTO(ex.getMessage()));
	}

	@ExceptionHandler(LibroNonValidoException.class)
	public ResponseEntity<ErroreDTO> handleLibroNonValido(LibroNonValidoException ex) {
		// Mappa LibroNonValidoException sullo stato 400 Bad Request.
		// Il corpo contiene solo il messaggio dell'eccezione.
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErroreDTO(ex.getMessage()));
	}

	@ExceptionHandler(AutoreNotFoundException.class)
	public ResponseEntity<ErroreDTO> handleAutoreNotFound(AutoreNotFoundException ex) {
		// Mappa AutoreNotFoundException sullo stato 404 Not Found.
		// Il corpo contiene solo il messaggio dell'eccezione.
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErroreDTO(ex.getMessage()));
	}

	@ExceptionHandler(AutoreNonValidoException.class)
	public ResponseEntity<ErroreDTO> handleAutoreNonValido(AutoreNonValidoException ex) {
		// Mappa AutoreNonValidoException sullo stato 400 Bad Request.
		// Il corpo contiene solo il messaggio dell'eccezione.
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErroreDTO(ex.getMessage()));
	}

	@ExceptionHandler(AutoreInUsoException.class)
	public ResponseEntity<ErroreDTO> handleAutoreInUso(AutoreInUsoException ex) {
		// Mappa AutoreInUsoException sullo stato 409 Conflict.
		// Il corpo contiene solo il messaggio dell'eccezione.
		return ResponseEntity.status(HttpStatus.CONFLICT).body(new ErroreDTO(ex.getMessage()));
	}
}
