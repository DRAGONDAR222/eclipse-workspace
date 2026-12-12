package com.spring.apprubrica.exception;

public class DatiNonValidiException extends RuntimeException {
	// Eccezione lanciata quando i dati inviati non sono validi.
	// Gestita dal GlobalExceptionHandler come risposta 400.

	private static final long serialVersionUID = 1L;

	public DatiNonValidiException(String message) {
		// Passa il messaggio alla superclasse RuntimeException.
		// Il messaggio finisce nel campo message dell'ErroreDTO.
		super(message);
	}
}
