package it.demo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import it.demo.dto.ErroreDTO;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(UniversitaNotFoundException.class)
	public ResponseEntity<ErroreDTO> handleUniversitaNotFound(UniversitaNotFoundException ex) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErroreDTO(ex.getMessage()));
	}

	@ExceptionHandler(StudenteNotFoundException.class)
	public ResponseEntity<ErroreDTO> handleStudenteNotFound(StudenteNotFoundException ex) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErroreDTO(ex.getMessage()));
	}
}
