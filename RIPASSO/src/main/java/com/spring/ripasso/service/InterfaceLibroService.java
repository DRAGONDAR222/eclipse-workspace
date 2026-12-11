package com.spring.ripasso.service;

import java.util.List;

import com.spring.ripasso.dto.LibroDTO;

public interface InterfaceLibroService {
	// Contratto del livello di servizio per la gestione dei libri.
	// Lavora solo con DTO: le entità restano interne al service e al DAO.

	LibroDTO registra(LibroDTO dto);
	// Valida il DTO e lo converte in entità tramite il mapper.
	// Salva l'entità dal DAO e restituisce il DTO del libro creato.

	List<LibroDTO> elenco();
	// Recupera dal DAO tutte le entità Libro.
	// Converte ciascuna entità in DTO e restituisce la lista.

	LibroDTO cerca(Integer id);
	// Cerca l'entità tramite id nel DAO.
	// Lancia LibroNotFoundException se l'id non esiste.

	LibroDTO modifica(Integer id, LibroDTO dto);
	// Verifica che l'entità esista e valida i dati del DTO.
	// Aggiorna i campi dell'entità e restituisce il DTO aggiornato.

	LibroDTO cancella(Integer id);
	// Verifica che l'entità esista prima di eliminarla.
	// Delega la rimozione al DAO e restituisce il DTO del libro rimosso.
}
