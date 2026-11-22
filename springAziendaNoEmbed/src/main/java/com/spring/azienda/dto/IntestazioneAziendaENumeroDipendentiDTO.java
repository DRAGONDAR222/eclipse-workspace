package com.spring.azienda.dto;

public class IntestazioneAziendaENumeroDipendentiDTO {

	String intestazione;
	Integer numeroDipendenti;
	
	public IntestazioneAziendaENumeroDipendentiDTO() {
		// TODO Auto-generated constructor stub
	}

	public String getIntestazione() {
		return intestazione;
	}

	public void setIntestazione(String intestazione) {
		this.intestazione = intestazione;
	}

	public Integer getNumeroDipendenti() {
		return numeroDipendenti;
	}

	public void setNumeroDipendenti(Integer numeroDipendenti) {
		this.numeroDipendenti = numeroDipendenti;
	}

	public IntestazioneAziendaENumeroDipendentiDTO(String intestazione, Integer numeroDipendenti) {
		super();
		this.intestazione = intestazione;
		this.numeroDipendenti = numeroDipendenti;
	}
}
