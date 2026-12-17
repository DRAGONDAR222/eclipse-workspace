package it.demo.service;

import java.util.List;

import it.demo.dto.StudenteDto;

public interface StudenteService {

	StudenteDto registra(Integer UniversitaId, StudenteDto dto);
	
	StudenteDto cerca(Integer UniversitaId, Integer StudenteId);
	
	List<StudenteDto> elenco(Integer UniversitaId);
	
	StudenteDto modifica(Integer UniversitaId, Integer StudenteId, StudenteDto dto);
	
	StudenteDto cancella(Integer UniversitaId, Integer StudenteId);
	
	
}
