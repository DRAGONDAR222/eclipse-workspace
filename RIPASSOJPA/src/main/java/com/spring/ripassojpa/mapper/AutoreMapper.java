package com.spring.ripassojpa.mapper;

import com.spring.ripassojpa.dto.AutoreDTO;
import com.spring.ripassojpa.entity.Autore;

public class AutoreMapper {
	// Converte tra l'entità Autore e il DTO usato dall'API.
	// Evita di esporre direttamente l'entità al livello web.

	private AutoreMapper() {
		// Costruttore privato: la classe offre solo metodi statici.
		// Impedisce di crearne inutilmente delle istanze.
	}

	public static AutoreDTO toDTO(Autore autore) {
		// Crea un AutoreDTO e copia id, nome e nazionalità.
		// Restituisce il DTO pronto per la risposta JSON.
		AutoreDTO dto = new AutoreDTO();
		dto.setId(autore.getId());
		dto.setNome(autore.getNome());
		dto.setNazionalita(autore.getNazionalita());
		return dto;
	}

	public static Autore toEntity(AutoreDTO dto) {
		// Crea un Autore e copia i campi presenti nel DTO.
		// L'id in inserimento resta null e lo genera il database.
		Autore autore = new Autore();
		autore.setId(dto.getId());
		autore.setNome(dto.getNome());
		autore.setNazionalita(dto.getNazionalita());
		return autore;
	}
}
