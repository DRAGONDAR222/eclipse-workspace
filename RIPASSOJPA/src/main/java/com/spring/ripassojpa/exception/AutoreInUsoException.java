package com.spring.ripassojpa.exception;

public class AutoreInUsoException extends RuntimeException {
	// Eccezione lanciata quando si prova a cancellare un autore con libri.
	// Gestita dal GlobalExceptionHandler come risposta 409 Conflict.

	private static final long serialVersionUID = 1L;

	public AutoreInUsoException(String message) {
		// Passa il messaggio alla superclasse RuntimeException.
		// Il messaggio finisce nel campo message dell'ErroreDTO.
		super(message);
	}
}
