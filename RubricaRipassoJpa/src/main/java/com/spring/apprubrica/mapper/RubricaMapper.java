package com.spring.apprubrica.mapper;

import java.util.ArrayList;
import java.util.List;

import com.spring.apprubrica.dto.ContattoDTO;
import com.spring.apprubrica.dto.RubricaDTO;
import com.spring.apprubrica.entity.Contatto;
import com.spring.apprubrica.entity.Rubrica;

public class RubricaMapper {
	// Converte tra l'entità Rubrica e il DTO usato dall'API.
	// Converte anche la lista dei contatti tramite ContattoMapper.

	private RubricaMapper() {
		// Costruttore privato: la classe offre solo metodi statici.
		// Impedisce di crearne inutilmente delle istanze.
	}

	public static RubricaDTO toDTO(Rubrica rubrica) {
		// Crea un RubricaDTO e copia id, proprietario e anno.
		// Converte in DTO anche tutti i contatti collegati.
		List<ContattoDTO> contatti = new ArrayList<>();
		for (Contatto contatto : rubrica.getContatti()) {
			contatti.add(ContattoMapper.toDTO(contatto));
		}
		RubricaDTO dto = new RubricaDTO();
		dto.setId(rubrica.getId());
		dto.setNomeProprietario(rubrica.getNomeProprietario());
		dto.setAnnoCreazione(rubrica.getAnnoCreazione());
		dto.setContatti(contatti);
		return dto;
	}

	public static Rubrica toEntity(RubricaDTO dto) {
		// Crea una Rubrica e copia i campi presenti nel DTO.
		// L'id lo genera il database e non viene copiato dal DTO.
		Rubrica rubrica = new Rubrica();
		rubrica.setNomeProprietario(dto.getNomeProprietario());
		rubrica.setAnnoCreazione(dto.getAnnoCreazione());
		return rubrica;
	}
}
