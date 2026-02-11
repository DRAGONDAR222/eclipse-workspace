package com.spring.base.service;

import com.spring.base.entity.Professore;
import com.spring.base.entity.ProfessoreDTO;
import com.spring.base.entity.Studente;
import com.spring.base.entity.StudenteDTO;

public class DTOConverter {

	public static Studente daDtoAEntity(StudenteDTO dto) {
		return new Studente(dto.getMatricola(),dto.getNome(),dto.getCognome(),dto.getIndirizzo(), dto.getAnnoNascita(),dto.getAnnoImmatricolazione());
	}
	
	public static StudenteDTO daEntityADto(Studente studente) {
		return new StudenteDTO(studente.getMatricola(),studente.getNome(),studente.getCognome(),studente.getIndirizzo(), studente.getAnnoNascita(),studente.getAnnoImmatricolazione());
	}
	
	public static Professore daDtoAEntity(ProfessoreDTO dto) {
		return new Professore(dto.getId(),dto.getNome(),dto.getCognome(),dto.getMateria());
	}
	
	public static ProfessoreDTO daEntityADto(Professore professore) {
		return new ProfessoreDTO(professore.getId(),professore.getNome(),professore.getCognome(),professore.getMateria());
	}
}
