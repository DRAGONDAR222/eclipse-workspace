package it.demo.mapper;

import it.demo.dto.StudenteDto;
import it.demo.dto.UniversitaDto;
import it.demo.entity.Universita;

public class UniversitaMapper {
	
	public static Universita toEntity(UniversitaDto dto) {
		Universita entity = new Universita();
		entity.setNome(dto.getNome());
		for (StudenteDto studDto : dto.getStudenti())
		    entity.addStudente(StudenteMapper.toEntity(studDto, entity));
		return entity;
	}
	
	public static UniversitaDto toDto(Universita entity) {
		UniversitaDto dto = new UniversitaDto();
		dto.setId(entity.getId());
		dto.setNome(entity.getNome());
		dto.setStudenti(entity.getStudenti().stream()
				.map(StudenteMapper::toDto)
				.toList());
		return dto;
	}

}
