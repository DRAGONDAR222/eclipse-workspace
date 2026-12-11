package com.spring.ripasso.entity;

public class Libro {
	// Modello dati di un libro con id, titolo, autore e prezzo.
	// È un POJO senza annotazioni JPA, serializzato in JSON da Jackson.

	private Integer id;
	private String titolo;
	private String autore;
	private Double prezzo;

	public Libro() {
		// Costruttore vuoto richiesto da Jackson per creare l'istanza.
		// I campi vengono valorizzati dopo, tramite i setter.
	}

	public Libro(String titolo, String autore, Double prezzo) {
		// Inizializza i campi richiamando i setter corrispondenti.
		// L'id resta null finché il DAO non lo genera in inserimento.
		setId(null);
		setTitolo(titolo);
		setAutore(autore);
		setPrezzo(prezzo);
	}

	public Integer getId() {
		// Restituisce l'identificativo del libro.
		// È la chiave usata nella mappa del DAO.
		return id;
	}

	public void setId(Integer id) {
		// Imposta l'identificativo del libro.
		// Il DAO lo assegna automaticamente durante l'inserimento.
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

	public String getAutore() {
		// Restituisce l'autore del libro.
		// Compare nelle risposte JSON del controller.
		return autore;
	}

	public void setAutore(String autore) {
		// Imposta l'autore del libro.
		// Accetta qualsiasi testo, anche nullo.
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
		return "Libro [id=" + id + ", titolo=" + titolo + ", autore=" + autore + ", prezzo=" + prezzo + "]";
	}
}
