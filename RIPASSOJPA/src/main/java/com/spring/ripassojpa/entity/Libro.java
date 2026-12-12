package com.spring.ripassojpa.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Libro {
	// Entità JPA che rappresenta un libro con titolo, prezzo e autore.
	// L'autore è una relazione ManyToOne salvata nella colonna autore_id.

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String titolo;
	private Double prezzo;

	@ManyToOne
	@JoinColumn(name = "autore_id", nullable = false)
	private Autore autore;

	public Libro() {
		// Costruttore vuoto richiesto da JPA e da Jackson.
		// I campi vengono valorizzati tramite i setter.
	}

	public Libro(String titolo, Autore autore, Double prezzo) {
		// Inizializza i campi richiamando i setter corrispondenti.
		// L'id resta null finché il database non lo genera.
		setId(null);
		setTitolo(titolo);
		setAutore(autore);
		setPrezzo(prezzo);
	}

	public Integer getId() {
		// Restituisce l'identificativo generato dal database.
		// È la chiave primaria della tabella libro.
		return id;
	}

	public void setId(Integer id) {
		// Imposta l'identificativo del libro.
		// In inserimento viene lasciato null e lo assegna Hibernate.
		this.id = id;
	}

	public String getTitolo() {
		// Restituisce il titolo del libro.
		// È il campo obbligatorio controllato dal service.
		return titolo;
	}

	public void setTitolo(String titolo) {
		// Imposta il titolo del libro.
		// Se resta vuoto il service lancia un errore 400.
		this.titolo = titolo;
	}

	public Autore getAutore() {
		// Restituisce l'entità autore collegata al libro.
		// Il mapper legge da qui id e nome per il DTO.
		return autore;
	}

	public void setAutore(Autore autore) {
		// Imposta l'autore collegato al libro.
		// Il service lo recupera dal repository prima del salvataggio.
		this.autore = autore;
	}

	public Double getPrezzo() {
		// Restituisce il prezzo del libro.
		// Valore numerico serializzato nelle risposte JSON.
		return prezzo;
	}

	public void setPrezzo(Double prezzo) {
		// Imposta il prezzo del libro.
		// Il service non applica vincoli su questo campo.
		this.prezzo = prezzo;
	}

	@Override
	public String toString() {
		// Unisce in una stringa tutti i campi del libro.
		// Utile per log e debug durante l'esecuzione.
		return "Libro [id=" + id + ", titolo=" + titolo + ", prezzo=" + prezzo + ", autore=" + autore + "]";
	}
}
