package it.demo.mapper;

import it.demo.dto.StudenteDto;
import it.demo.entity.Studente;
import it.demo.entity.Universita;

public class StudenteMapper {
	
	public static Studente toEntity(StudenteDto dto, Universita universita) {
		Studente entity = new Studente();
		entity.setEta(dto.getEta());
		entity.setNome(dto.getNome());
		entity.setUniversita(universita);
		return entity;
	}
	
	public static StudenteDto toDto(Studente entity) {
		StudenteDto dto = new StudenteDto();
		dto.setEta(entity.getEta());
		dto.setId(entity.getId());
		dto.setNome(entity.getNome());
		dto.setUniversitaId(entity.getUniversita().getId());
		return dto;
		
	}

}
