package com.spring.ripassojpa.dto;

public class ErroreDTO {
	// Modello della risposta di errore restituita dall'API.
	// Contiene il solo messaggio descrittivo dell'eccezione.

	private String message;

	public ErroreDTO() {
		// Costruttore vuoto richiesto da Jackson.
		// I campi vengono valorizzati tramite i setter.
	}

	public ErroreDTO(String message) {
		// Copia nel campo il messaggio ricevuto.
		// Usato dal GlobalExceptionHandler per costruire la risposta.
		this.message = message;
	}

	public String getMessage() {
		// Restituisce il messaggio dettagliato dell'eccezione.
		// È il testo passato al costruttore dell'eccezione.
		return message;
	}

	public void setMessage(String message) {
		// Imposta il messaggio dettagliato dell'errore.
		// Spiega al client la causa del problema.
		this.message = message;
	}
}
