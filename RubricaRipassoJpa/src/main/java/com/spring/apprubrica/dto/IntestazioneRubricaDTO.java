package com.spring.apprubrica.dto;

public class IntestazioneRubricaDTO {
	// DTO di proiezione con i soli dati identificativi della rubrica.
	// Usato per la richiesta "proprietario e anno di creazione".

	private String nomeProprietario;
	private Integer annoCreazione;

	public IntestazioneRubricaDTO() {
		// Costruttore vuoto richiesto da Jackson.
		// I campi vengono valorizzati tramite i setter.
	}

	public IntestazioneRubricaDTO(String nomeProprietario, Integer annoCreazione) {
		// Copia nei campi i valori ricevuti.
		// Usato dal mapper per costruire la proiezione.
		this.nomeProprietario = nomeProprietario;
		this.annoCreazione = annoCreazione;
	}

	public String getNomeProprietario() {
		// Restituisce il nome del proprietario della rubrica.
		// È letto dall'entità tramite il mapper.
		return nomeProprietario;
	}

	public void setNomeProprietario(String nomeProprietario) {
		// Imposta il nome del proprietario nel DTO.
		// Il mapper lo legge dall'entità Rubrica.
		this.nomeProprietario = nomeProprietario;
	}

	public Integer getAnnoCreazione() {
		// Restituisce l'anno di creazione della rubrica.
		// È letto dall'entità tramite il mapper.
		return annoCreazione;
	}

	public void setAnnoCreazione(Integer annoCreazione) {
		// Imposta l'anno di creazione nel DTO.
		// Il mapper lo legge dall'entità Rubrica.
		this.annoCreazione = annoCreazione;
	}
}
