package com.spring.apprubrica.exception;

public class ContattoDuplicatoException extends RuntimeException {
	// Eccezione lanciata quando nome e cognome esistono già nella rubrica.
	// Gestita dal GlobalExceptionHandler come risposta 409.

	private static final long serialVersionUID = 1L;

	public ContattoDuplicatoException(String message) {
		// Passa il messaggio alla superclasse RuntimeException.
		// Il messaggio finisce nel campo message dell'ErroreDTO.
		super(message);
	}
}
