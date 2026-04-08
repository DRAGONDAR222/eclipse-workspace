package com.spring.azienda.dto;

public class DatiBaseAziendaDTO {

	private Integer id;
	private String intestazione;
	private Double capitaleSociale;
	public DatiBaseAziendaDTO() {
		// TODO Auto-generated constructor stub
	}
	public DatiBaseAziendaDTO(Integer id, String intestazione, Double capitaleSociale) {
		super();
		this.id = id;
		this.intestazione = intestazione;
		this.capitaleSociale = capitaleSociale;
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
	
}
