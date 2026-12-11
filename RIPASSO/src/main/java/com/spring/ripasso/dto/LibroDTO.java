package com.spring.ripasso.dto;

public class LibroDTO {
	// Dati scambiati tra client e controller per un libro.
	// Separa il modello esposto dall'API dall'entità interna Libro.

	private Integer id;
	private String titolo;
	private String autore;
	private Double prezzo;

	public LibroDTO() {
		// Costruttore vuoto richiesto da Jackson per il body JSON.
		// I campi vengono valorizzati tramite i setter.
	}

	public LibroDTO(Integer id, String titolo, String autore, Double prezzo) {
		// Copia nei campi i valori ricevuti.
		// Usato dal mapper per costruire il DTO da restituire.
		this.id = id;
		this.titolo = titolo;
		this.autore = autore;
		this.prezzo = prezzo;
	}

	public Integer getId() {
		// Restituisce l'id del libro esposto al client.
		// In ingresso può essere null: lo assegna il DAO.
		return id;
	}

	public void setId(Integer id) {
		// Imposta l'id del libro nel DTO.
		// Valorizzato dal mapper durante la conversione.
		this.id = id;
	}

	public String getTitolo() {
		// Restituisce il titolo del libro.
		// Unico campo obbligatorio validato dal service.
		return titolo;
	}

	public void setTitolo(String titolo) {
		// Imposta il titolo del libro.
		// Se vuoto il service lancia un errore 400.
		this.titolo = titolo;
	}

	public String getAutore() {
		// Restituisce l'autore del libro.
		// Esposto nelle risposte JSON dell'API.
		return autore;
	}

	public void setAutore(String autore) {
		// Imposta l'autore del libro.
		// Accetta qualsiasi testo, anche nullo.
		this.autore = autore;
	}

	public Double getPrezzo() {
		// Restituisce il prezzo del libro.
		// Valore numerico serializzato in JSON.
		return prezzo;
	}

	public void setPrezzo(Double prezzo) {
		// Imposta il prezzo del libro.
		// Il service non applica vincoli su questo campo.
		this.prezzo = prezzo;
	}
}
