package com.spring.apprubrica.exception;

public class RubricaNotFoundException extends RuntimeException {
	// Eccezione lanciata quando una rubrica richiesta non esiste.
	// Gestita dal GlobalExceptionHandler come risposta 404.

	private static final long serialVersionUID = 1L;

	public RubricaNotFoundException(String message) {
		// Passa il messaggio alla superclasse RuntimeException.
		// Il messaggio finisce nel campo message dell'ErroreDTO.
		super(message);
	}
}
