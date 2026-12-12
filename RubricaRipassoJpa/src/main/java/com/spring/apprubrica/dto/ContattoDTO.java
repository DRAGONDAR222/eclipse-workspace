package com.spring.apprubrica.dto;

import java.time.LocalDate;

public class ContattoDTO {
	// Dati scambiati tra client e controller per un contatto.
	// Espone l'id della rubrica invece dell'entità completa.

	private Integer id;
	private String nome;
	private String cognome;
	private String numero;
	private String gruppo;
	private LocalDate dataNascita;
	private boolean preferito;
	private Integer rubricaId;

	public ContattoDTO() {
		// Costruttore vuoto richiesto da Jackson per il body JSON.
		// I campi vengono valorizzati tramite i setter.
	}

	public Integer getId() {
		// Restituisce l'id del contatto esposto al client.
		// In ingresso può essere null: lo assegna il database.
		return id;
	}

	public void setId(Integer id) {
		// Imposta l'id del contatto nel DTO.
		// Valorizzato dal mapper durante la conversione.
		this.id = id;
	}

	public String getNome() {
		// Restituisce il nome del contatto.
		// È un campo obbligatorio validato dal service.
		return nome;
	}

	public void setNome(String nome) {
		// Imposta il nome del contatto.
		// Se vuoto il service lancia un errore 400.
		this.nome = nome;
	}

	public String getCognome() {
		// Restituisce il cognome del contatto.
		// È un campo obbligatorio validato dal service.
		return cognome;
	}

	public void setCognome(String cognome) {
		// Imposta il cognome del contatto.
		// Se vuoto il service lancia un errore 400.
		this.cognome = cognome;
	}

	public String getNumero() {
		// Restituisce il numero telefonico del contatto.
		// È una stringa per preservare eventuali zeri iniziali.
		return numero;
	}

	public void setNumero(String numero) {
		// Imposta il numero telefonico del contatto.
		// Se vuoto il service lancia un errore 400.
		this.numero = numero;
	}

	public String getGruppo() {
		// Restituisce il gruppo di appartenenza del contatto.
		// Se assente il service usa "default".
		return gruppo;
	}

	public void setGruppo(String gruppo) {
		// Imposta il gruppo di appartenenza del contatto.
		// Il service sostituisce i valori vuoti con "default".
		this.gruppo = gruppo;
	}

	public LocalDate getDataNascita() {
		// Restituisce la data di nascita del contatto.
		// È serializzata in JSON nel formato ISO yyyy-MM-dd.
		return dataNascita;
	}

	public void setDataNascita(LocalDate dataNascita) {
		// Imposta la data di nascita del contatto.
		// Il service non applica vincoli su questo campo.
		this.dataNascita = dataNascita;
	}

	public boolean isPreferito() {
		// Restituisce lo stato di preferito del contatto.
		// Se assente in ingresso vale automaticamente false.
		return preferito;
	}

	public void setPreferito(boolean preferito) {
		// Imposta lo stato di preferito del contatto.
		// Il valore primitivo non può essere null.
		this.preferito = preferito;
	}

	public Integer getRubricaId() {
		// Restituisce l'id della rubrica del contatto.
		// È un campo di sola uscita, ricavato dal mapper.
		return rubricaId;
	}

	public void setRubricaId(Integer rubricaId) {
		// Imposta l'id della rubrica nel DTO.
		// Il mapper lo legge dall'entità Rubrica collegata.
		this.rubricaId = rubricaId;
	}
}
