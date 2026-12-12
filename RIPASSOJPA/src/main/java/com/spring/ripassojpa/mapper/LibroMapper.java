package com.spring.ripassojpa.mapper;

import com.spring.ripassojpa.dto.LibroDTO;
import com.spring.ripassojpa.entity.Libro;

public class LibroMapper {
	// Converte tra l'entità Libro e il DTO usato dall'API.
	// L'autore viene esposto tramite id e nome, non come entità.

	private LibroMapper() {
		// Costruttore privato: la classe offre solo metodi statici.
		// Impedisce di crearne inutilmente delle istanze.
	}

	public static LibroDTO toDTO(Libro libro) {
		// Crea un LibroDTO e copia id, titolo e prezzo.
		// Se presente, copia anche id e nome dell'autore collegato.
		LibroDTO dto = new LibroDTO();
		dto.setId(libro.getId());
		dto.setTitolo(libro.getTitolo());
		dto.setPrezzo(libro.getPrezzo());
		if (libro.getAutore() != null) {
			dto.setAutoreId(libro.getAutore().getId());
			dto.setAutoreNome(libro.getAutore().getNome());
		}
		return dto;
	}

	public static Libro toEntity(LibroDTO dto) {
		// Crea un Libro e copia i campi presenti nel DTO.
		// L'autore lo imposta il service dopo averlo caricato dal database.
		Libro libro = new Libro();
		libro.setId(dto.getId());
		libro.setTitolo(dto.getTitolo());
		libro.setPrezzo(dto.getPrezzo());
		return libro;
	}
}
