package com.spring.azienda.dto;

public class NomeCognomeDTO {
	
	String nome;
	String cognome;
	
	public NomeCognomeDTO() {
		// TODO Auto-generated constructor stub
	}

	public NomeCognomeDTO(String nome, String cognome) {
		super();
		this.nome = nome;
		this.cognome = cognome;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCognome() {
		return cognome;
	}

	public void setCognome(String cognome) {
		this.cognome = cognome;
	}

}
