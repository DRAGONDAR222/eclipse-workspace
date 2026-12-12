package com.spring.apprubrica.dto;

public class NomeCognomeDTO {
	// DTO di proiezione con nome e cognome di un contatto.
	// Usato per la ricerca dei contatti di un gruppo.

	private String nome;
	private String cognome;

	public NomeCognomeDTO() {
		// Costruttore vuoto richiesto da Jackson.
		// I campi vengono valorizzati tramite i setter.
	}

	public NomeCognomeDTO(String nome, String cognome) {
		// Copia nei campi i valori ricevuti.
		// Usato dal service per costruire la proiezione.
		this.nome = nome;
		this.cognome = cognome;
	}

	public String getNome() {
		// Restituisce il nome del contatto.
		// È letto dall'entità Contatto.
		return nome;
	}

	public void setNome(String nome) {
		// Imposta il nome del contatto nel DTO.
		// Il service lo legge dall'entità Contatto.
		this.nome = nome;
	}

	public String getCognome() {
		// Restituisce il cognome del contatto.
		// È letto dall'entità Contatto.
		return cognome;
	}

	public void setCognome(String cognome) {
		// Imposta il cognome del contatto nel DTO.
		// Il service lo legge dall'entità Contatto.
		this.cognome = cognome;
	}
}
