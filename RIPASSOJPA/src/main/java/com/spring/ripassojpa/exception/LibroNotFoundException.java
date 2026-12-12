package com.spring.ripassojpa.exception;

public class LibroNotFoundException extends RuntimeException {
	// Eccezione lanciata quando un libro richiesto non esiste.
	// Gestita dal GlobalExceptionHandler come risposta 404.

	private static final long serialVersionUID = 1L;

	public LibroNotFoundException(String message) {
		// Passa il messaggio alla superclasse RuntimeException.
		// Il messaggio finisce nel campo message dell'ErroreDTO.
		super(message);
	}
}
