package com.spring.apprubrica.dto;

import java.util.List;

public class ProprietariRubricheDTO {
	// DTO che raccoglie i nomi dei proprietari e il loro totale.
	// Usato per la richiesta "nomi proprietari e numero totale".

	private List<String> nomi;
	private int totale;

	public ProprietariRubricheDTO() {
		// Costruttore vuoto richiesto da Jackson.
		// I campi vengono valorizzati tramite i setter.
	}

	public ProprietariRubricheDTO(List<String> nomi, int totale) {
		// Copia nei campi i valori ricevuti.
		// Usato dal service per costruire la risposta.
		this.nomi = nomi;
		this.totale = totale;
	}

	public List<String> getNomi() {
		// Restituisce i nomi di tutti i proprietari.
		// L'ordine segue quello delle rubriche nel database.
		return nomi;
	}

	public void setNomi(List<String> nomi) {
		// Imposta la lista dei nomi dei proprietari.
		// Il service la costruisce dalle entità Rubrica.
		this.nomi = nomi;
	}

	public int getTotale() {
		// Restituisce il numero totale delle rubriche.
		// Corrisponde alla dimensione della lista dei nomi.
		return totale;
	}

	public void setTotale(int totale) {
		// Imposta il numero totale delle rubriche.
		// Il service lo calcola dalla lista dei nomi.
		this.totale = totale;
	}
}
