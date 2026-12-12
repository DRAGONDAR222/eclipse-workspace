package com.spring.apprubrica.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.spring.apprubrica.dto.ErroreDTO;

@RestControllerAdvice
public class GlobalExceptionHandler {
	// Intercetta le eccezioni dei controller e le converte in ErroreDTO.
	// Evita stack trace grezzi restituendo JSON con lo status corretto.

	@ExceptionHandler(RubricaNotFoundException.class)
	public ResponseEntity<ErroreDTO> handleRubricaNotFound(RubricaNotFoundException ex) {
		// Mappa RubricaNotFoundException sullo stato 404 Not Found.
		// Il corpo contiene solo il messaggio dell'eccezione.
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErroreDTO(ex.getMessage()));
	}

	@ExceptionHandler(ContattoNotFoundException.class)
	public ResponseEntity<ErroreDTO> handleContattoNotFound(ContattoNotFoundException ex) {
		// Mappa ContattoNotFoundException sullo stato 404 Not Found.
		// Il corpo contiene solo il messaggio dell'eccezione.
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErroreDTO(ex.getMessage()));
	}

	@ExceptionHandler(DatiNonValidiException.class)
	public ResponseEntity<ErroreDTO> handleDatiNonValidi(DatiNonValidiException ex) {
		// Mappa DatiNonValidiException sullo stato 400 Bad Request.
		// Il corpo contiene solo il messaggio dell'eccezione.
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErroreDTO(ex.getMessage()));
	}

	@ExceptionHandler(ContattoDuplicatoException.class)
	public ResponseEntity<ErroreDTO> handleContattoDuplicato(ContattoDuplicatoException ex) {
		// Mappa ContattoDuplicatoException sullo stato 409 Conflict.
		// Il corpo contiene solo il messaggio dell'eccezione.
		return ResponseEntity.status(HttpStatus.CONFLICT).body(new ErroreDTO(ex.getMessage()));
	}
}
