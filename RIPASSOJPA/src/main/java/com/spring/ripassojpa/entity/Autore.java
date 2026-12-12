package com.spring.ripassojpa.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Autore {
	// Entità JPA che rappresenta un autore di libri.
	// Ogni autore può essere collegato a più libri tramite la chiave esterna.

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String nome;
	private String nazionalita;

	public Autore() {
		// Costruttore vuoto richiesto da JPA e da Jackson.
		// I campi vengono valorizzati tramite i setter.
	}

	public Autore(String nome, String nazionalita) {
		// Inizializza i campi richiamando i setter corrispondenti.
		// L'id resta null finché il database non lo genera.
		setId(null);
		setNome(nome);
		setNazionalita(nazionalita);
	}

	public Integer getId() {
		// Restituisce l'identificativo generato dal database.
		// È la chiave usata dalla tabella libro come autore_id.
		return id;
	}

	public void setId(Integer id) {
		// Imposta l'identificativo dell'autore.
		// In inserimento viene lasciato null e lo assegna Hibernate.
		this.id = id;
	}

	public String getNome() {
		// Restituisce il nome dell'autore.
		// È il campo obbligatorio controllato dal service.
		return nome;
	}

	public void setNome(String nome) {
		// Imposta il nome dell'autore.
		// Se resta vuoto il service lancia un errore 400.
		this.nome = nome;
	}

	public String getNazionalita() {
		// Restituisce la nazionalità dell'autore.
		// Compare nelle risposte JSON dell'API.
		return nazionalita;
	}

	public void setNazionalita(String nazionalita) {
		// Imposta la nazionalità dell'autore.
		// Accetta qualsiasi testo, anche nullo.
		this.nazionalita = nazionalita;
	}

	@Override
	public String toString() {
		// Unisce in una stringa tutti i campi dell'autore.
		// Utile per log e debug durante l'esecuzione.
		return "Autore [id=" + id + ", nome=" + nome + ", nazionalita=" + nazionalita + "]";
	}
}
