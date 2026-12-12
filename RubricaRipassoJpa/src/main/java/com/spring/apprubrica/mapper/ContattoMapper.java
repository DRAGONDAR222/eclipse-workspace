package com.spring.apprubrica.mapper;

import com.spring.apprubrica.dto.ContattoDTO;
import com.spring.apprubrica.entity.Contatto;

public class ContattoMapper {
	// Converte tra l'entità Contatto e il DTO usato dall'API.
	// Espone l'id della rubrica invece dell'entità completa.

	private ContattoMapper() {
		// Costruttore privato: la classe offre solo metodi statici.
		// Impedisce di crearne inutilmente delle istanze.
	}

	public static ContattoDTO toDTO(Contatto contatto) {
		// Crea un ContattoDTO e copia tutti i campi del contatto.
		// Se presente, copia anche l'id della rubrica collegata.
		ContattoDTO dto = new ContattoDTO();
		dto.setId(contatto.getId());
		dto.setNome(contatto.getNome());
		dto.setCognome(contatto.getCognome());
		dto.setNumero(contatto.getNumero());
		dto.setGruppo(contatto.getGruppo());
		dto.setDataNascita(contatto.getDataNascita());
		dto.setPreferito(contatto.isPreferito());
		if (contatto.getRubrica() != null) {
			dto.setRubricaId(contatto.getRubrica().getId());
		}
		return dto;
	}

	public static Contatto toEntity(ContattoDTO dto) {
		// Crea un Contatto e copia i campi presenti nel DTO.
		// L'id lo genera il database e la rubrica la imposta il service.
		Contatto contatto = new Contatto();
		contatto.setNome(dto.getNome());
		contatto.setCognome(dto.getCognome());
		contatto.setNumero(dto.getNumero());
		contatto.setGruppo(dto.getGruppo());
		contatto.setDataNascita(dto.getDataNascita());
		contatto.setPreferito(dto.isPreferito());
		return contatto;
	}
}
