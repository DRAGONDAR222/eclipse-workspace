package com.spring.ripasso.dao;

import java.util.List;

import com.spring.ripasso.entity.Libro;

public interface InterfaceLibroDAO {
	// Contratto del livello di accesso ai dati dei libri.
	// Ogni implementazione deve fornire le operazioni CRUD qui dichiarate.

	Libro insert(Libro libro);
	// Inserisce un nuovo libro e restituisce l'istanza salvata.
	// L'implementazione assegna l'id e la registra nello storage.

	Libro findById(Integer id);
	// Cerca un libro tramite il suo identificativo.
	// Restituisce null se il libro non esiste.

	List<Libro> findAll();
	// Restituisce tutti i libri presenti nello storage.
	// Usato dal service per popolare l'elenco.

	Libro update(Libro libro);
	// Aggiorna un libro già esistente con i nuovi valori.
	// Restituisce l'istanza aggiornata.

	Libro delete(Integer id);
	// Elimina il libro con l'id indicato.
	// Restituisce il libro rimosso oppure null se assente.
}
