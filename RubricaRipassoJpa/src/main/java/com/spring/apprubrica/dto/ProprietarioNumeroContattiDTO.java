package com.spring.apprubrica.dto;

public class ProprietarioNumeroContattiDTO {
	// DTO di proiezione con proprietario e numero di contatti.
	// Usato per la richiesta "proprietario e numero contatti".

	private String nomeProprietario;
	private long numeroContatti;

	public ProprietarioNumeroContattiDTO() {
		// Costruttore vuoto richiesto da Jackson.
		// I campi vengono valorizzati tramite i setter.
	}

	public ProprietarioNumeroContattiDTO(String nomeProprietario, long numeroContatti) {
		// Copia nei campi i valori ricevuti.
		// Usato dal service per costruire la risposta.
		this.nomeProprietario = nomeProprietario;
		this.numeroContatti = numeroContatti;
	}

	public String getNomeProprietario() {
		// Restituisce il nome del proprietario della rubrica.
		// È letto dall'entità selezionata dal repository.
		return nomeProprietario;
	}

	public void setNomeProprietario(String nomeProprietario) {
		// Imposta il nome del proprietario nel DTO.
		// Il service lo legge dall'entità Rubrica.
		this.nomeProprietario = nomeProprietario;
	}

	public long getNumeroContatti() {
		// Restituisce il numero di contatti della rubrica.
		// Corrisponde al count eseguito dal repository.
		return numeroContatti;
	}

	public void setNumeroContatti(long numeroContatti) {
		// Imposta il numero di contatti nel DTO.
		// Il service lo calcola tramite ContattoRepository.
		this.numeroContatti = numeroContatti;
	}
}
