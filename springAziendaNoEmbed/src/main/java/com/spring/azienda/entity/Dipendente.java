package com.spring.azienda.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Dipendente {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Integer matricola;
	String nome;
	String cognome;
	Double salario;
	@OneToOne
	@JoinColumn(name = "FK_postoAuto")
	private PostoAuto postoAuto;
	
	public Dipendente(Integer matricola, String nome, String cognome, Double salario, PostoAuto postoAuto) {
		super();
		this.matricola = matricola;
		this.nome = nome;
		this.cognome = cognome;
		this.salario = salario;
		this.postoAuto = postoAuto;
	}
	
	public Dipendente(Integer matricola, String nome, String cognome, Double salario) {
		super();
		this.matricola = matricola;
		this.nome = nome;
		this.cognome = cognome;
		this.salario = salario;
		this.postoAuto = null;
	}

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

	public PostoAuto getPostoAuto() {
		return postoAuto;
	}

	public void setPostoAuto(PostoAuto postoAuto) {
		this.postoAuto = postoAuto;
	}
	public Dipendente() {
		// TODO Auto-generated constructor stub
	}
		
	
}
