package com.spring.azienda.dto;

import java.util.ArrayList;
import java.util.List;

public class AziendaDTO {

	private Integer id;
	private String intestazione;
	private Double capitaleSociale;

	private List<DipendenteDTO> dipendenti = new ArrayList<DipendenteDTO>(); 
	
	public AziendaDTO(Integer id, String intestazione, Double capitaleSociale, List<DipendenteDTO> dipendenti) {
		super();
		this.id = id;
		this.intestazione = intestazione;
		this.capitaleSociale = capitaleSociale;
		this.dipendenti = dipendenti;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getIntestazione() {
		return intestazione;
	}

	public void setIntestazione(String intestazione) {
		this.intestazione = intestazione;
	}

	public Double getCapitaleSociale() {
		return capitaleSociale;
	}

	public void setCapitaleSociale(Double capitaleSociale) {
		this.capitaleSociale = capitaleSociale;
	}

	public List<DipendenteDTO> getDipendenti() {
		return dipendenti;
	}

	public void setDipendenti(List<DipendenteDTO> dipendenti) {
		this.dipendenti = dipendenti;
	}
	public AziendaDTO() {
		// TODO Auto-generated constructor stub
	}
	
}
