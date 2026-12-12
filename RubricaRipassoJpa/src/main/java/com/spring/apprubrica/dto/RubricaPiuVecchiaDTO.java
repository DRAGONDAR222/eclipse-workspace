package com.spring.apprubrica.dto;

public class RubricaPiuVecchiaDTO {
	// DTO di proiezione della rubrica con anno di creazione minore.
	// Contiene solo proprietario e anno di creazione.

	private String nomeProprietario;
	private Integer annoCreazione;

	public RubricaPiuVecchiaDTO() {
		// Costruttore vuoto richiesto da Jackson.
		// I campi vengono valorizzati tramite i setter.
	}

	public RubricaPiuVecchiaDTO(String nomeProprietario, Integer annoCreazione) {
		// Copia nei campi i valori ricevuti.
		// Usato dal service per costruire la risposta.
		this.nomeProprietario = nomeProprietario;
		this.annoCreazione = annoCreazione;
	}

	public String getNomeProprietario() {
		// Restituisce il nome del proprietario della rubrica più vecchia.
		// È letto dall'entità selezionata dal repository.
		return nomeProprietario;
	}

	public void setNomeProprietario(String nomeProprietario) {
		// Imposta il nome del proprietario nel DTO.
		// Il service lo legge dall'entità Rubrica.
		this.nomeProprietario = nomeProprietario;
	}

	public Integer getAnnoCreazione() {
		// Restituisce l'anno di creazione della rubrica più vecchia.
		// È il valore minimo tra gli anni delle rubriche.
		return annoCreazione;
	}

	public void setAnnoCreazione(Integer annoCreazione) {
		// Imposta l'anno di creazione nel DTO.
		// Il service lo legge dall'entità Rubrica.
		this.annoCreazione = annoCreazione;
	}
}
