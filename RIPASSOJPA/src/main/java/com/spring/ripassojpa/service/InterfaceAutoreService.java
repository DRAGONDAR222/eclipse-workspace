package com.spring.ripassojpa.service;

import java.util.List;

import com.spring.ripassojpa.dto.AutoreDTO;

public interface InterfaceAutoreService {
	// Contratto del livello di servizio per gli autori.
	// Il controller dipende da questa interfaccia, non dall'implementazione.

	AutoreDTO registra(AutoreDTO dto);
	// Valida il DTO e salva un nuovo autore.
	// Restituisce il DTO creato con l'id generato.

	List<AutoreDTO> elenco();
	// Restituisce tutti gli autori presenti nel database.
	// Ogni entità viene convertita in DTO dal mapper.

	AutoreDTO cerca(Integer id);
	// Cerca un autore tramite il suo identificativo.
	// Lancia AutoreNotFoundException se l'autore non esiste.

	AutoreDTO modifica(Integer id, AutoreDTO dto);
	// Aggiorna nome e nazionalità dell'autore indicato.
	// Restituisce il DTO aggiornato oppure lancia 404.

	AutoreDTO cancella(Integer id);
	// Elimina l'autore indicato dal database.
	// Lancia AutoreInUsoException se ha ancora libri collegati.
}
