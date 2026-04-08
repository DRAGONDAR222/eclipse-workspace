package com.spring.azienda.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;

@Entity
public class Azienda {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String intestazione;
	private Double capitaleSociale;

	@OneToMany(cascade = CascadeType.PERSIST, orphanRemoval = true)
	@JoinColumn(name = "FK_Azienda")
	private List<Dipendente> dipendenti = new ArrayList<Dipendente>(); 
	
	public Azienda(Integer id, String intestazione, Double capitaleSociale, List<Dipendente> dipendenti) {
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

	public List<Dipendente> getDipendenti() {
		return dipendenti;
	}

	public void setDipendenti(List<Dipendente> dipendenti) {
		this.dipendenti = dipendenti;
	}
	public Azienda() {
		// TODO Auto-generated constructor stub
	}
	
}
