package com.spring.apprubrica.exception;

public class ContattoNotFoundException extends RuntimeException {
	// Eccezione lanciata quando un contatto richiesto non esiste.
	// Gestita dal GlobalExceptionHandler come risposta 404.

	private static final long serialVersionUID = 1L;

	public ContattoNotFoundException(String message) {
		// Passa il messaggio alla superclasse RuntimeException.
		// Il messaggio finisce nel campo message dell'ErroreDTO.
		super(message);
	}
}
