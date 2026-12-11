package com.spring.ripasso.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.spring.ripasso.entity.Libro;

@Repository
public class LibroDAO implements InterfaceLibroDAO {
	// Implementazione in memoria del DAO tramite una mappa id -> Libro.
	// Evita il database: serve solo a esercitarsi sulla struttura Spring.

	private final Map<Integer, Libro> libri = new HashMap<>();
	private int prossimoId = 1;

	public LibroDAO() {
		// Inserisce tre libri di esempio all'avvio del contesto.
		// Così gli endpoint hanno subito dati su cui lavorare.
		insert(new Libro("Il nome della rosa", "Umberto Eco", 14.5));
		insert(new Libro("1984", "George Orwell", 12.0));
		insert(new Libro("Il piccolo principe", "Antoine de Saint-Exupery", 9.9));
	}

	@Override
	public Libro insert(Libro libro) {
		// Assegna al libro il prossimo id disponibile e lo incrementa.
		// Salva il libro nella mappa e lo restituisce al chiamante.
		libro.setId(prossimoId++);
		libri.put(libro.getId(), libro);
		return libro;
	}

	@Override
	public Libro findById(Integer id) {
		// Cerca il libro nella mappa usando l'id come chiave.
		// Restituisce null se la chiave non è presente.
		return libri.get(id);
	}

	@Override
	public List<Libro> findAll() {
		// Copia tutti i valori della mappa in una nuova lista.
		// La copia evita di esporre la struttura interna al chiamante.
		return new ArrayList<>(libri.values());
	}

	@Override
	public Libro update(Libro libro) {
		// Sostituisce il libro esistente con quello aggiornato.
		// La chiave della mappa resta l'id del libro.
		libri.put(libro.getId(), libro);
		return libro;
	}

	@Override
	public Libro delete(Integer id) {
		// Rimuove il libro dalla mappa tramite il suo id.
		// Restituisce il libro rimosso o null se non esisteva.
		return libri.remove(id);
	}
}
