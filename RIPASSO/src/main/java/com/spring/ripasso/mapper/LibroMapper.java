package com.spring.ripasso.mapper;

import com.spring.ripasso.dto.LibroDTO;
import com.spring.ripasso.entity.Libro;

public class LibroMapper {
	// Converte tra l'entità Libro e il DTO usato dall'API.
	// Evita di esporre direttamente l'entità al livello web.

	private LibroMapper() {
		// Costruttore privato: la classe offre solo metodi statici.
		// Impedisce di crearne inutilmente delle istanze.
	}

	public static LibroDTO toDTO(Libro libro) {
		// Crea un LibroDTO e copia id, titolo, autore e prezzo.
		// Restituisce il DTO pronto per la risposta JSON.
		LibroDTO dto = new LibroDTO();
		dto.setId(libro.getId());
		dto.setTitolo(libro.getTitolo());
		dto.setAutore(libro.getAutore());
		dto.setPrezzo(libro.getPrezzo());
		return dto;
	}

	public static Libro toEntity(LibroDTO dto) {
		// Crea un Libro e copia i campi presenti nel DTO.
		// L'id in inserimento viene poi sovrascritto dal DAO.
		Libro libro = new Libro();
		libro.setId(dto.getId());
		libro.setTitolo(dto.getTitolo());
		libro.setAutore(dto.getAutore());
		libro.setPrezzo(dto.getPrezzo());
		return libro;
	}
}
