package com.spring.ripassojpa.dto;

public class AutoreDTO {
	// Dati scambiati tra client e controller per un autore.
	// Separa il modello esposto dall'API dall'entità interna Autore.

	private Integer id;
	private String nome;
	private String nazionalita;

	public AutoreDTO() {
		// Costruttore vuoto richiesto da Jackson per il body JSON.
		// I campi vengono valorizzati tramite i setter.
	}

	public AutoreDTO(Integer id, String nome, String nazionalita) {
		// Copia nei campi i valori ricevuti.
		// Usato dal mapper per costruire il DTO da restituire.
		this.id = id;
		this.nome = nome;
		this.nazionalita = nazionalita;
	}

	public Integer getId() {
		// Restituisce l'id dell'autore esposto al client.
		// In ingresso può essere null: lo assegna il database.
		return id;
	}

	public void setId(Integer id) {
		// Imposta l'id dell'autore nel DTO.
		// Valorizzato dal mapper durante la conversione.
		this.id = id;
	}

	public String getNome() {
		// Restituisce il nome dell'autore.
		// Unico campo obbligatorio validato dal service.
		return nome;
	}

	public void setNome(String nome) {
		// Imposta il nome dell'autore.
		// Se vuoto il service lancia un errore 400.
		this.nome = nome;
	}

	public String getNazionalita() {
		// Restituisce la nazionalità dell'autore.
		// Esposta nelle risposte JSON dell'API.
		return nazionalita;
	}

	public void setNazionalita(String nazionalita) {
		// Imposta la nazionalità dell'autore.
		// Accetta qualsiasi testo, anche nullo.
		this.nazionalita = nazionalita;
	}
}
