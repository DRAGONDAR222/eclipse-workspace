package com.spring.azienda.dto;


public class DipendenteDTO {

	Integer matricola;
	String nome;
	String cognome;
	Double salario;
	public DipendenteDTO(Integer matricola, String nome, String cognome, Double salario, PostoAutoDTO postoAuto) {
		super();
		this.matricola = matricola;
		this.nome = nome;
		this.cognome = cognome;
		this.salario = salario;
		this.postoAuto = postoAuto;
	}
	
	public DipendenteDTO(Integer matricola, String nome, String cognome, Double salario) {
		super();
		this.matricola = matricola;
		this.nome = nome;
		this.cognome = cognome;
		this.salario = salario;
		this.postoAuto = null;
	}
	private PostoAutoDTO postoAuto;
	
	public Integer getMatricola() {
		return matricola;
	}

	public void setMatricola(Integer matricola) {
		this.matricola = matricola;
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

	public Double getSalario() {
		return salario;
	}

	public void setSalario(Double salario) {
		this.salario = salario;
	}

	public PostoAutoDTO getPostoAuto() {
		return postoAuto;
	}

	public void setPostoAuto(PostoAutoDTO postoAuto) {
		this.postoAuto = postoAuto;
	}
	public DipendenteDTO() {
		// TODO Auto-generated constructor stub
	}
		
	
}
