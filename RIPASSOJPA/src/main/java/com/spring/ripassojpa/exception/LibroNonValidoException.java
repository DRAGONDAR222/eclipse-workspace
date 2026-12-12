package com.spring.ripassojpa.exception;

public class LibroNonValidoException extends RuntimeException {
	// Eccezione lanciata quando i dati di un libro non sono validi.
	// Gestita dal GlobalExceptionHandler come risposta 400.

	private static final long serialVersionUID = 1L;

	public LibroNonValidoException(String message) {
		// Passa il messaggio alla superclasse RuntimeException.
		// Il messaggio finisce nel campo message dell'ErroreDTO.
		super(message);
	}
}
