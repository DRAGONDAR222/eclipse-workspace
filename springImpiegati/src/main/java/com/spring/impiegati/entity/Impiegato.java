package com.spring.impiegati.entity;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Impiegato {

	String nome;
	String cognome;
	@Id
	Integer matricola;
	Double salario;
	Date dataAssunzione;
	
	public Impiegato() {
		// TODO Auto-generated constructor stub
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

	public Integer getMatricola() {
		return matricola;
	}

	public void setMatricola(Integer matricola) {
		this.matricola = matricola;
	}

	public Double getSalario() {
		return salario;
	}

	public void setSalario(Double salario) {
		this.salario = salario;
	}

	public Date getDataAssunzione() {
		return dataAssunzione;
	}

	public void setDataAssunzione(Date dataAssunzione) {
		this.dataAssunzione = dataAssunzione;
	}

	public Impiegato(String nome, String cognome, Integer matricola, Double salario, Date dataAssunzione) {
		super();
		this.nome = nome;
		this.cognome = cognome;
		this.matricola = matricola;
		this.salario = salario;
		this.dataAssunzione = dataAssunzione;
	}
	
}