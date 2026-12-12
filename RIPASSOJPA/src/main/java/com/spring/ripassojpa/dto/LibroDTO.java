package com.spring.ripassojpa.dto;

public class LibroDTO {
	// Dati scambiati tra client e controller per un libro.
	// Espone l'autore tramite id e nome invece dell'entità completa.

	private Integer id;
	private String titolo;
	private Double prezzo;
	private Integer autoreId;
	private String autoreNome;

	public LibroDTO() {
		// Costruttore vuoto richiesto da Jackson per il body JSON.
		// I campi vengono valorizzati tramite i setter.
	}

	public LibroDTO(Integer id, String titolo, Double prezzo, Integer autoreId, String autoreNome) {
		// Copia nei campi i valori ricevuti.
		// Usato dal mapper per costruire il DTO da restituire.
		this.id = id;
		this.titolo = titolo;
		this.prezzo = prezzo;
		this.autoreId = autoreId;
		this.autoreNome = autoreNome;
	}

	public Integer getId() {
		// Restituisce l'id del libro esposto al client.
		// In ingresso può essere null: lo assegna il database.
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

	public Integer getAutoreId() {
		// Restituisce l'id dell'autore collegato al libro.
		// In ingresso serve al service per caricare l'entità Autore.
		return autoreId;
	}

	public void setAutoreId(Integer autoreId) {
		// Imposta l'id dell'autore nel DTO.
		// Valorizzato dal mapper durante la conversione.
		this.autoreId = autoreId;
	}

	public String getAutoreNome() {
		// Restituisce il nome dell'autore collegato.
		// È un campo di sola uscita, utile al client.
		return autoreNome;
	}

	public void setAutoreNome(String autoreNome) {
		// Imposta il nome dell'autore nel DTO.
		// Il mapper lo legge dall'entità Autore.
		this.autoreNome = autoreNome;
	}
}
