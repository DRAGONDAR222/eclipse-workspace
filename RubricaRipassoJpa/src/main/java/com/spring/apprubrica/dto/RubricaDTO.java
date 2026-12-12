package com.spring.apprubrica.dto;

import java.util.List;

public class RubricaDTO {
	// Dati scambiati tra client e controller per una rubrica.
	// Include i contatti per la visualizzazione completa.

	private Integer id;
	private String nomeProprietario;
	private Integer annoCreazione;
	private List<ContattoDTO> contatti;

	public RubricaDTO() {
		// Costruttore vuoto richiesto da Jackson per il body JSON.
		// I campi vengono valorizzati tramite i setter.
	}

	public Integer getId() {
		// Restituisce l'id della rubrica esposto al client.
		// In ingresso può essere null: lo assegna il database.
		return id;
	}

	public void setId(Integer id) {
		// Imposta l'id della rubrica nel DTO.
		// Valorizzato dal mapper durante la conversione.
		this.id = id;
	}

	public String getNomeProprietario() {
		// Restituisce il nome del proprietario della rubrica.
		// È un campo obbligatorio validato dal service.
		return nomeProprietario;
	}

	public void setNomeProprietario(String nomeProprietario) {
		// Imposta il nome del proprietario della rubrica.
		// Se vuoto il service lancia un errore 400.
		this.nomeProprietario = nomeProprietario;
	}

	public Integer getAnnoCreazione() {
		// Restituisce l'anno di creazione della rubrica.
		// È un campo obbligatorio validato dal service.
		return annoCreazione;
	}

	public void setAnnoCreazione(Integer annoCreazione) {
		// Imposta l'anno di creazione della rubrica.
		// Deve essere un valore positivo.
		this.annoCreazione = annoCreazione;
	}

	public List<ContattoDTO> getContatti() {
		// Restituisce i contatti della rubrica.
		// Usato nelle risposte di dettaglio e nell'elenco.
		return contatti;
	}

	public void setContatti(List<ContattoDTO> contatti) {
		// Imposta i contatti della rubrica nel DTO.
		// Il mapper li converte dalle entità Contatto.
		this.contatti = contatti;
	}
}
