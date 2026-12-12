package com.spring.ripassojpa.service;

import java.util.List;

import com.spring.ripassojpa.dto.LibroDTO;

public interface InterfaceLibroService {
	// Contratto del livello di servizio per i libri.
	// Il controller dipende da questa interfaccia, non dall'implementazione.

	LibroDTO registra(LibroDTO dto);
	// Valida il DTO, collega l'autore e salva un nuovo libro.
	// Restituisce il DTO del libro creato con l'id generato.

	List<LibroDTO> elenco();
	// Restituisce tutti i libri presenti nel database.
	// Ogni entità viene convertita in DTO dal mapper.

	LibroDTO cerca(Integer id);
	// Cerca un libro tramite il suo identificativo.
	// Lancia LibroNotFoundException se il libro non esiste.

	LibroDTO modifica(Integer id, LibroDTO dto);
	// Aggiorna titolo, prezzo e autore del libro indicato.
	// Restituisce il DTO aggiornato oppure lancia 404.

	LibroDTO cancella(Integer id);
	// Elimina il libro indicato dal database.
	// Restituisce il DTO del libro rimosso.
}
