package it.demo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import it.demo.dto.ErroreDTO;

@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(OggettoNonEsistenteException.class)
	public ResponseEntity<ErroreDTO> handleUniversitaNotFound(OggettoNonEsistenteException ex) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErroreDTO(ex.getMessage()));
	}

	@ExceptionHandler(OggettoNonValidoException.class)
	public ResponseEntity<ErroreDTO> handleStudenteNotFound(OggettoNonValidoException ex) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErroreDTO(ex.getMessage()));
	}
	
	@ExceptionHandler(AzioneNonValidaException.class)
	public ResponseEntity<ErroreDTO> handleStudenteNotFound(AzioneNonValidaException ex) {
		return ResponseEntity.status(HttpStatus.CONFLICT).body(new ErroreDTO(ex.getMessage()));
	}
}
	