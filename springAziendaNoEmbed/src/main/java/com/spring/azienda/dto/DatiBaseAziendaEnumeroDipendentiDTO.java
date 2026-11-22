package com.spring.azienda.dto;

public class DatiBaseAziendaEnumeroDipendentiDTO {
	private Integer id;
	private String intestazione;
	private Double capitaleSociale;
	private Integer numeroDipendenti;
	public DatiBaseAziendaEnumeroDipendentiDTO() {
		// TODO Auto-generated constructor stub
	}
	public DatiBaseAziendaEnumeroDipendentiDTO(Integer id, String intestazione, Double capitaleSociale,
			Integer numeroDipendenti) {
		super();
		this.id = id;
		this.intestazione = intestazione;
		this.capitaleSociale = capitaleSociale;
		this.numeroDipendenti = numeroDipendenti;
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
	public Integer getNumeroDipendenti() {
		return numeroDipendenti;
	}
	public void setNumeroDipendenti(Integer numeroDipendenti) {
		this.numeroDipendenti = numeroDipendenti;
	}
}
