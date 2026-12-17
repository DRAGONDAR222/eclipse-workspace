package it.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "studente")
public class Studente {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	private Integer eta;
	private String nome;

	@ManyToOne
	@JoinColumn(name = "universita_id", nullable = false)
	private Universita universita;

	public Studente() {
	}

	public Studente(Integer eta, String nome, Universita universita) {
		this.eta = eta;
		this.nome = nome;
		this.universita = universita;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getEta() {
		return eta;
	}

	public void setEta(Integer eta) {
		this.eta = eta;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Universita getUniversita() {
		return universita;
	}

	public void setUniversita(Universita universita) {
		this.universita = universita;
	}
}
